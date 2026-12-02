-- ============================================================================
-- 1651. Hopper 公司查询 III - 方法一：递归 CTE + 滑动窗口
-- 
-- 【算法思路】
-- 题目要求计算 2020 年 1 月至 10 月每个连续 3 个月窗口（当月及随后两月）的平均行驶距离和时长。
-- 先用递归 CTE 生成 1~12 月完整月份表 Months，确保无订单月份以 0 参与统计。
-- 左连接 2020 年的 Rides 与 AcceptedRides 按月汇总后，利用窗口函数 ROWS BETWEEN CURRENT ROW AND 2 FOLLOWING
-- 计算 3 个月移动平均值，最后按月份升序取前 10 个月。
-- 
-- 【图示推演】
--   Months: 1, 2, 3, ..., 12
--   Ride（按月汇总）: month=1 -> (dist1, dur1), month=2 -> (0, 0), month=3 -> (dist3, dur3) ...
--   窗口计算（以 month=1 为例）：取当前行及后 2 行 [1, 2, 3] 求 AVG 并四舍五入保留 2 位小数
--   最终 ORDER BY month LIMIT 10 输出 1~10 月结果
-- 
-- 【复杂度分析】
-- 时间复杂度：O(R + A)，其中 R、A 分别为 Rides 和 AcceptedRides 表行数，月份数固定为 12。
-- 空间复杂度：O(1)，CTE 仅生成 12 行月份数据。
-- ============================================================================

# Write your MySQL query statement below
WITH RECURSIVE
    -- 递归 CTE 生成 1 到 12 月的完整月份序列
    Months AS (
        SELECT 1 AS month
        UNION ALL
        SELECT month + 1
        FROM Months
        WHERE month < 12
    ),
    Ride AS (
        SELECT
            month,
            -- 按月汇总行驶距离与时长，缺失月份用 0 填充
            SUM(IFNULL(ride_distance, 0)) AS ride_distance,
            SUM(IFNULL(ride_duration, 0)) AS ride_duration
        FROM Months AS m
        -- 左连接 2020 年的行程记录，保留无行程月份
        LEFT JOIN Rides AS r ON month = MONTH(requested_at) AND YEAR(requested_at) = 2020
        LEFT JOIN AcceptedRides AS a ON r.ride_id = a.ride_id
        GROUP BY month
    )
SELECT
    month,
    ROUND(
        AVG(ride_distance) OVER (
            ORDER BY month
            -- 窗口范围为当前月及随后两个月，计算 3 个月移动平均距离
            ROWS BETWEEN CURRENT ROW AND 2 FOLLOWING
        ),
        2
    ) AS average_ride_distance,
    ROUND(
        AVG(ride_duration) OVER (
            ORDER BY month
            ROWS BETWEEN CURRENT ROW AND 2 FOLLOWING
        ),
        2
    ) AS average_ride_duration
FROM Ride
ORDER BY month
-- 仅保留 1 月至 10 月的统计结果
LIMIT 10;
