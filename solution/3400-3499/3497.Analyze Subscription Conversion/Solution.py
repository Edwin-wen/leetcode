# ============================================================================
# 3497. 分析订阅转化 - 方法一：分组 + 条件筛选 + 等值连接
# 【题目描述】
# 表：UserActivity
#
# +------------------+---------+
# | Column Name | Type |
# +------------------+---------+
# | user_id | int |
# | activity_date | date |
# | activity_type | varchar |
# | activity_duration| int |
# +------------------+---------+
# (user_id, activity_date, activity_type) 是这张表的唯一主键。
# activity_type 是('free_trial', 'paid', 'cancelled')中的一个。
# activity_duration 是用户当天在平台上花费的分钟数。
# 每一行表示一个用户在特定日期的活动。
#
# 订阅服务想要分析用户行为模式。公司提供7天免费试用，试用结束后，用户可以选择订阅 付费计划 或 取消。编写解决方案：
#
# - 查找从免费试用转为付费订阅的用户
#
# - 计算每位用户在 免费试用 期间的 平均每日活动时长（四舍五入至小数点后 2 位）
#
# - 计算每位用户在 付费 订阅期间的 平均每日活动时长（四舍五入到小数点后 2 位）
#
# 返回结果表以 user_id 升序 排序。
#
# 结果格式如下所示。
#
# 示例：
#
# 输入：
#
# UserActivity 表：
#
# +---------+---------------+---------------+-------------------+
# | user_id | activity_date | activity_type | activity_duration |
# +---------+---------------+---------------+-------------------+
# | 1 | 2023-01-01 | free_trial | 45 |
# | 1 | 2023-01-02 | free_trial | 30 |
# | 1 | 2023-01-05 | free_trial | 60 |
# | 1 | 2023-01-10 | paid | 75 |
# | 1 | 2023-01-12 | paid | 90 |
# | 1 | 2023-01-15 | paid | 65 |
# | 2 | 2023-02-01 | free_trial | 55 |
# | 2 | 2023-02-03 | free_trial | 25 |
# | 2 | 2023-02-07 | free_trial | 50 |
# | 2 | 2023-02-10 | cancelled | 0 |
# | 3 | 2023-03-05 | free_trial | 70 |
# | 3 | 2023-03-06 | free_trial | 60 |
# | 3 | 2023-03-08 | free_trial | 80 |
# | 3 | 2023-03-12 | paid | 50 |
# | 3 | 2023-03-15 | paid | 55 |
# | 3 | 2023-03-20 | paid | 85 |
# | 4 | 2023-04-01 | free_trial | 40 |
# | 4 | 2023-04-03 | free_trial | 35 |
# | 4 | 2023-04-05 | paid | 45 |
# | 4 | 2023-04-07 | cancelled | 0 |
# +---------+---------------+---------------+-------------------+
#
# 输出：
#
# +---------+--------------------+-------------------+
# | user_id | trial_avg_duration | paid_avg_duration |
# +---------+--------------------+-------------------+
# | 1 | 45.00 | 76.67 |
# | 3 | 70.00 | 63.33 |
# | 4 | 37.50 | 45.00 |
# +---------+--------------------+-------------------+
#
# 解释：
#
# - 用户 1:
#
# - 体验了 3 天免费试用，时长分别为 45，30 和 60 分钟。
#
# - 平均试用时长：(45 + 30 + 60) / 3 = 45.00 分钟。
#
# - 拥有 3 天付费订阅，时长分别为 75，90 和 65分钟。
#
# - 平均花费时长：(75 + 90 + 65) / 3 = 76.67 分钟。
#
# - 用户 2:
#
# - 体验了 3 天免费试用，时长分别为 55，25 和 50 分钟。
#
# - 平均试用时长：(55 + 25 + 50) / 3 = 43.33 分钟。
#
# - 没有转为付费订阅（只有 free_trial 和 cancelled 活动）。
#
# - 未包含在输出中，因为他未转换为付费用户。
#
# - 用户 3:
#
# - 体验了 3 天免费试用，时长分别为 70，60 和 80 分钟。
#
# - 平均试用时长：(70 + 60 + 80) / 3 = 70.00 分钟。
#
# - 拥有 3 天付费订阅，时长分别为 50，55 和 85 分钟。
#
# - 平均花费时长：(50 + 55 + 85) / 3 = 63.33 分钟。
#
# - 用户 4:
#
# - 体验了 2 天免费试用，时长分别为 40 和 35 分钟。
#
# - 平均试用时长：(40 + 35) / 2 = 37.50 分钟。
#
# - 在取消前有 1 天的付费订阅，时长为45分钟。
#
# - 平均花费时长：45.00 分钟。
#
# 结果表仅包括从免费试用转为付费订阅的用户（用户 1，3 和 4），并且以 user_id 升序排序。
#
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
