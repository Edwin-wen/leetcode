#!/usr/bin/env python3
"""Fetch CodeTop per-company interview problems, match against local solution/, and generate Markdown files."""

from __future__ import annotations

import argparse
from datetime import datetime
import json
import math
import pathlib
import re
import threading
import time
from typing import Any
import urllib.parse

import requests

SCRIPT_DIR = pathlib.Path(__file__).resolve().parent
REPO_ROOT = SCRIPT_DIR.parents[1]
SOLUTION_DIR = REPO_ROOT / "solution"
RESULT_JSON_PATH = SOLUTION_DIR / "result.json"
CODETOP_OUT_DIR = REPO_ROOT / "codetop"
DEFAULT_CACHE_PATH = SCRIPT_DIR / "codetop_raw.json"

COMPANIES_URL = "https://codetop.cc/api/companies/"
QUESTIONS_URL = "https://codetop.cc/api/questions/"
PAGE_SIZE = 20

EXT_LANG_MAP = {
    ".py": "Python",
    ".java": "Java",
    ".cpp": "C++",
    ".cc": "C++",
    ".c": "C",
    ".go": "Go",
    ".ts": "TS",
    ".js": "JS",
    ".rs": "Rust",
    ".cs": "C#",
    ".kt": "Kotlin",
    ".php": "PHP",
    ".rb": "Ruby",
    ".swift": "Swift",
    ".scala": "Scala",
    ".sql": "SQL",
    ".sh": "Shell",
    ".dart": "Dart",
    ".nim": "Nim",
    ".cj": "Cangjie",
}

LANG_DISPLAY_ORDER = [
    "Python",
    "Java",
    "C++",
    "C",
    "Go",
    "TS",
    "JS",
    "Rust",
    "C#",
    "Kotlin",
    "PHP",
    "Ruby",
    "Swift",
    "Scala",
    "SQL",
    "Shell",
    "Dart",
    "Nim",
    "Cangjie",
]
LANG_ORDER_INDEX = {lang: idx for idx, lang in enumerate(LANG_DISPLAY_ORDER)}
LEVEL_MAP = {1: "简单", 2: "中等", 3: "困难"}

_thread_local = threading.local()


def get_session() -> requests.Session:
    """Return a thread-local requests.Session with standard headers."""
    sess = getattr(_thread_local, "session", None)
    if sess is None:
        sess = requests.Session()
        sess.headers.update({"User-Agent": "Mozilla/5.0"})
        _thread_local.session = sess
    return sess


def fetch_json(
    url: str, params: dict[str, Any] | None = None, max_retries: int = 6
) -> dict[str, Any] | list[Any]:
    """GET JSON with polite throttling and exponential-backoff retries."""
    last_err: Exception | None = None
    for attempt in range(max_retries + 1):
        try:
            time.sleep(0.4)
            resp = get_session().get(url, params=params, timeout=20)
            if resp.status_code == 429:
                retry_after = resp.headers.get("Retry-After")
                wait_s = (
                    float(retry_after)
                    if retry_after and retry_after.isdigit()
                    else min(60.0, 3.0 * (2**attempt))
                )
                if attempt >= max_retries:
                    raise requests.HTTPError(f"HTTP 429", response=resp)
                print(
                    f"  [429 rate-limited] sleeping {wait_s:.1f}s before retry {attempt + 1}/{max_retries}..."
                )
                time.sleep(wait_s)
                continue
            if resp.status_code >= 500:
                raise requests.HTTPError(f"HTTP {resp.status_code}", response=resp)
            resp.raise_for_status()
            return resp.json()
        except (requests.RequestException, ValueError) as exc:
            last_err = exc
            if attempt >= max_retries:
                break
            backoff = min(30.0, 1.5 * (2**attempt))
            time.sleep(backoff)
    raise RuntimeError(f"Failed to fetch {url} params={params}: {last_err}")


def strip_question_item(raw_item: dict[str, Any]) -> dict[str, Any]:
    """Strip bulky HTML content from a CodeTop item before caching."""
    lc = raw_item.get("leetcode") or {}
    return {
        "id": raw_item.get("id"),
        "value": int(raw_item.get("value") or 0),
        "time": raw_item.get("time") or "",
        "leetcode": {
            "id": lc.get("id"),
            "frontend_question_id": str(lc.get("frontend_question_id") or "").strip(),
            "question_id": lc.get("question_id"),
            "title": str(lc.get("title") or "").strip(),
            "level": lc.get("level"),
            "slug_title": str(lc.get("slug_title") or "").strip(),
        },
    }


