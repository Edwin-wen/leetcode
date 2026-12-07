-- ============================================================================
-- 2995. 观众变主播 - 方法一：窗口函数 + 等值连接
-- 【算法思路】
-- 在 CTE 中按 user_id 分区、session_start 升序使用 RANK() 标记每位用户的会话次序 rk。
-- 将 T 与原表 Sessions 按 user_id 连接，限定 rk = 1 且首次会话为 Viewer，同时统计原表中 session_type 为 Streamer 的会话数，最后按会话数和 user_id 降序排列。
-- 【图示推演】
-- 1. 按 session_start 排序得到首次会话：
--    user 101: rk=1 为 Viewer (符合前提) -> 匹配原表中所有 Streamer 会话并计数
--    user 102: rk=1 为 Streamer (不符合前提，过滤)
-- 2. 对满足条件的用户按 user_id 分组 COUNT(1)，再按 (sessions_count DESC, user_id DESC) 排序。
-- 【复杂度分析】
-- 时间复杂度 O(n log n)，窗口排序主导；空间复杂度 O(n)。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            user_id,
            session_type,
            -- 按用户分区、会话开始时间升序计算会话次序 rk
            RANK() OVER (
                PARTITION BY user_id
                ORDER BY session_start
            ) AS rk
        FROM Sessions
    )
SELECT user_id, COUNT(1) AS sessions_count
FROM T AS t
-- 将首次会话信息与原表按 user_id 等值连接
JOIN Sessions AS s USING (user_id)
-- 限定首次会话为 Viewer 且统计目标为 Streamer 会话
WHERE rk = 1 AND t.session_type = 'Viewer' AND s.session_type = 'Streamer'
GROUP BY 1
ORDER BY 2 DESC, 1 DESC;
