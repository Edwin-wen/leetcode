# ============================================================================
# 3716. 寻找流失风险客户 - 方法一：分组统计 + 连接 + 条件筛选
#
# 【题目描述】
# 表：subscription_events
#
# +------------------+---------+
# | Column Name | Type |
# +------------------+---------+
# | event_id | int |
# | user_id | int |
# | event_date | date |
# | event_type | varchar |
# | plan_name | varchar |
# | monthly_amount | decimal |
# +------------------+---------+
# event_id 是这张表的唯一主键。
# event_type 可以是 start，upgrade，downgrade 或 cancel。
# plan_name 可以是 basic，standard，premium 或 NULL（当 event_type 是 cancel）。
# monthly_amount 表示此次事件后的月度订阅费用。
# 对于 cancel 的事件，monthly_amount 为 0。
#
# 编写一个解决方案来 寻找流失风险用户 - 出现预流失信号的用户。如果用户符合以下所有条件，则被视为 有流失风险 的客户：
#
# - 目前有 有效的订阅（他们的最后事件不是 cancel）。
#
# - 已在其订阅历史中 至少进行过一次 降级。
#
# - 他们 目前的订阅费用 低于历史最高订阅费用的 50%。
#
# - 已订阅 至少 60 天。
#
# 返回结果表按 days_as_subscriber 降序 排序，然后按 user_id 升序 排序。
#
# 结果格式如下所示。
#
# 示例：
#
# 输入：
#
# subscription_events 表：
#
# +----------+---------+------------+------------+-----------+----------------+
# | event_id | user_id | event_date | event_type | plan_name | monthly_amount |
# +----------+---------+------------+------------+-----------+----------------+
# | 1 | 501 | 2024-01-01 | start | premium | 29.99 |
# | 2 | 501 | 2024-02-15 | downgrade | standard | 19.99 |
# | 3 | 501 | 2024-03-20 | downgrade | basic | 9.99 |
# | 4 | 502 | 2024-01-05 | start | standard | 19.99 |
# | 5 | 502 | 2024-02-10 | upgrade | premium | 29.99 |
# | 6 | 502 | 2024-03-15 | downgrade | basic | 9.99 |
# | 7 | 503 | 2024-01-10 | start | basic | 9.99 |
# | 8 | 503 | 2024-02-20 | upgrade | standard | 19.99 |
# | 9 | 503 | 2024-03-25 | upgrade | premium | 29.99 |
# | 10 | 504 | 2024-01-15 | start | premium | 29.99 |
# | 11 | 504 | 2024-03-01 | downgrade | standard | 19.99 |
# | 12 | 504 | 2024-03-30 | cancel | NULL | 0.00 |
# | 13 | 505 | 2024-02-01 | start | basic | 9.99 |
# | 14 | 505 | 2024-02-28 | upgrade | standard | 19.99 |
# | 15 | 506 | 2024-01-20 | start | premium | 29.99 |
# | 16 | 506 | 2024-03-10 | downgrade | basic | 9.99 |
# +----------+---------+------------+------------+-----------+----------------+
#
# 输出：
#
# +----------+--------------+------------------------+-----------------------+--------------------+
# | user_id | current_plan | current_monthly_amount | max_historical_amount | days_as_subscriber |
# +----------+--------------+------------------------+-----------------------+--------------------+
# | 501 | basic | 9.99 | 29.99 | 79 |
# | 502 | basic | 9.99 | 29.99 | 70 |
# +----------+--------------+------------------------+-----------------------+--------------------+
#
# 解释：
#
# - 用户 501：
#
# - 当前订阅有效：最近一次事件是降级到基础（未取消）
#
# - 有降级记录：是，历史上有 2 次降级
#
# - 当前订阅（9.99）vs 最大订阅（29.99）：9.99/29.99 = 33.3%（少于 50%）
#
# - 订阅天数：1 月 1 日到 3 月 20 日 = 79 天（至少 60 天）
#
# - 结果：流失风险客户
#
# - 用户 502：
#
# - 当前订阅有效：最近一次事件是降级到基础（未取消）
#
# - 有降级记录：是，历史上有 1 次降级
#
# - 当前订阅（9.99）vs 最大订阅（29.99）：9.99/29.99 = 33.3%（少于 50%）
#
# - 订阅天数：1 月 5 日到 5 月 15 日 = 70 天（至少 60 天）
#
# - 结果：流失风险客户
#
# - 用户 503：
#
# - 当前订阅有效：最近一次事件是升级到高级（未取消）
#
# - 有降级记录：历史上没有降级
#
# - 结果：无风险客户（没有降级历史）
#
# - 用户 504：
#
# - 当前订阅有效：最近一次事件是取消
#
# - 结果：无风险客户（已取消订阅）
#
# - 用户 505：
#
# - 当前订阅有效：最近一次事件是升级到标准（未取消）
#
# - 有降级记录：历史上没有降级
#
# - 结果：无风险客户（没有降级历史）
#
# - 用户 506：
#
# - 当前订阅有效：最近一次事件是降级到标准（未取消）
#
# - 有降级记录：是，历史上有 1 次降级
#
# - 当前订阅（9.99）vs 最大订阅（29.99）：9.99/29.99 = 33.3%（少于 50%）
#
# - 订阅天数：1 月 20 日到 5 月 10 日 = 50 天（少于 60 天）
#
# - 结果：无风险客户（订阅时长不足）
#
# 结果表按 days_as_subscriber 降序排序，然后按 user_id 升序排序。
#
# 注意：days_as_subscriber 按照每个用户的第一个事件日期到最后一个事件日期进行计算。
#
# 【算法思路】
# 1. 先按用户分组并按 (event_date, event_id) 排序取最后一条记录，得到每位用户的最新事件类型、当前套餐与当前月费。
# 2. 再按 user_id 分组聚合历史统计信息：首日 start_date、末日 last_event_date、历史最高月费 max_historical_amount 与降级次数 downgrade_count。
# 3. 将最新状态与历史统计表按 user_id 连接，筛选满足四个条件的流失风险客户（未取消、降级 >= 1 次、当前月费 < 历史最高 50%、订阅天数 >= 60），最后按 days_as_subscriber 降序、user_id 升序输出。
#
# 【图示推演】
# 按 user_id 合并最新事件与历史统计：
#   U1: last=downgrade, current=10 < 0.5*30=15, downgrades=1, days=90>=60 -> 流失风险(保留)
#   U2: last=cancel -> 已取消(过滤)
#   U3: last=downgrade, current=20 >= 0.5*30=15 -> 费用未腰斩(过滤)
# 排序输出: 按 days_as_subscriber DESC, user_id ASC -> [U1]
#
# 【复杂度分析】
# 时间复杂度：O(n log n)，排序/窗口函数耗时 O(n log n)，分组连接与筛选耗时 O(n)。
# 空间复杂度：O(n)，用于存储中间表与连接结果。
# ============================================================================

