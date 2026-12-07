# ============================================================================
# 3642. 查找有两极分化观点的书籍 - 方法一：连接 + 分组聚合
# 【算法思路】
# 将 books 表与 reading_sessions 表按 book_id 内连接并按 book_id 分组，在聚合阶段一次算出每本书的评分极差（MAX - MIN）以及极端评分（<= 2 或 >= 4）占比并四舍五入到两位小数。
# 在 HAVING 中过滤出阅读次数 >= 5、同时存在 >= 4 和 <= 2 评分、且极端评分占比 >= 0.6（用整数乘法 5 * 极端次数 >= 3 * 总次数避免浮点误差）的书籍，最后按极化分数降序、书名降序排列。
# 【图示推演】
# books JOIN reading_sessions ON book_id -> GROUP BY book_id：
#   rating_spread = MAX(rating) - MIN(rating)
#   polarization_score = ROUND((SUM(rating<=2) + SUM(rating>=4)) / COUNT(1), 2)
#   HAVING 次数>=5 且 MAX>=4 且 MIN<=2 且 5*极端数>=3*总数 -> ORDER BY 分数 DESC, 书名 DESC
# 【复杂度分析】
# 时间复杂度：O(n log n)，主要由连接、分组聚合及结果排序决定；空间复杂度：O(n)。
#
# 【语言实现说明】
# Pandas 实现：合并两表后通过 groupby().agg() 计算各项指标，并使用 Decimal(ROUND_HALF_UP) 精确四舍五入极化分数。
# ============================================================================

import pandas as pd
from decimal import Decimal, ROUND_HALF_UP


def find_polarized_books(
    books: pd.DataFrame, reading_sessions: pd.DataFrame
) -> pd.DataFrame:
    df = books.merge(reading_sessions, on="book_id")
    # 按书籍信息分组，聚合最高分、最低分、极差、总次数与极端评分次数
    agg_df = (
        df.groupby(["book_id", "title", "author", "genre", "pages"])
        .agg(
            max_rating=("session_rating", "max"),
            min_rating=("session_rating", "min"),
            rating_spread=("session_rating", lambda x: x.max() - x.min()),
            count_sessions=("session_rating", "count"),
            low_or_high_count=("session_rating", lambda x: ((x <= 2) | (x >= 4)).sum()),
        )
        .reset_index()
    )

    # 使用 Decimal 四舍五入到两位小数计算极化分数
    agg_df["polarization_score"] = agg_df.apply(
        lambda r: float(
            (
                Decimal(int(r["low_or_high_count"]))
                / Decimal(int(r["count_sessions"]))
            ).quantize(
                Decimal("0.01"), rounding=ROUND_HALF_UP
            )
        ),
        axis=1,
    )

    # 筛选满足至少 5 次阅读、高低分共存且极端占比 >= 0.6 的书籍
    result = agg_df[
        (agg_df["count_sessions"] >= 5)
        & (agg_df["max_rating"] >= 4)
        & (agg_df["min_rating"] <= 2)
        & (5 * agg_df["low_or_high_count"] >= 3 * agg_df["count_sessions"])
    ]

    return result.sort_values(
        by=["polarization_score", "title"], ascending=[False, False]
    )[
        [
            "book_id",
            "title",
            "author",
            "genre",
            "pages",
            "rating_spread",
            "polarization_score",
        ]
    ]
