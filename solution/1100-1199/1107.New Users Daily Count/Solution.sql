-- ============================================================================
-- 1107. 每日新用户统计 - 方法一：窗口函数求首次登录日 + 分组去重计数
-- 【算法思路】
-- 题目要求统计在 2019-06-30 之前 90 天内，每天首次登录的新用户数。
-- 先筛选 activity = 'login' 的记录，在 CTE 中用窗口函数 MIN(activity_date) OVER (PARTITION BY user_id) 求出每位用户的首次登录日期 login_date。
-- 外层过滤 DATEDIFF('2019-06-30', login_date) <= 90，按 login_date 分组并用 COUNT(DISTINCT user_id) 去重统计每日新增用户数。
-- 【图示推演】
-- 筛选 login 记录并求每人首次登录日：
--   user 1 -> 2019-05-01 (距 06-30 为 60 天 <= 90，保留)
--   user 2 -> 2019-06-21 (距 06-30 为 9 天  <= 90，保留)
--   user 3 -> 2019-01-01 (距 06-30 为 180 天 > 90，排除)
-- 按 login_date 分组去重计数得每日新用户数
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，按用户分区计算窗口最小值并按日期分组；空间复杂度：O(n)。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            user_id,
            -- 用窗口函数计算每位用户的最早登录日期作为首次登录日
            MIN(activity_date) OVER (PARTITION BY user_id) AS login_date
        FROM Traffic
        WHERE activity = 'login'
    )
SELECT login_date, COUNT(DISTINCT user_id) AS user_count
FROM T
-- 仅保留距 2019-06-30 不超过 90 天的首次登录记录，并按日去重计数
WHERE DATEDIFF('2019-06-30', login_date) <= 90
GROUP BY 1;
