# ============================================================================
# 3056. 快照分析 - 方法一：等值连接 + 分组求和
#
# 【算法思路】
# 活动记录表 Activities 与用户年龄段表 Age 通过 user_id 关联。
# 先按 user_id 将两表等值连接，再按 age_bucket 分组汇总各年龄段在 send 与 open 上的总耗时，
# 分别除以该年龄段总耗时并乘以 100，使用 ROUND 四舍五入保留两位小数。
#
# 【图示推演】
# 连接后按 age_bucket 分组：
#   21-25 组：send 耗时 4.50，open 耗时 3.50，总计 8.00
#     send_perc = round(100 * 4.50 / 8.00, 2) = 56.25
#     open_perc = round(100 * 3.50 / 8.00, 2) = 43.75
# 缺失某一活动类型时按 0 处理，确保两列均有数值。
#
# 【复杂度分析】
# 时间复杂度：O(n + m)，其中 n、m 分别为两表行数，哈希连接与分组聚合均为线性。
# 空间复杂度：O(n + m)，存储连接及分组中间结果。
# ============================================================================

import pandas as pd


def snap_analysis(activities: pd.DataFrame, age: pd.DataFrame) -> pd.DataFrame:
    # 按 user_id 将活动表与年龄段表等值连接
    merged_df = pd.merge(activities, age, on="user_id")
    total_time_per_age_activity = (
        merged_df.groupby(["age_bucket", "activity_type"])["time_spent"]
        .sum()
        .reset_index()
    )
    # 将 send 与 open 两类活动耗时透视为两列，缺失值补 0
    pivot_df = total_time_per_age_activity.pivot(
        index="age_bucket", columns="activity_type", values="time_spent"
    ).reset_index()
    pivot_df = pivot_df.fillna(0)
    # 分别计算 send 与 open 耗时占总耗时的百分比并保留两位小数
    pivot_df["send_perc"] = round(
        100 * pivot_df["send"] / (pivot_df["send"] + pivot_df["open"]), 2
    )
    pivot_df["open_perc"] = round(
        100 * pivot_df["open"] / (pivot_df["send"] + pivot_df["open"]), 2
    )
    return pivot_df[["age_bucket", "send_perc", "open_perc"]]
