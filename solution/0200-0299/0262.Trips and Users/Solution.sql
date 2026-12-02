-- ============================================================================
-- 262. 行程和用户 - 方法一：双连接过滤非封禁用户 + 按日聚合取消率
-- 
-- 【算法思路】
-- 题目要求统计 2013-10-01 至 2013-10-03 期间，乘客（client_id）和司机（driver_id）均未被封禁（banned = 'No'）的行程的每日取消率。
-- 因此将 Trips 表分别与 Users 表按 client_id = users_id 和 driver_id = users_id 进行两次关联，筛选出两端用户均未封禁且日期在指定范围内的有效行程。
-- 最后按 request_at（重命名为 Day）分组，统计非 'completed' 状态行程的占比（即平均值）并四舍五入保留两位小数。
-- 
-- 【图示推演】
-- 有效行程过滤流程：
--   Trips (request_at ∈ [2013-10-01, 2013-10-03])
--     ├─ 关联 Users(u1) on client_id = u1.users_id 且 u1.banned = 'No'
--     └─ 关联 Users(u2) on driver_id = u2.users_id 且 u2.banned = 'No'
--   按 Day 分组统计：Cancellation Rate = ROUND(取消行程数 / 有效总行程数, 2)
-- 
-- 【复杂度分析】
-- 时间复杂度：O(T + U)（哈希连接与分组聚合）或 O(T log U)（索引连接），其中 T、U 分别为行程表和用户表行数。
-- 空间复杂度：O(T + U)，用于连接后的中间结果及分组聚合状态。
-- 
-- 【语言实现说明】
-- MySQL 实现：两次 INNER JOIN Users 表并在 ON 条件中过滤 banned = 'No'，再按 request_at 分组用 AVG(status != 'completed') 一步求取取消率。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    request_at AS Day,
    -- 布尔表达式 status != 'completed' 求均值即为每日取消率，保留两位小数
    ROUND(AVG(status != 'completed'), 2) AS 'Cancellation Rate'
FROM Trips AS t
-- 两次连接 Users 表分别过滤被封禁的乘客与司机，WHERE 限定统计日期区间
JOIN Users AS u1 ON (t.client_id = u1.users_id AND u1.banned = 'No')
JOIN Users AS u2 ON (t.driver_id = u2.users_id AND u2.banned = 'No')
WHERE request_at BETWEEN '2013-10-01' AND '2013-10-03'
GROUP BY request_at;
