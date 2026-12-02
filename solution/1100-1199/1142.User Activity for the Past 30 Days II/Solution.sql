-- ============================================================================
-- 1142. 查询近 30 天活跃用户数 II - 方法一：CTE 分组聚合
-- 【算法思路】
-- 先在 CTE T 中过滤截至 2019-07-27（含）的近 30 天活动记录，按 user_id 分组并用 COUNT(DISTINCT session_id) 统计每个活跃用户的有效会话数。
-- 外层对每个用户的会话数求平均值 AVG(sessions)，保留两位小数 ROUND(..., 2)，并用 IFNULL(..., 0) 处理窗口内无活跃用户的空表情况。
-- 【图示推演】
-- 窗口 [2019-06-28, 2019-07-27] 按 user_id 分组统计会话数：
--   user 1 -> 1 个会话, user 2 -> 2 个会话, user 3 -> 1 个会话
-- 外层求均值：(1 + 2 + 1) / 3 = 1.33（空表时 IFNULL 返回 0）
-- 【复杂度分析】
-- 时间复杂度：O(n)，n 为 Activity 表行数。
-- 空间复杂度：O(u)，u 为活跃用户数。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        -- 按用户统计近 30 天内去重后的有效会话数
        SELECT COUNT(DISTINCT session_id) AS sessions
        FROM Activity
        WHERE activity_date <= '2019-07-27' AND DATEDIFF('2019-07-27', activity_date) < 30
        GROUP BY user_id
    )
-- 对各用户会话数求均值并保留两位小数，空结果补 0
SELECT IFNULL(ROUND(AVG(sessions), 2), 0) AS average_sessions_per_user
FROM T;
