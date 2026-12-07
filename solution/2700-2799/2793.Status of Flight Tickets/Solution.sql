-- ============================================================================
-- 2793. 航班机票状态 - 方法一：RANK() 窗口函数
-- 
-- 【算法思路】
-- 将 Passengers 表与 Flights 表按 flight_id 连接，获取每张订单对应航班的座位容量 capacity。
-- 使用窗口函数 RANK() OVER (PARTITION BY flight_id ORDER BY booking_time) 按航班分组并按预订时间升序排名。
-- 若乘客的排名不超过 capacity，则状态为 Confirmed，否则为 Waitlist；最后按 passenger_id 升序输出。
-- 
-- 【图示推演】
-- 航班 1 (capacity = 2):
--   passenger 101 (booking_time = 08:00) -> rank = 1 <= 2 -> Confirmed
--   passenger 102 (booking_time = 09:00) -> rank = 2 <= 2 -> Confirmed
--   passenger 103 (booking_time = 10:00) -> rank = 3 >  2 -> Waitlist
-- 最终按 passenger_id 升序排列返回结果。
-- 
-- 【复杂度分析】
-- 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为乘客预订记录数（排序与窗口函数开销）。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    passenger_id,
    IF(
        (
            -- 按航班分组并按预订时间升序计算每位乘客的排名
            RANK() OVER (
                PARTITION BY flight_id
                ORDER BY booking_time
            )
        -- 排名不超过航班容量则确认出票，否则进入候补名单
        ) <= capacity,
        'Confirmed',
        'Waitlist'
    ) AS Status
FROM Passengers
-- 关联 Flights 表获取各航班的座位容量 capacity
JOIN Flights USING (flight_id)
-- 按乘客 ID 升序输出结果
ORDER BY passenger_id;
