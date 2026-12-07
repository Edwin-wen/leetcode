-- ============================================================================
-- 2995. 观众变主播 - 方法一：窗口函数 + 等值连接
-- 【题目描述】
-- 表： Sessions
-- 
-- +---------------+----------+
-- | Column Name | Type |
-- +---------------+----------+
-- | user_id | int |
-- | session_start | datetime |
-- | session_end | datetime |
-- | session_id | int |
-- | session_type | enum |
-- +---------------+----------+
-- session_id 是这张表具有唯一值的列。
-- session_type 是一个 ENUM (枚举) 类型，包含(Viewer, Streamer)两个类别。
-- 这张表包含 user id, session start, session end, session id 和 session type。
-- 
-- 编写一个解决方案，找到 首次会话 为 观众身份 的用户，其 主播会话 数量。
-- 
-- 按照会话数量和 user_id 降序 排序返回结果表。
-- 
-- 结果格式如下例所示。
-- 
-- 示例 1：
-- 
-- 输入：
-- Sessions table:
-- +---------+---------------------+---------------------+------------+--------------+
-- | user_id | session_start | session_end | session_id | session_type |
-- +---------+---------------------+---------------------+------------+--------------+
-- | 101 | 2023-11-06 13:53:42 | 2023-11-06 14:05:42 | 375 | Viewer |
-- | 101 | 2023-11-22 16:45:21 | 2023-11-22 20:39:21 | 594 | Streamer |
-- | 102 | 2023-11-16 13:23:09 | 2023-11-16 16:10:09 | 777 | Streamer |
-- | 102 | 2023-11-17 13:23:09 | 2023-11-17 16:10:09 | 778 | Streamer |
-- | 101 | 2023-11-20 07:16:06 | 2023-11-20 08:33:06 | 315 | Streamer |
-- | 104 | 2023-11-27 03:10:49 | 2023-11-27 03:30:49 | 797 | Viewer |
-- | 103 | 2023-11-27 03:10:49 | 2023-11-27 03:30:49 | 798 | Streamer |
-- +---------+---------------------+---------------------+------------+--------------+
-- 输出：
-- +---------+----------------+
-- | user_id | sessions_count |
-- +---------+----------------+
-- | 101 | 2 |
-- +---------+----------------+
-- 解释
--  - user_id 101，在 2023-11-06 13:53:42 以观众身份开始了他们的初始会话，随后进行了两次主播会话，所以计数为 2。
--  - user_id 102，尽管有两个会话，但初始会话是作为主播，因此将排除此用户。
--  - user_id 103 只参与了一次会话，即作为主播，因此不会考虑在内。
--  - User_id 104 以观众身份开始了他们的第一次会话，但没有后续会话，因此不会包括在最终计数中。
-- 输出表按照会话数量和 user_id 降序排序。
-- 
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
