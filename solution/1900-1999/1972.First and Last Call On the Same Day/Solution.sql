-- ============================================================================
-- 1972. 同一天的第一个电话和最后一个电话 - 方法一：双向展开 + 窗口函数
-- 
-- 【算法思路】
-- 1. 通话记录是无向的，每个用户既可能是拨打者 caller_id，也可能是接收者 recipient_id，因此先通过 UNION ALL 将每条记录双向展开为 (user_id, peer_id, call_time)。
-- 2. 按「日期 + 用户」分组，分别用 FIRST_VALUE 按 call_time 升序与降序窗口函数，取出该用户当天第一通与最后一通电话的通话对象 first 和 last。
-- 3. 筛选 first = last 的记录并对 user_id 去重，即为所求用户。
-- 
-- 【图示推演】
-- Calls: (8, 4, 17:46), (4, 8, 19:57)
--   双向展开后用户 8 在 08-24 的通话：17:46(对4), 19:57(对4)
--   first = 4, last = 4 -> 相等 -> 用户 8 入选
--   同理用户 4 在 08-24 的 first = 8, last = 8 -> 用户 4 入选
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，其中 n 为通话记录条数，主要开销在窗口函数按日期与时间排序。
-- 空间复杂度：O(n)，用于存储双向展开后的临时表与窗口计算结果。
-- ============================================================================

# Write your MySQL query statement below
WITH
    s AS (
        SELECT *
        FROM Calls
        -- 双向展开通话记录，使拨打者与接收者均作为主体统计
        UNION ALL
        SELECT
            recipient_id,
            caller_id,
            call_time
        FROM Calls
    ),
    t AS (
        SELECT
            caller_id AS user_id,
            -- 按日期和用户分组，取当天最早一通电话的通话对象
            FIRST_VALUE(recipient_id) OVER (
                PARTITION BY DATE_FORMAT(call_time, '%Y-%m-%d'), caller_id
                ORDER BY call_time ASC
            ) AS first,
            -- 按日期和用户分组，取当天最晚一通电话的通话对象
            FIRST_VALUE(recipient_id) OVER (
                PARTITION BY DATE_FORMAT(call_time, '%Y-%m-%d'), caller_id
                ORDER BY call_time DESC
            ) AS last
        FROM s
    )
SELECT DISTINCT user_id
FROM t
-- 筛选同一天首尾通话对象相同的用户并去重
WHERE first = last;
