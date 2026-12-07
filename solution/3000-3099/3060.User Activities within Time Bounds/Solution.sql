-- ============================================================================
-- 3060. 时间范围内的用户活动 - 方法一：窗口函数 + 时间函数
-- 
-- 【算法思路】
-- 要求同一用户在相同 session_type 下，存在两次连续会话的间隔不超过 12 小时。
-- 按 (user_id, session_type) 分组并按会话时间排序，使用窗口函数 LAG（或 Pandas shift(1)）
-- 获取同一用户同类型的上一次会话结束时间 prev_session_end。
-- 筛选满足 session_start <= prev_session_end + 12 小时的记录，对 user_id 去重并升序返回。
-- 
-- 【图示推演】
-- 某用户 Viewer 会话按时间排序：
--   会话 1: 10:00 ~ 11:00 -> prev_session_end = NULL
--   会话 2: 20:00 ~ 21:00 -> 20:00 - 11:00 = 9h <= 12h -> 命中！保留该 user_id
-- 最后对命中的 user_id 去重输出。
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，其中 n 为会话记录数，分区排序耗时 O(n log n)。
-- 空间复杂度：O(n)，窗口计算与去重所需的临时空间。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            user_id,
            session_start,
            -- 按用户与会话类型分区，用 LAG 获取上一次同类型会话的结束时间
            LAG(session_end) OVER (
                PARTITION BY user_id, session_type
                ORDER BY session_end
            ) AS prev_session_end
        FROM Sessions
    )
SELECT DISTINCT user_id
FROM T
-- 筛选本次开始时间距上次结束时间不超过 12 小时的用户并去重
WHERE session_start <= DATE_ADD(prev_session_end, INTERVAL 12 HOUR);
