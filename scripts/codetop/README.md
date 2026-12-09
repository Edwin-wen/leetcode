# CodeTop 面试题索引生成脚本说明

本目录用于从 [CodeTop](https://codetop.cc/home) 采集各公司高频面试题及近期考察频度，筛选匹配仓库本地 `solution/` 目录的 LeetCode 题目，并在 [codetop/](../../codetop/README.md) 下生成按近期考察热度排序的 Markdown 题单。

## 目录结构

| 文件 | 说明 |
| --- | --- |
| [build_codetop_md.py](./build_codetop_md.py) | 采集 CodeTop 数据、匹配 `solution/` 目录并生成 Markdown 的主脚本 |
| [codetop_raw.json](./codetop_raw.json) | 最近一次抓取的 CodeTop 原始数据缓存（已去除冗长 HTML 题面），支持离线重建 Markdown 与按公司增量断点缓存 |
| [README.md](./README.md) | 本说明文档 |

## 环境与本地运行

- **环境要求**：Python 3.10+，依赖 `requests`（可执行 `python -m pip install requests` 或使用仓库根目录 `requirements.txt` 安装）。
- **从仓库根目录运行**：

```bash
# 1. 重新抓取 CodeTop 最新数据（全部 22 家公司）并更新 codetop/ 下的全部 Markdown
python scripts/codetop/build_codetop_md.py --refresh

# 2. 仅基于本地缓存 codetop_raw.json 重新生成 Markdown（例如本地新增了 solution/ 题解后）
python scripts/codetop/build_codetop_md.py

# 3. 指定自定义缓存文件路径
python scripts/codetop/build_codetop_md.py --cache path/to/cache.json
```

> [!NOTE]
> 为避免触发 CodeTop 接口限流，脚本采用单线程限速请求，并在遇到 `HTTP 429` / `5xx` 时自动指数退避重试，同时每完成一家公司即写入一次缓存。全量 `--refresh` 通常耗时约 3–5 分钟。

## GitHub Actions 一键构建

仓库已配置手动触发工作流：[update-codetop.yml](../../.github/workflows/update-codetop.yml)（工作流名称：**Update CodeTop Index**）。

1. 打开 GitHub 仓库的 **Actions** 页面 → 左侧选择 **Update CodeTop Index** → 点击右侧 **Run workflow**。
2. 按需勾选参数并点击运行：

| 参数 | 默认值 | 说明 |
| --- | :---: | --- |
| `refresh` | `true` | 是否重新从 CodeTop 抓取最新数据；取消勾选则基于仓库内已有的 `codetop_raw.json` 重新生成 Markdown |
| `commit_changes` | `true` | 生成并校验全部链接通过后，自动将更新后的 `codetop/` 与 `scripts/codetop/codetop_raw.json` 提交并推送回当前分支 |

> [!IMPORTANT]
> 工作流已声明 `permissions: contents: write`。若仓库全局安全策略禁止 Actions 写入代码，请在仓库 **Settings → Actions → General → Workflow permissions** 中开启 **Read and write permissions**。

## 匹配、排序与输出规则

- **本地题目匹配策略**：
  1. 优先通过 `slug_title` 匹配 `solution/result.json` 并校验对应 `solution/<range>/<id>.<title>/` 目录真实存在；
  2. 其次对纯数字 `frontend_question_id` 回退匹配 `solution/<range>/<NNNN>.*` 目录；
  3. 自动过滤 `剑指 Offer`、`面试题`、`补充题` 等非 `solution/` 题库条目（同目录重复映射会自动合并，保留各窗口最大频度与最新考察日期）。
- **单公司排序规则**：
  `近1年频度 ↓ → 近半年频度 ↓ → 近3月频度 ↓ → 最近考察时间 ↓ → 总频度 ↓`
- **输出目录**：
  生成总览索引 [codetop/README.md](../../codetop/README.md)、全站跨公司聚合榜单 [codetop/高频题总榜.md](../../codetop/高频题总榜.md)（按近 3 月 / 近半年 / 近 1 年 / 全部时间汇总考察频度，筛选各时间段考得最多的题目）及全部 **22** 家公司的独立 `.md` 文件；表格中每道题目均使用相对路径（URL 编码）直接链接至 `../solution/<range>/<id>.<title>/`，并展示难度、近 3 月 / 近半年 / 近 1 年 / 总频度、最近考察时间及可用编程语言。