def fetch_company_window(
    company_id: int, recent: int | None
) -> tuple[int, list[dict[str, Any]]]:
    """Fetch all pages for one (company, recent-window) query."""
    base_params: dict[str, Any] = {
        "company": company_id,
        "page": 1,
        "ordering": "-frequency",
    }
    if recent is not None:
        base_params["recent"] = recent

    first_data = fetch_json(QUESTIONS_URL, base_params)
    if not isinstance(first_data, dict):
        raise RuntimeError(
            f"Unexpected response shape for company={company_id}, recent={recent}"
        )

    count = int(first_data.get("count") or 0)
    items = [strip_question_item(it) for it in (first_data.get("list") or [])]
    if count == 0:
        return count, items

    total_pages = math.ceil(count / PAGE_SIZE)
    for page in range(2, total_pages + 1):
        params = dict(base_params)
        params["page"] = page
        page_data = fetch_json(QUESTIONS_URL, params)
        if not isinstance(page_data, dict):
            raise RuntimeError(
                f"Unexpected page response for company={company_id}, recent={recent}, page={page}"
            )
        page_items = [strip_question_item(it) for it in (page_data.get("list") or [])]
        items.extend(page_items)

    return count, items


def item_identity_key(item: dict[str, Any]) -> str:
    """Stable identifier for merging items across all/recent windows within a company."""
    lc = item.get("leetcode") or {}
    lc_id = lc.get("id") or item.get("id")
    if lc_id is not None:
        return f"lcid:{lc_id}"
    slug = str(lc.get("slug_title") or "").strip().lower()
    if slug:
        return f"slug:{slug}"
    fid = str(lc.get("frontend_question_id") or "").strip()
    return f"fid:{fid}|title:{lc.get('title') or ''}"


def fetch_single_company_all_windows(company: dict[str, Any]) -> dict[str, Any]:
    """Fetch all, recent=12, recent=6, recent=3 for one company and merge them."""
    cid = int(company["id"])
    cname = str(company["name"]).strip()

    all_count, all_items = fetch_company_window(cid, None)
    r12_count, r12_items = fetch_company_window(cid, 12)
    r6_count, r6_items = fetch_company_window(cid, 6)
    r3_count, r3_items = fetch_company_window(cid, 3)

    if len(all_items) != all_count:
        print(
            f"[WARN] {cname} (id={cid}) window=all: fetched {len(all_items)} != reported {all_count}"
        )
    if len(r12_items) != r12_count:
        print(
            f"[WARN] {cname} (id={cid}) window=12m: fetched {len(r12_items)} != reported {r12_count}"
        )
    if len(r6_items) != r6_count:
        print(
            f"[WARN] {cname} (id={cid}) window=6m: fetched {len(r6_items)} != reported {r6_count}"
        )
    if len(r3_items) != r3_count:
        print(
            f"[WARN] {cname} (id={cid}) window=3m: fetched {len(r3_items)} != reported {r3_count}"
        )

    merged: dict[str, dict[str, Any]] = {}
    for item in all_items:
        key = item_identity_key(item)
        rec = merged.get(key)
        if rec is None:
            merged[key] = {
                "leetcode": item["leetcode"],
                "total_freq": item["value"],
                "freq_12m": 0,
                "freq_6m": 0,
                "freq_3m": 0,
                "time": item["time"],
            }
        else:
            rec["total_freq"] = max(rec["total_freq"], item["value"])
            if (item["time"] or "") > (rec["time"] or ""):
                rec["time"] = item["time"]

    def merge_recent(recent_items: list[dict[str, Any]], field: str) -> None:
        for item in recent_items:
            key = item_identity_key(item)
            rec = merged.get(key)
            if rec is None:
                rec = {
                    "leetcode": item["leetcode"],
                    "total_freq": item["value"],
                    "freq_12m": 0,
                    "freq_6m": 0,
                    "freq_3m": 0,
                    "time": item["time"],
                }
                merged[key] = rec
            rec[field] = max(rec[field], item["value"])
            if (item["time"] or "") > (rec["time"] or ""):
                rec["time"] = item["time"]

    merge_recent(r12_items, "freq_12m")
    merge_recent(r6_items, "freq_6m")
    merge_recent(r3_items, "freq_3m")

    return {
        "id": cid,
        "name": cname,
        "counts": {
            "all_reported": all_count,
            "all_fetched": len(all_items),
            "r12_reported": r12_count,
            "r6_reported": r6_count,
            "r3_reported": r3_count,
        },
        "items": list(merged.values()),
    }


