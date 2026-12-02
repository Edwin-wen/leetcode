# ============================================================================
# 262. 行程和用户 - 方法一：双连接过滤非封禁用户 + 按日聚合取消率
#
# 【算法思路】
# 题目要求统计 2013-10-01 至 2013-10-03 期间，乘客（client_id）和司机（driver_id）均未被封禁（banned = 'No'）的行程的每日取消率。
# 因此将 Trips 表分别与 Users 表按 client_id = users_id 和 driver_id = users_id 进行两次关联，筛选出两端用户均未封禁且日期在指定范围内的有效行程。
# 最后按 request_at（重命名为 Day）分组，统计非 'completed' 状态行程的占比（即平均值）并四舍五入保留两位小数。
#
# 【图示推演】
# 有效行程过滤流程：
#   Trips (request_at ∈ [2013-10-01, 2013-10-03])
#     ├─ 关联 Users(u1) on client_id = u1.users_id 且 u1.banned = 'No'
#     └─ 关联 Users(u2) on driver_id = u2.users_id 且 u2.banned = 'No'
#   按 Day 分组统计：Cancellation Rate = ROUND(取消行程数 / 有效总行程数, 2)
#
# 【复杂度分析】
# 时间复杂度：O(T + U)（哈希连接与分组聚合）或 O(T log U)（索引连接），其中 T、U 分别为行程表和用户表行数。
# 空间复杂度：O(T + U)，用于连接后的中间结果及分组聚合状态。
#
# 【语言实现说明】
# Pandas 实现：先按日期过滤，再两次 left merge 获取乘客与司机的 banned 状态并筛选均为 No 的记录，最后 groupby 统计取消数与总数并计算四舍五入比率。
# ============================================================================

import pandas as pd


def trips_and_users(trips: pd.DataFrame, users: pd.DataFrame) -> pd.DataFrame:
    # 1) temporal filtering
    # 筛选目标三天内的行程并将日期列重命名为 Day
    trips = trips[trips["request_at"].between("2013-10-01", "2013-10-03")].rename(
        columns={"request_at": "Day"}
    )

    # 2) filtering based not banned
    # 2.1) mappning the column 'banned' to `client_id` and `driver_id`
    # 分别关联乘客与司机的封禁状态并在随后过滤掉任一方被封禁的行程
    df_client = (
        pd.merge(trips, users, left_on="client_id", right_on="users_id", how="left")
        .drop(["users_id", "role"], axis=1)
        .rename(columns={"banned": "banned_client"})
    )
    df_driver = (
        pd.merge(trips, users, left_on="driver_id", right_on="users_id", how="left")
        .drop(["users_id", "role"], axis=1)
        .rename(columns={"banned": "banned_driver"})
    )
    df = pd.merge(
        df_client,
        df_driver,
        left_on=["id", "driver_id", "client_id", "city_id", "status", "Day"],
        right_on=["id", "driver_id", "client_id", "city_id", "status", "Day"],
        how="left",
    )
    # 2.2) filtering based on not banned
    df = df[(df["banned_client"] == "No") & (df["banned_driver"] == "No")]

    # 3) counting the cancelled and total trips per day
    # 标记取消状态并按 Day 分组统计每日取消数与有效总行程数
    df["status_cancelled"] = df["status"].str.contains("cancelled")
    df = df[["Day", "status_cancelled"]]
    df = df.groupby("Day").agg(
        {"status_cancelled": [("total_cancelled", "sum"), ("total", "count")]}
    )
    df.columns = df.columns.droplevel()
    df = df.reset_index()

    # 4) calculating the ratio
    # 计算每日取消率并保留两位小数
    df["Cancellation Rate"] = (df["total_cancelled"] / df["total"]).round(2)
    return df[["Day", "Cancellation Rate"]]
