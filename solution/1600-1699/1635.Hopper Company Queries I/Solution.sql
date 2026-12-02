-- ============================================================================
-- 1635. Hopper 公司查询 I - 方法一：递归 CTE + 左连接聚合
-- 【算法思路】
-- 题目要求输出 2020 年 1 到 12 月每月的活跃司机数与接受订单数，即使某月无订单也必须保留该月记录。
-- 先用递归 CTE 生成 1..12 的完整月份维表 Months，再用 CTE Ride 关联 Rides 与 AcceptedRides 统计 2020 年每月被接受的订单数。
-- 最后以 Months 为主表左连接入职时间不晚于当月（含 2020 年之前入职）的司机表，并左连接 Ride 表，按月分组计数并对空订单数用 IFNULL 补 0。
-- 【图示推演】
-- Months(1..12)
--   |-- LEFT JOIN Drivers (join_date <= 2020-month) -> COUNT(driver_id) 得活跃司机数
--   |-- LEFT JOIN Ride (2020年每月接单数)            -> IFNULL(cnt, 0) 得接单数
-- 按 month 分组输出 12 行完整报表
-- 【复杂度分析】
-- 时间复杂度：O(M * D + R)，其中 M=12 为月份数，D、R 分别为司机表和行程表的行数。
-- 空间复杂度：O(M + R)，用于存放月份 CTE 与按月聚合的临时结果。
-- ============================================================================

# Write your MySQL query statement below
WITH RECURSIVE
    -- 递归生成 1 到 12 月的完整月份维表
    Months AS (
        SELECT 1 AS month
        UNION ALL
        SELECT month + 1
        FROM Months
        WHERE month < 12
    ),
    -- 统计 2020 年每个月被司机接受的行程数量
    Ride AS (
        SELECT MONTH(requested_at) AS month, COUNT(1) AS cnt
        FROM Rides AS r
        JOIN AcceptedRides AS a ON r.ride_id = a.ride_id AND YEAR(requested_at) = 2020
        GROUP BY month
    )
SELECT
    m.month,
    COUNT(driver_id) AS active_drivers,
    IFNULL(r.cnt, 0) AS accepted_rides
FROM Months AS m
-- 左连接截至当月已入职的活跃司机（含 2020 年前入职）
LEFT JOIN Drivers AS d
    ON (m.month >= MONTH(d.join_date) AND YEAR(d.join_date) = 2020) OR YEAR(d.join_date) < 2020
-- 左连接月度接单统计，无订单月份由 IFNULL 补 0
LEFT JOIN Ride AS r ON m.month = r.month
GROUP BY month;