def fetch_or_load_codetop_data(
    cache_path: pathlib.Path, refresh: bool
) -> dict[str, Any]:
    """Load cached CodeTop JSON if complete unless refresh=True, with per-company incremental saving."""
    existing_records: dict[int, dict[str, Any]] = {}
    if cache_path.exists() and not refresh:
        cached = json.loads(cache_path.read_text(encoding="utf-8"))
        if cached.get("complete", False) or (len(cached.get("companies") or []) == 22):
            print(f"Loading cached CodeTop data from {cache_path}")
            return cached
        for rec in cached.get("companies") or []:
            existing_records[int(rec["id"])] = rec

    print("Fetching companies list from CodeTop...")
    companies_raw = fetch_json(COMPANIES_URL)
    if not isinstance(companies_raw, list):
        raise RuntimeError(f"Unexpected companies payload: {type(companies_raw)}")

    companies = sorted(
        [{"id": int(c["id"]), "name": str(c["name"]).strip()} for c in companies_raw],
        key=lambda c: c["id"],
    )
    print(
        f"Found {len(companies)} companies. Fetching question windows (all, 12m, 6m, 3m) sequentially..."
    )

    company_records: dict[int, dict[str, Any]] = dict(existing_records)
    cache_path.parent.mkdir(parents=True, exist_ok=True)
    for c in companies:
        cid = c["id"]
        if cid in company_records and not refresh:
            counts = company_records[cid]["counts"]
            print(f"  Cached {c['name']} (id={cid}): all={counts['all_reported']}")
            continue
        rec = fetch_single_company_all_windows(c)
        company_records[cid] = rec
        counts = rec["counts"]
        print(
            f"  Fetched {c['name']} (id={cid}): "
            f"all={counts['all_reported']}, 12m={counts['r12_reported']}, "
            f"6m={counts['r6_reported']}, 3m={counts['r3_reported']}"
        )
        partial_payload = {
            "fetched_at": datetime.now().strftime("%Y-%m-%d %H:%M:%S"),
            "complete": False,
            "companies": [
                company_records[x["id"]]
                for x in companies
                if x["id"] in company_records
            ],
        }
        cache_path.write_text(
            json.dumps(partial_payload, ensure_ascii=False, indent=2), encoding="utf-8"
        )

    payload = {
        "fetched_at": datetime.now().strftime("%Y-%m-%d %H:%M:%S"),
        "complete": True,
        "companies": [company_records[c["id"]] for c in companies],
    }
    cache_path.write_text(
        json.dumps(payload, ensure_ascii=False, indent=2), encoding="utf-8"
    )
    print(f"Saved CodeTop cache to {cache_path}")
    return payload


