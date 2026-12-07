-- ============================================================================
-- 3497. 分析订阅转化 - 方法一：分组 + 条件筛选 + 等值连接
-- 【算法思路】
-- 首先过滤掉 activity_type = 「cancelled」 的记录，仅保留免费试用（free_trial）与付费（paid）活动。
-- 按 (user_id, activity_type) 分组计算每位用户在两类活动中的平均每日活动时长，并四舍五入保留 2 位小数。
-- 将 free_trial 与 paid 两组结果拆分为两张子表后按 user_id 做内连接（INNER JOIN），既保证只保留同时存在试用与付费记录的转化用户，又将两列均值拼到同一行，最后按 user_id 升序排序。
-- 【图示推演】
-- 以 UserActivity 中用户 1（有 free_trial 与 paid）和用户 2（仅有 free_trial 与 cancelled）为例：
--   1. 过滤 cancelled -> 保留用户 1 的 free_trial/paid 及用户 2 的 free_trial
--   2. 分组求均值并保留 2 位小数 -> 得到表 T
--   3. 拆为 F(free_trial) 与 P(paid) 并 INNER JOIN ON user_id -> 仅保留用户 1
--   4. 按 user_id 升序输出结果。
-- 【复杂度分析】
-- 时间复杂度：O(N log N)，其中 N 为活动记录数，分组聚合与最终排序耗时 O(N log N)。
-- 空间复杂度：O(N)，用于存储分组聚合后的中间结果表。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        -- 过滤 cancelled 后按用户与活动类型分组，计算平均时长并保留 2 位小数
        SELECT user_id, activity_type, ROUND(SUM(activity_duration) / COUNT(1), 2) duration
        FROM UserActivity
        WHERE activity_type != 'cancelled'
        GROUP BY user_id, activity_type
    ),
    -- 分别提取免费试用（F）与付费订阅（P）的聚合结果
    F AS (
        SELECT user_id, duration trial_avg_duration
        FROM T
        WHERE activity_type = 'free_trial'
    ),
    P AS (
        SELECT user_id, duration paid_avg_duration
        FROM T
        WHERE activity_type = 'paid'
    )
SELECT user_id, trial_avg_duration, paid_avg_duration
FROM F
-- 按 user_id 内连接 F 与 P，仅保留从试用转为付费的用户并升序排序
JOIN P USING (user_id)
ORDER BY 1;
