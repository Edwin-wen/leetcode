-- ============================================================================
-- 2783. 航班入座率和等待名单分析 - 方法一：左连接 + 分组
-- 【算法思路】
-- 1. 以 Flights 为主表 LEFT JOIN Passengers（避免遗漏无乘客预订的航班），按 flight_id 分组统计预订人数 COUNT(passenger_id)。
-- 2. 已确认座位数为 LEAST(预订人数, capacity)，等待名单人数为 GREATEST(预订人数 - capacity, 0)，最后按 flight_id 升序排列。
-- 【图示推演】
-- Flights: (1, cap=2), (2, cap=2), (3, cap=1)
-- Passengers 计数: flight 1 -> 2人, flight 2 -> 3人, flight 3 -> 0人
-- 结果: (1, booked=2, wait=0), (2, booked=2, wait=1), (3, booked=0, wait=0)
-- 【复杂度分析】
-- 时间复杂度：O((F + P) log F)；空间复杂度：O(F + P)，其中 F、P 分别为航班与乘客记录数。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    flight_id,
    -- 已订座人数受航班容量上限截断，取乘客数与容量的较小值
    LEAST(COUNT(passenger_id), capacity) AS booked_cnt,
    -- 候补人数为超出容量的部分，不足容量时取 0
    GREATEST(COUNT(passenger_id) - capacity, 0) AS waitlist_cnt
FROM Flights
-- 左连接乘客表以保留没有任何预订记录的航班
LEFT JOIN Passengers USING (flight_id)
GROUP BY 1
ORDER BY 1;