def build_solution_index() -> (
    tuple[dict[str, dict[str, Any]], dict[str, dict[str, Any]]]
):
    """Build (by_slug, by_fid4) lookup maps pointing strictly to existing D:\\github\\codeAL\\solution folders."""
    bucket_re = re.compile(r"^\d{4}-\d{4}$")
    by_fid4: dict[str, dict[str, Any]] = {}

    for bucket in sorted(SOLUTION_DIR.iterdir()):
        if not bucket.is_dir() or not bucket_re.match(bucket.name):
            continue
        for prob in sorted(bucket.iterdir()):
            if not prob.is_dir() or "." not in prob.name:
                continue
            fid_raw = prob.name.split(".", 1)[0].strip()
            if not (fid_raw.isascii() and fid_raw.isdigit()):
                continue
            fid4 = fid_raw.zfill(4)
            langs_set: set[str] = set()
            for f in prob.iterdir():
                if f.is_file():
                    lang = EXT_LANG_MAP.get(f.suffix.lower())
                    if lang:
                        langs_set.add(lang)
            langs = sorted(langs_set, key=lambda x: (LANG_ORDER_INDEX.get(x, 999), x))
            if not langs:
                langs = ["仅题面"]
            rel_dir = f"{bucket.name}/{prob.name}"
            by_fid4[fid4] = {
                "fid4": fid4,
                "rel_dir": rel_dir,
                "langs": langs,
                "title_cn": "",
                "title_en": prob.name.split(".", 1)[1].strip(),
                "difficulty_cn": "",
            }

    by_slug: dict[str, dict[str, Any]] = {}
    if RESULT_JSON_PATH.exists():
        result_items = json.loads(RESULT_JSON_PATH.read_text(encoding="utf-8"))
        for item in result_items:
            fid_str = str(item.get("frontend_question_id") or "").strip()
            if not (fid_str.isascii() and fid_str.isdigit()):
                continue
            fid4 = fid_str.zfill(4)
            entry = by_fid4.get(fid4)
            if entry is None:
                continue
            if item.get("title_cn"):
                entry["title_cn"] = str(item["title_cn"]).strip()
            if item.get("title_en"):
                entry["title_en"] = str(item["title_en"]).strip()
            if item.get("difficulty_cn"):
                entry["difficulty_cn"] = str(item["difficulty_cn"]).strip()
            slug = str(item.get("question_title_slug") or "").strip().lower()
            if slug:
                by_slug[slug] = entry

    print(f"Indexed solution/: {len(by_fid4)} directories, {len(by_slug)} slugs")
    return by_slug, by_fid4


def md_escape(text: str) -> str:
    """Escape pipe characters and collapse newlines for Markdown table cells."""
    return " ".join(text.replace("|", "\\|").splitlines()).strip()


def encode_solution_rel_url(rel_dir: str) -> str:
    """Return URL-encoded relative folder link from codetop/ to solution/<rel_dir>/."""
    return "../solution/" + urllib.parse.quote(rel_dir, safe="/") + "/"


def match_and_sort_company(
    company_rec: dict[str, Any],
    by_slug: dict[str, dict[str, Any]],
    by_fid4: dict[str, dict[str, Any]],
) -> tuple[list[dict[str, Any]], list[dict[str, Any]]]:
    """Match a company's items against solution/ and sort recently & frequently asked first."""
    matched_by_dir: dict[str, dict[str, Any]] = {}
    unmatched: list[dict[str, Any]] = []

    for item in company_rec["items"]:
        lc = item.get("leetcode") or {}
        slug = str(lc.get("slug_title") or "").strip().lower()
        fid_raw = str(lc.get("frontend_question_id") or "").strip()

        sol = by_slug.get(slug) if slug else None
        if sol is None and fid_raw.isascii() and fid_raw.isdigit():
            sol = by_fid4.get(fid_raw.zfill(4))

        if sol is None:
            unmatched.append(
                {
                    "fid": fid_raw,
                    "slug": slug,
                    "title": lc.get("title") or "",
                    "total_freq": int(item.get("total_freq") or 0),
                }
            )
            continue

        rel_dir = sol["rel_dir"]
        last_date = str(item.get("time") or "")[:10]
        level = lc.get("level")
        diff = LEVEL_MAP.get(level, "") if isinstance(level, int) else ""
        if not diff:
            diff = sol.get("difficulty_cn") or "-"

        title = (
            str(lc.get("title") or "").strip()
            or sol.get("title_cn")
            or sol.get("title_en")
            or sol["fid4"]
        )
        fid_num = int(sol["fid4"])
        fid_display = (
            str(fid_num)
            if fid_raw == "" or not (fid_raw.isascii() and fid_raw.isdigit())
            else str(int(fid_raw))
        )

        existing = matched_by_dir.get(rel_dir)
        if existing is None:
            matched_by_dir[rel_dir] = {
                "fid_num": fid_num,
                "fid_display": fid_display,
                "title": title,
                "rel_dir": rel_dir,
                "diff": diff,
                "freq_3m": int(item.get("freq_3m") or 0),
                "freq_6m": int(item.get("freq_6m") or 0),
                "freq_12m": int(item.get("freq_12m") or 0),
                "total_freq": int(item.get("total_freq") or 0),
                "last_date": last_date,
                "langs": sol["langs"],
            }
        else:
            existing["freq_3m"] = max(
                existing["freq_3m"], int(item.get("freq_3m") or 0)
            )
            existing["freq_6m"] = max(
                existing["freq_6m"], int(item.get("freq_6m") or 0)
            )
            existing["freq_12m"] = max(
                existing["freq_12m"], int(item.get("freq_12m") or 0)
            )
            existing["total_freq"] = max(
                existing["total_freq"], int(item.get("total_freq") or 0)
            )
            if last_date > existing["last_date"]:
                existing["last_date"] = last_date

    matched_list = list(matched_by_dir.values())
    matched_list.sort(
        key=lambda x: (
            x["freq_12m"],
            x["freq_6m"],
            x["freq_3m"],
            x["last_date"],
            x["total_freq"],
            -x["fid_num"],
        ),
        reverse=True,
    )
    return matched_list, unmatched


