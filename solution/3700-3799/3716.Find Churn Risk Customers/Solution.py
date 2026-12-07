# ============================================================================
# 3716. 寻找流失风险客户 - 方法一：分组统计 + 连接 + 条件筛选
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
