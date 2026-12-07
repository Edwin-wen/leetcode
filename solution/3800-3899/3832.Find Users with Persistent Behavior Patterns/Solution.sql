-- ============================================================================
-- 3832. 查找具有持续行为模式的用户 - 方法一：筛选 + 分组 + 聚合
-- 
-- 【算法思路】
-- 首先按 (user_id, action_date) 统计每天的操作数，仅保留 cnt = 1 的记录，以满足「每天只执行一个操作」的要求。
-- 接着按 (user_id, action) 分区并按 action_date 升序编号 rn，利用「日期减去行号天数（action_date - rn）」的经典连续区间分组技巧，使同一用户同一操作的连续日期映射到相同的分组键 grp。
-- 最后按 (user_id, action, grp) 聚合出每段连续天数 streak_length 及起止日期，过滤 streak_length >= 5，对每个用户保留最长的一段，并按 streak_length 降序、user_id 升序输出。
-- 
-- 【图示推演】
-- 以用户 1 连续 5 天 login 为例：
--   日期: 01-01(rn=1), 01-02(rn=2), 01-03(rn=3), 01-04(rn=4), 01-05(rn=5)
--   grp = action_date - rn 天 -> 全部等于 2023-12-31（归为同一连续段）
--   聚合得 streak_length = 5 >= 5, start=01-01, end=01-05。
-- 
-- 【复杂度分析】
--  - 时间复杂度：O(n log n)，主要开销来自窗口函数/分组排序操作，n 为表行数。
--  - 空间复杂度：O(n)，用于存储中间分组与聚合结果。
-- ============================================================================

# Write your MySQL query statement below
WITH
    daily_counts AS (
        -- Step 1: Filter user dates with exactly one record per day (meeting the requirement of "exactly one action per day")
        SELECT
            user_id,
            action_date,
            action,
            -- 窗口函数统计每用户每天的操作次数，用于后续筛除多操作日期
            COUNT(*) OVER (PARTITION BY user_id, action_date) AS cnt
        FROM activity
    ),
    filtered_activity AS (
        -- Step 2: Filter out data with multiple actions on the same day
        SELECT user_id, action_date, action
        FROM daily_counts
        WHERE cnt = 1
    ),
    streak_groups AS (
        -- Step 3: Group consecutive dates using the method of subtracting row number from date
        SELECT
            user_id,
            action,
            action_date,
            -- 用日期减去分区内行号天数，将连续日期归入同一分组键 grp
            DATE_SUB(
                action_date,
                INTERVAL ROW_NUMBER() OVER (
                    PARTITION BY user_id, action
                    ORDER BY action_date
                ) DAY
            ) AS grp
        FROM filtered_activity
    ),
    streak_summary AS (
        -- Step 4: Calculate the length of each consecutive segment and only keep records with length >= 5
        SELECT
            user_id,
            action,
            COUNT(*) AS streak_length,
            MIN(action_date) AS start_date,
            MAX(action_date) AS end_date,
            -- Sort different streaks for each user to facilitate getting the maximum value later
            ROW_NUMBER() OVER (
                PARTITION BY user_id
                ORDER BY COUNT(*) DESC
            ) AS rnk
        FROM streak_groups
        GROUP BY user_id, action, grp
        -- 仅保留连续天数至少为 5 天的稳定行为序列
        HAVING streak_length >= 5
    )
-- Step 5: Extract the longest record for each qualified user and sort
SELECT user_id, action, streak_length, start_date, end_date
FROM streak_summary
WHERE rnk = 1
ORDER BY streak_length DESC, user_id ASC;