def write_company_markdown(
    out_dir: pathlib.Path,
    company_name: str,
    fetched_at: str,
    total_codetop: int,
    matched_rows: list[dict[str, Any]],
) -> dict[str, int]:
    """Write <公司名>.md and return summary counts."""
    r12_cnt = sum(1 for r in matched_rows if r["freq_12m"] > 0)
    r6_cnt = sum(1 for r in matched_rows if r["freq_6m"] > 0)
    r3_cnt = sum(1 for r in matched_rows if r["freq_3m"] > 0)

    lines = [
        f"# {company_name} 高频面试题（CodeTop × solution）",
        "",
        "[← 返回公司总览](./README.md)",
        "",
        f"- **数据来源**：[CodeTop](https://codetop.cc/home)（采集时间：`{fetched_at}`）",
        (
            f"- **题目统计**：CodeTop 收录 `{total_codetop}` 题，"
            f"已匹配本地 `solution/` `{len(matched_rows)}` 题"
            f"（近1年考察 `{r12_cnt}` 题 / 近半年 `{r6_cnt}` 题 / 近3月 `{r3_cnt}` 题）"
        ),
        "- **排序规则**：`近1年频度 ↓ → 近半年频度 ↓ → 近3月频度 ↓ → 最近考察时间 ↓ → 总频度 ↓`",
        "",
        "| 排名 | 题号 | 题目（本地题解目录） | 难度 | 近3月 | 近半年 | 近1年 | 总频度 | 最近考察时间 | 可用语言 |",
        "| ---: | ---: | --- | :---: | ---: | ---: | ---: | ---: | :---: | --- |",
    ]

    for idx, row in enumerate(matched_rows, start=1):
        url = encode_solution_rel_url(row["rel_dir"])
        title_esc = md_escape(row["title"])
        langs_str = md_escape(", ".join(row["langs"]))
        last_date = row["last_date"] or "-"
        lines.append(
            f"| {idx} | {row['fid_display']} | [{title_esc}]({url}) | {row['diff']} | "
            f"{row['freq_3m']} | {row['freq_6m']} | {row['freq_12m']} | {row['total_freq']} | "
            f"{last_date} | {langs_str} |"
        )

    out_path = out_dir / f"{company_name}.md"
    out_path.write_text("\n".join(lines) + "\n", encoding="utf-8", newline="\n")
    return {
        "total_codetop": total_codetop,
        "matched": len(matched_rows),
        "r12_matched": r12_cnt,
        "r6_matched": r6_cnt,
        "r3_matched": r3_cnt,
    }


def write_index_markdown(
    out_dir: pathlib.Path,
    fetched_at: str,
    summaries: list[dict[str, Any]],
) -> None:
    """Write D:\\github\\codeAL\\codetop\\README.md overview table."""
    summaries_sorted = sorted(
        summaries,
        key=lambda s: (
            s["r12_matched"],
            s["r6_matched"],
            s["matched"],
            s["total_codetop"],
        ),
        reverse=True,
    )

    lines = [
        "# CodeTop 企业高频面试题索引（已匹配本地 solution）",
        "",
        f"- **数据来源**：[CodeTop](https://codetop.cc/home)（采集时间：`{fetched_at}`）",
        f"- **覆盖公司**：共 `{len(summaries_sorted)}` 家公司（已过滤仅保留在本地 `solution/` 目录中存在对应题目的 LeetCode 题目，排除剑指 Offer / 面试题 / 补充题等非 `solution/` 题库条目）",
        "- **全站高频总榜（不区分公司）**：[高频题总榜.md](./高频题总榜.md)（按近 3 月 / 近半年 / 近 1 年 / 全部时间汇总考察频度，筛选各时间窗口考得最多的题目）",
        "- **单公司题单排序规则**：`近1年频度 ↓ → 近半年频度 ↓ → 近3月频度 ↓ → 最近考察时间 ↓ → 总频度 ↓`",
        "- **总览排序规则**：按 `近1年已匹配考察题数 ↓ → 已匹配总题数 ↓`",
        "",
        "| 排名 | 公司 | 近3月考察题数 | 近半年考察题数 | 近1年考察题数 | 已匹配 solution 题数 | CodeTop 总题数 | 题单链接 |",
        "| ---: | --- | ---: | ---: | ---: | ---: | ---: | --- |",
    ]

    for idx, s in enumerate(summaries_sorted, start=1):
        cname = s["name"]
        fname = f"{cname}.md"
        lines.append(
            f"| {idx} | {md_escape(cname)} | {s['r3_matched']} | {s['r6_matched']} | "
            f"{s['r12_matched']} | {s['matched']} | {s['total_codetop']} | [{fname}](./{fname}) |"
        )

    out_path = out_dir / "README.md"
    out_path.write_text("\n".join(lines) + "\n", encoding="utf-8", newline="\n")


