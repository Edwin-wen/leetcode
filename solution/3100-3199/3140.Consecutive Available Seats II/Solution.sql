-- ============================================================================
-- 3140. 连续空余座位 II - 方法一：使用窗口函数
-- 
-- 【算法思路】
-- 先筛选出所有空闲座位（free = 1），使用窗口函数 RANK() 按 seat_id 升序排名。
-- 对于同一段连续空余座位，seat_id 与排名同步递增，因此差值 gid = seat_id - RANK() 保持不变；按 gid 分组即可求出每段连续空座的起止编号与长度，再用 RANK() 按长度降序筛选出最长的所有区间。
-- 
-- 【图示推演】
-- 示例：Cinema 中 free=1 的 seat_id 为 [1, 3, 4, 5]
--   计算 gid = seat_id - RANK()：
--     seat_id=1, rank=1 -> gid = 0
--     seat_id=3, rank=2 -> gid = 1
--     seat_id=4, rank=3 -> gid = 1
--     seat_id=5, rank=4 -> gid = 1
--   按 gid 分组：gid=0 -> [1,1] 长 1；gid=1 -> [3,5] 长 3（rk=1，输出）
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，窗口函数排序与分组排序开销，n 为表行数。
-- 空间复杂度：O(n)，CTE 中间结果集存储空间。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            *,
            -- 连续空闲座位的 seat_id 与排名之差 gid 相同，以此作为分组键
            seat_id - (RANK() OVER (ORDER BY seat_id)) AS gid
        FROM Cinema
        WHERE free = 1
    ),
    P AS (
        SELECT
            MIN(seat_id) AS first_seat_id,
            MAX(seat_id) AS last_seat_id,
            COUNT(1) AS consecutive_seats_len,
            -- 按每段连续空座的长度降序排名，以便同时保留所有并列最长区间
            RANK() OVER (ORDER BY COUNT(1) DESC) AS rk
        FROM T
        GROUP BY gid
    )
SELECT first_seat_id, last_seat_id, consecutive_seats_len
FROM P
-- 筛选出长度排名第一的最长连续空座区间并按起始编号升序输出
WHERE rk = 1
ORDER BY 1;
