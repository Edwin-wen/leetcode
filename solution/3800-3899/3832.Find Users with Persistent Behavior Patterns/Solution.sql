-- ============================================================================
-- 3832. 查找具有持续行为模式的用户 - 方法一：筛选 + 分组 + 聚合
-- 
-- 【题目描述】
-- 表：activity
-- 
-- +--------------+---------+
-- | Column Name | Type |
-- +--------------+---------+
-- | user_id | int |
-- | action_date | date |
-- | action | varchar |
-- +--------------+---------+
-- (user_id, action_date, action) 是这张表的主键（值互不相同）。
-- 每一行代表一个用户在特定日期执行的具体操作。
-- 
-- 根据以下定义，编写一个解决方案来识别 行为稳定的用户：
-- 
--  - 一个用户如果存在一个 连续至少 5 天的行为序列满足以下条件，则认为他是 行为稳定 的：
-- 
--  - 该用户在该期间 每天只执行了一个操作。
-- 
--  - 这些连续的日子里，操作都是相同的。
-- 
--  - 如果一个用户有多个符合条件的序列，只考虑 最长 的那条序列。
-- 
-- 返回结果表按 streak_length 降序 排序，然后按 user_id 升序 排序。
-- 
-- 结果格式如下所示。
-- 
-- 示例：
-- 
-- 输入：
-- 
-- activity 表：
-- 
-- +---------+-------------+--------+
-- | user_id | action_date | action |
-- +---------+-------------+--------+
-- | 1 | 2024-01-01 | login |
-- | 1 | 2024-01-02 | login |
-- | 1 | 2024-01-03 | login |
-- | 1 | 2024-01-04 | login |
-- | 1 | 2024-01-05 | login |
-- | 1 | 2024-01-06 | logout |
-- | 2 | 2024-01-01 | click |
-- | 2 | 2024-01-02 | click |
-- | 2 | 2024-01-03 | click |
-- | 2 | 2024-01-04 | click |
-- | 3 | 2024-01-01 | view |
-- | 3 | 2024-01-02 | view |
-- | 3 | 2024-01-03 | view |
-- | 3 | 2024-01-04 | view |
-- | 3 | 2024-01-05 | view |
-- | 3 | 2024-01-06 | view |
-- | 3 | 2024-01-07 | view |
-- +---------+-------------+--------+
-- 
-- 输出：
-- 
-- +---------+--------+---------------+------------+------------+
-- | user_id | action | streak_length | start_date | end_date |
-- +---------+--------+---------------+------------+------------+
-- | 3 | view | 7 | 2024-01-01 | 2024-01-07 |
-- | 1 | login | 5 | 2024-01-01 | 2024-01-05 |
-- +---------+--------+---------------+------------+------------+
-- 
-- 解释：
-- 
--  - 用户 1：
-- 
--  - 从 2024 年 1 月 1 日至 2024 年 1 月 5 日连续五天执行 login 操作
-- 
--  - 每一天都恰好有一个操作，且操作相同
-- 
--  - 连续长度 = 5（满足最小要求）
-- 
--  - 行动在 2024-01-06 发生变化，结束连续计数
-- 
--  - 用户 2：
-- 
--  - 只连续执行了 4 天 click 操作
-- 
--  - 不满足最小连续计数 5 天的要求
-- 
--  - 从结果排除
-- 
--  - 用户 3：
-- 
--  - 连续 7 天执行了 view 操作
-- 
--  - 这是此用户的最长有效序列
-- 
--  - 包含在结果中
-- 
-- 结果表按 streak_length 降序排序，然后按 user_id 升序排序。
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