def aggregate_all_companies(
    company_rows_list: list[tuple[str, list[dict[str, Any]]]],
) -> list[dict[str, Any]]:
    """Aggregate matched problems across all companies by rel_dir."""
    agg: dict[str, dict[str, Any]] = {}

    for cname, rows in company_rows_list:
        for row in rows:
            rel_dir = row["rel_dir"]
            existing = agg.get(rel_dir)
            if existing is None:
                existing = {
                    "fid_num": row["fid_num"],
                    "fid_display": row["fid_display"],
                    "title": row["title"],
                    "rel_dir": rel_dir,
                    "diff": row["diff"],
                    "freq_3m": 0,
                    "freq_6m": 0,
                    "freq_12m": 0,
                    "total_freq": 0,
                    "last_date": row["last_date"],
                    "langs": row["langs"],
                    "companies_3m": set(),
                    "companies_6m": set(),
                    "companies_12m": set(),
                    "companies_all": set(),
                }
                agg[rel_dir] = existing
            else:
                if existing["diff"] == "-" and row["diff"] != "-":
                    existing["diff"] = row["diff"]
                if row["last_date"] > existing["last_date"]:
                    existing["last_date"] = row["last_date"]

            existing["freq_3m"] += row["freq_3m"]
            existing["freq_6m"] += row["freq_6m"]
            existing["freq_12m"] += row["freq_12m"]
            existing["total_freq"] += row["total_freq"]
            if row["freq_3m"] > 0:
                existing["companies_3m"].add(cname)
            if row["freq_6m"] > 0:
                existing["companies_6m"].add(cname)
            if row["freq_12m"] > 0:
                existing["companies_12m"].add(cname)
            if row["total_freq"] > 0:
                existing["companies_all"].add(cname)

    result: list[dict[str, Any]] = []
    for rec in agg.values():
        rec["company_cnt_3m"] = len(rec.pop("companies_3m"))
        rec["company_cnt_6m"] = len(rec.pop("companies_6m"))
        rec["company_cnt_12m"] = len(rec.pop("companies_12m"))
        rec["company_cnt_all"] = len(rec.pop("companies_all"))
        result.append(rec)
    return result