import pandas as pd


def find_churn_risk_customers(subscription_events: pd.DataFrame) -> pd.DataFrame:
    subscription_events["event_date"] = pd.to_datetime(
        subscription_events["event_date"]
    )
    subscription_events = subscription_events.sort_values(
        ["user_id", "event_date", "event_id"]
    )
    # 按用户排序后取最后一条事件，得到当前订阅状态与月费
    last_events = (
        subscription_events.groupby("user_id")
        .tail(1)[["user_id", "event_type", "plan_name", "monthly_amount"]]
        .rename(
            columns={
                "event_type": "last_event_type",
                "plan_name": "current_plan",
                "monthly_amount": "current_monthly_amount",
            }
        )
    )

    # 按用户聚合订阅起止日期、历史最高月费与降级次数
    agg_df = (
        subscription_events.groupby("user_id")
        .agg(
            start_date=("event_date", "min"),
            last_event_date=("event_date", "max"),
            max_historical_amount=("monthly_amount", "max"),
            downgrade_count=("event_type", lambda x: (x == "downgrade").sum()),
        )
        .reset_index()
    )

    merged = pd.merge(agg_df, last_events, on="user_id", how="inner")
    merged["days_as_subscriber"] = (
        merged["last_event_date"] - merged["start_date"]
    ).dt.days

    # 筛选同时满足未取消、有过降级、月费低于峰值一半且满 60 天的客户
    result = merged[
        (merged["last_event_type"] != "cancel")
        & (merged["downgrade_count"] >= 1)
        & (merged["current_monthly_amount"] < 0.5 * merged["max_historical_amount"])
        & (merged["days_as_subscriber"] >= 60)
    ][
        [
            "user_id",
            "current_plan",
            "current_monthly_amount",
            "max_historical_amount",
            "days_as_subscriber",
        ]
    ]

    result = result.sort_values(
        ["days_as_subscriber", "user_id"], ascending=[False, True]
    ).reset_index(drop=True)
    return result
