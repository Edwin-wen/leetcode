# ============================================================================
# 3497. 分析订阅转化 - 方法一：分组 + 条件筛选 + 等值连接
# 【算法思路】
# 首先过滤掉 activity_type = 「cancelled」 的记录，仅保留免费试用（free_trial）与付费（paid）活动。
# 按 (user_id, activity_type) 分组计算每位用户在两类活动中的平均每日活动时长，并四舍五入保留 2 位小数。
# 将 free_trial 与 paid 两组结果拆分为两张子表后按 user_id 做内连接（INNER JOIN），既保证只保留同时存在试用与付费记录的转化用户，又将两列均值拼到同一行，最后按 user_id 升序排序。
# 【图示推演】
# 以 UserActivity 中用户 1（有 free_trial 与 paid）和用户 2（仅有 free_trial 与 cancelled）为例：
#   1. 过滤 cancelled -> 保留用户 1 的 free_trial/paid 及用户 2 的 free_trial
#   2. 分组求均值并保留 2 位小数 -> 得到表 T
#   3. 拆为 F(free_trial) 与 P(paid) 并 INNER JOIN ON user_id -> 仅保留用户 1
#   4. 按 user_id 升序输出结果。
# 【复杂度分析】
# 时间复杂度：O(N log N)，其中 N 为活动记录数，分组聚合与最终排序耗时 O(N log N)。
# 空间复杂度：O(N)，用于存储分组聚合后的中间结果表。
#
# 【语言实现说明】
# Python 版本使用 pandas 过滤 cancelled 后 groupby 求均值，加上 0.0001 避免银行家舍入边界误差再 round(2)，最后内连接并排序。
# ============================================================================

import pandas as pd


def analyze_subscription_conversion(user_activity: pd.DataFrame) -> pd.DataFrame:
    # 过滤掉已取消（cancelled）的活动记录
    df = user_activity[user_activity["activity_type"] != "cancelled"]

    df_grouped = (
        # 按用户和活动类型分组计算平均时长，加微偏量后四舍五入保留两位小数
        df.groupby(["user_id", "activity_type"])["activity_duration"]
        .mean()
        .add(0.0001)
        .round(2)
        .reset_index()
    )

    df_free_trial = (
        df_grouped[df_grouped["activity_type"] == "free_trial"]
        .rename(columns={"activity_duration": "trial_avg_duration"})
        .drop(columns=["activity_type"])
    )

    df_paid = (
        df_grouped[df_grouped["activity_type"] == "paid"]
        .rename(columns={"activity_duration": "paid_avg_duration"})
        .drop(columns=["activity_type"])
    )

    # 对试用表与付费表按 user_id 做内连接，仅保留成功转化用户并升序排列
    result = df_free_trial.merge(df_paid, on="user_id", how="inner").sort_values(
        "user_id"
    )

    return result
