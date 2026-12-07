-- ============================================================================
-- 2688. 查找活跃用户 - 方法一：窗口函数 LAG
-- 
-- 【算法思路】
-- 若某用户存在两次购买间隔不超过 7 天，则按时间排序后，必有某次购买与其紧邻的上一次购买间隔不超过 7 天。
-- 使用窗口函数 LAG(created_at, 1) OVER (PARTITION BY user_id ORDER BY created_at) 获取同一用户上一次购买日期，再用 DATEDIFF(created_at, prev_created_at) <= 7 筛选出活跃用户并去重。
-- 
-- 【图示推演】
-- 以 user_id = 6 的两次购买 2021-09-10、2021-09-14 为例：
-- 1. 按 user_id 分区并按 created_at 排序：
--    2021-09-10 -> prev_created_at = NULL
--    2021-09-14 -> prev_created_at = 2021-09-10，DATEDIFF = 4 <= 7（命中活跃）
-- 2. 外层对命中的 user_id 去重返回
-- 
-- 【复杂度分析】
--  - 时间复杂度：O(n log n)，窗口函数按用户分区排序耗时 O(n log n)，n 为 Users 表行数。
--  - 空间复杂度：O(n)，用于窗口排序与去重临时表。
-- ============================================================================

# Write your MySQL query statement
-- 对满足活跃条件的用户 ID 去重返回
SELECT DISTINCT user_id
FROM Users
WHERE
    user_id IN (
        SELECT user_id
        FROM (
            SELECT
                user_id,
                created_at,
                -- 使用 LAG 窗口函数取出同一用户按时间排序后的上一次购买日期
                LAG(created_at, 1) OVER (
                    PARTITION BY user_id
                    ORDER BY created_at
                ) AS prev_created_at
            FROM Users
        ) AS t
        -- 相邻两次购买间隔不超过 7 天即判定为活跃用户
        WHERE DATEDIFF(created_at, prev_created_at) <= 7
    );
