-- ============================================================================
-- 2238. 司机成为乘客的次数 - 方法一：去重司机 + 左连接计数
-- 【算法思路】
-- 需要统计每位出现过的司机作为乘客乘车的次数；若某司机从未当过乘客，其计数必须为 0。
-- 先用 CTE T 取出 Rides 表中所有不同的 driver_id，再将其与 Rides 表左连接（条件为 t.driver_id = r.passenger_id）。
-- 最后按 driver_id 分组并使用 COUNT(passenger_id) 统计非空匹配次数，未匹配到的司机自然计为 0。
-- 【图示推演】
-- 以 Rides 中 driver_id 为 7、11 为例：
--   T = {7, 11}
--   T LEFT JOIN Rides ON t.driver_id = r.passenger_id：
--     7  匹配到 2 行 (ride_id=4, 5) -> COUNT(passenger_id) = 2
--     11 匹配到 NULL                -> COUNT(passenger_id) = 0
-- 输出 (7, 2) 和 (11, 0)。
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，其中 n 为 Rides 表行数，用于去重、连接与分组。
-- 空间复杂度：O(n)，用于存储去重后的司机列表与分组结果。
-- ============================================================================

# Write your MySQL query statement below
-- 先提取所有出现过的去重司机 ID
WITH T AS (SELECT DISTINCT driver_id FROM Rides)
SELECT t.driver_id, COUNT(passenger_id) AS cnt
FROM T AS t
-- 左连接 Rides 表匹配该司机作为乘客的记录，保留零次乘客的司机
LEFT JOIN Rides AS r ON t.driver_id = r.passenger_id
GROUP BY 1;
