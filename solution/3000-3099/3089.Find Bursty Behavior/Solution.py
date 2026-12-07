# ============================================================================
# 3089. 查找突发行为 - 方法一：自连接 + 分组统计
#
# 【算法思路】
# 1. 对 Posts 表按 user_id 自连接，筛选 p2.post_date 落在 [p1.post_date, p1.post_date + 6 天] 内的记录，再按 (user_id, post_id_1) 分组计数，得到以每条帖子日期为起点的连续 7 天发帖量（表 P）。
# 2. 筛选 2024-02-01 至 2024-02-28 的发帖记录，按 user_id 分组统计总数并除以 4，得到 2 月每周平均发帖量 avg_weekly_posts（表 T）。
# 3. 将 P 与 T 按 user_id 内连接，按用户聚合出最大 7 天发帖量 max_7day_posts，筛选满足 max_7day_posts >= avg_weekly_posts * 2 的用户并按 user_id 升序返回。
#
# 【图示推演】
# 以某用户 2 月共发 4 帖（2-01, 2-02, 2-03, 2-20）为例：
# 表 T：avg_weekly_posts = 4 / 4 = 1.0
# 表 P：以 2-01 为起点的 7 天窗口 [2-01, 2-07] 包含 3 帖，max_7day_posts = 3
# 判断：3 >= 1.0 * 2 成立，该用户满足突发行为条件。
#
# 【复杂度分析】
# 时间复杂度：O(n^2)，自连接在最坏情况下同用户两两配对。
# 空间复杂度：O(n^2)，用于存放自连接后的中间结果。
# ============================================================================

import pandas as pd


def find_bursty_behavior(posts: pd.DataFrame) -> pd.DataFrame:
    # Subquery P
    # 按 user_id 自连接并筛选 7 天滑动窗口内的帖子对
    p1 = pd.merge(posts, posts, on="user_id", suffixes=("_1", "_2"))
    p1 = p1[
        p1["post_date_2"].between(
            p1["post_date_1"], p1["post_date_1"] + pd.Timedelta(days=6)
        )
    ]
    p1 = p1.groupby(["user_id", "post_id_1"]).size().reset_index(name="cnt")

    # Subquery T
    # 统计 2024 年 2 月（按 4 周计）每个用户的周均发帖数
    t = posts[
        (posts["post_date"] >= "2024-02-01") & (posts["post_date"] <= "2024-02-28")
    ]
    t = t.groupby("user_id").size().div(4).reset_index(name="avg_weekly_posts")

    # Joining P and T
    merged_df = pd.merge(p1, t, on="user_id", how="inner")

    # Filtering
    # 筛选 7 天最大发帖量不少于周均两倍的用户并聚合排序
    filtered_df = merged_df[merged_df["cnt"] >= merged_df["avg_weekly_posts"] * 2]

    # Aggregating
    result_df = (
        filtered_df.groupby("user_id")
        .agg({"cnt": "max", "avg_weekly_posts": "first"})
        .reset_index()
    )
    result_df.columns = ["user_id", "max_7day_posts", "avg_weekly_posts"]

    # Sorting
    result_df.sort_values(by="user_id", inplace=True)

    return result_df
