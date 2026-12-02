-- ============================================================================
-- 2142. 每辆车的乘客人数 I - 方法一：左连接 + 窗口函数差分
-- 【算法思路】
-- 将 Buses 表与 Passengers 表按 p.arrival_time <= b.arrival_time 进行左连接并按 bus_id 分组，此时每辆车的 COUNT(passenger_id) 即为截止到该车到站时的累计乘客总数。
-- 按公交车到站时间 arrival_time 排序，使用窗口函数 LAG 取前一辆车的累计乘客数，两者相减即为本辆车实际接走的新乘客人数，最后按 bus_id 升序输出。
-- 【图示推演】
-- 设车辆到站时间: bus 1 (t=2), bus 2 (t=4), bus 3 (t=7); 乘客到达: t = 1, 5, 6, 7：
--   累计到达乘客数: bus 1 -> 1, bus 2 -> 1, bus 3 -> 4
--   相邻差分 (COUNT - LAG): bus 1 -> 1-0=1, bus 2 -> 1-1=0, bus 3 -> 4-1=3
-- 【复杂度分析】
-- 时间复杂度：O(B * P + B log B)，空间复杂度：O(B)，其中 B 和 P 分别为公交车数和乘客数。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    bus_id,
    -- 用本车累计乘客数减去按到站时间排序的上一辆车累计乘客数
    COUNT(passenger_id) - LAG(COUNT(passenger_id), 1, 0) OVER (
        ORDER BY b.arrival_time
    ) AS passengers_cnt
FROM Buses AS b
-- 左连接所有在该车到站前到达的乘客，确保无乘客的车辆也保留
LEFT JOIN Passengers AS p ON p.arrival_time <= b.arrival_time
GROUP BY 1
ORDER BY 1;