def write_frequency_markdown(
    out_dir: pathlib.Path,
    fetched_at: str,
    company_count: int,
    aggregated_rows: list[dict[str, Any]],
) -> dict[str, int]:
    """Write 高频题总榜.md aggregating frequencies across all companies by time window."""
    windows = [
        (
            "freq_3m",
            "company_cnt_3m",
            "近3月",
            "近 3 个月高频榜",
            "#近-3-个月高频榜",
            "近3月频度 ↓ → 近半年频度 ↓ → 近1年频度 ↓ → 总频度 ↓ → 涉及公司数 ↓ → 最近考察时间 ↓",
            lambda x: (
                x["freq_3m"],
                x["freq_6m"],
                x["freq_12m"],
                x["total_freq"],
                x["company_cnt_3m"],
                x["last_date"],
                -x["fid_num"],
            ),
        ),
        (
            "freq_6m",
            "company_cnt_6m",
            "近半年",
            "近半年高频榜",
            "#近半年高频榜",
            "近半年频度 ↓ → 近3月频度 ↓ → 近1年频度 ↓ → 总频度 ↓ → 涉及公司数 ↓ → 最近考察时间 ↓",
            lambda x: (
                x["freq_6m"],
                x["freq_3m"],
                x["freq_12m"],
                x["total_freq"],
                x["company_cnt_6m"],
                x["last_date"],
                -x["fid_num"],
            ),
        ),
        (
            "freq_12m",
            "company_cnt_12m",
            "近1年",
            "近 1 年高频榜",
            "#近-1-年高频榜",
            "近1年频度 ↓ → 近半年频度 ↓ → 近3月频度 ↓ → 总频度 ↓ → 涉及公司数 ↓ → 最近考察时间 ↓",
            lambda x: (
                x["freq_12m"],
                x["freq_6m"],
                x["freq_3m"],
                x["total_freq"],
                x["company_cnt_12m"],
                x["last_date"],
                -x["fid_num"],
            ),
        ),
        (
            "total_freq",
            "company_cnt_all",
            "全部时间",
            "全部时间高频榜",
            "#全部时间高频榜",
            "总频度 ↓ → 近1年频度 ↓ → 近半年频度 ↓ → 近3月频度 ↓ → 涉及公司数 ↓ → 最近考察时间 ↓",
            lambda x: (
                x["total_freq"],
                x["freq_12m"],
                x["freq_6m"],
                x["freq_3m"],
                x["company_cnt_all"],
                x["last_date"],
                -x["fid_num"],
            ),
        ),
    ]

    window_results: list[tuple[tuple[Any, ...], list[dict[str, Any]]]] = []
    window_counts: dict[str, int] = {}
    for w in windows:
        freq_key = w[0]
        sort_key = w[6]
        rows = sorted(
            [r for r in aggregated_rows if r[freq_key] > 0],
            key=sort_key,
            reverse=True,
        )
        window_results.append((w, rows))
        window_counts[freq_key] = len(rows)

    lines = [
        "# CodeTop 高频面试题总榜（不区分公司 × solution）",
        "",
        "[← 返回公司总览](./README.md)",
        "",
        f"- **数据来源**：[CodeTop](https://codetop.cc/home)（采集时间：`{fetched_at}`）",
        (
            f"- **统计口径**：不区分公司，汇总全部 `{company_count}` 家公司中已匹配本地 `solution/` 的题目，"
            f"按题目累加各公司在不同时间窗口内的考察频度（共 `{len(aggregated_rows)}` 道不重复题目）"
        ),
        (
            "- **快速跳转**：[各时间窗口考得最多的题目](#各时间窗口考得最多的题目) · "
            "[近 3 个月高频榜](#近-3-个月高频榜) · "
            "[近半年高频榜](#近半年高频榜) · "
            "[近 1 年高频榜](#近-1-年高频榜) · "
            "[全部时间高频榜](#全部时间高频榜)"
        ),
        "",
        "## 各时间窗口考得最多的题目",
        "",
        "| 时间窗口 | 最高频题目（本地题解目录） | 题号 | 难度 | 窗口考察频度 | 涉及公司数 | 窗口覆盖题数 | 最近考察时间 |",
        "| --- | --- | ---: | :---: | ---: | ---: | ---: | :---: |",
    ]

    for w, rows in window_results:
        freq_key, comp_key, short_label, _, anchor, _, _ = w
        if not rows:
            lines.append(
                f"| [{short_label}]({anchor}) | - | - | - | 0 | 0 | 0 | - |"
            )
            continue
        top = rows[0]
        url = encode_solution_rel_url(top["rel_dir"])
        title_esc = md_escape(top["title"])
        last_date = top["last_date"] or "-"
        lines.append(
            f"| [{short_label}]({anchor}) | [{title_esc}]({url}) | {top['fid_display']} | {top['diff']} | "
            f"{top[freq_key]} | {top[comp_key]} | {len(rows)} | {last_date} |"
        )

    for w, rows in window_results:
        freq_key, comp_key, short_label, heading, _, rule_desc, _ = w
        lines.extend(
            [
                "",
                f"## {heading}",
                "",
                f"- **覆盖题数**：`{len(rows)}` 题（仅包含{short_label}至少被考察过 1 次的题目）",
                f"- **排序规则**：`{rule_desc}`",
                "",
                "| 排名 | 题号 | 题目（本地题解目录） | 难度 | 近3月 | 近半年 | 近1年 | 总频度 | 涉及公司数 | 最近考察时间 | 可用语言 |",
                "| ---: | ---: | --- | :---: | ---: | ---: | ---: | ---: | ---: | :---: | --- |",
            ]
        )
        for idx, row in enumerate(rows, start=1):
            url = encode_solution_rel_url(row["rel_dir"])
            title_esc = md_escape(row["title"])
            langs_str = md_escape(", ".join(row["langs"]))
            last_date = row["last_date"] or "-"
            lines.append(
                f"| {idx} | {row['fid_display']} | [{title_esc}]({url}) | {row['diff']} | "
                f"{row['freq_3m']} | {row['freq_6m']} | {row['freq_12m']} | {row['total_freq']} | "
                f"{row[comp_key]} | {last_date} | {langs_str} |"
            )

    out_path = out_dir / "高频题总榜.md"
    out_path.write_text("\n".join(lines) + "\n", encoding="utf-8", newline="\n")
    return window_counts


def main() -> None:
    parser = argparse.ArgumentParser(
        description="Build CodeTop per-company Markdown lists linked to solution/."
    )
    parser.add_argument(
        "--cache",
        type=pathlib.Path,
        default=DEFAULT_CACHE_PATH,
        help="Raw CodeTop JSON cache file.",
    )
    parser.add_argument(
        "--refresh",
        action="store_true",
        help="Ignore existing cache and re-fetch from CodeTop.",
    )
    args = parser.parse_args()

    by_slug, by_fid4 = build_solution_index()
    data = fetch_or_load_codetop_data(args.cache, refresh=args.refresh)
    fetched_at = str(
        data.get("fetched_at") or datetime.now().strftime("%Y-%m-%d %H:%M:%S")
    )

    CODETOP_OUT_DIR.mkdir(parents=True, exist_ok=True)
    summaries: list[dict[str, Any]] = []
    company_rows_list: list[tuple[str, list[dict[str, Any]]]] = []
    unmatched_total = 0
    unmatched_numeric_samples: list[tuple[str, dict[str, Any]]] = []

    for comp in data["companies"]:
        cname = comp["name"]
        if any(ch in cname for ch in '<>:"/\\|?*'):
            raise ValueError(
                f"Company name contains invalid Windows filename character: {cname!r}"
            )
        matched_rows, unmatched = match_and_sort_company(comp, by_slug, by_fid4)
        company_rows_list.append((cname, matched_rows))
        unmatched_total += len(unmatched)
        for um in unmatched:
            fid = str(um.get("fid") or "").strip()
            if fid.isascii() and fid.isdigit():
                unmatched_numeric_samples.append((cname, um))

        stats = write_company_markdown(
            CODETOP_OUT_DIR,
            cname,
            fetched_at,
            len(comp["items"]),
            matched_rows,
        )
        summaries.append({"name": cname, **stats})
        print(
            f"Generated {cname}.md: matched={stats['matched']}/{stats['total_codetop']} "
            f"(12m={stats['r12_matched']}, 6m={stats['r6_matched']}, 3m={stats['r3_matched']}, "
            f"unmatched={len(unmatched)})"
        )

    aggregated_rows = aggregate_all_companies(company_rows_list)
    freq_counts = write_frequency_markdown(
        CODETOP_OUT_DIR,
        fetched_at,
        len(summaries),
        aggregated_rows,
    )
    print(
        f"Generated 高频题总榜.md: unique={len(aggregated_rows)} "
        f"(3m={freq_counts['freq_3m']}, 6m={freq_counts['freq_6m']}, "
        f"12m={freq_counts['freq_12m']}, all={freq_counts['total_freq']})"
    )

    write_index_markdown(CODETOP_OUT_DIR, fetched_at, summaries)
    print(
        f"\nDone! Generated {len(summaries)} company files + 高频题总榜.md + README.md in {CODETOP_OUT_DIR}"
    )
    print(f"Total unmatched rows across all companies: {unmatched_total}")
    print(
        f"Unmatched rows with pure-digit frontend_question_id: {len(unmatched_numeric_samples)}"
    )
    for cname, um in unmatched_numeric_samples[:20]:
        print(
            f"  [unmatched-digit] {cname}: fid={um['fid']} slug={um['slug']} title={um['title']}"
        )


if __name__ == "__main__":
    main()
