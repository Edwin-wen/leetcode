-- ============================================================================
-- 1645. Hopper 公司查询 II - 方法一：递归 CTE + 左连接 + 分组统计
-- 【算法思路】
-- 需要计算 2020 年 1 到 12 月每月「有接单的活跃司机占比」，无活跃司机或无接单的月份占比为 0。
-- 用递归 CTE Month 生成 1..12 月；CTE S 将 Month 左连接 Drivers 得到每月在册的活跃司机（入职年份 < 2020 或 2020 年且入职月份 <= 当月）。
-- CTE T 内连接 Rides 与 AcceptedRides 筛出 2020 年所有被接受的行程；最后 S 左连接 T（要求同司机、同月份且入职日期 <= 请求日期），按月用 COUNT(DISTINCT) 计算百分比并处理除零。
-- 【图示推演】
-- Month(1..12) --LEFT JOIN Drivers--> S(每月在册司机)
-- Rides --JOIN AcceptedRides (2020)--> T(2020年接单记录)
-- S --LEFT JOIN T (同司机/同月/join_date<=requested_at)-->
--   按 month 分组: ROUND(COUNT(DISTINCT t.driver_id)*100 / COUNT(DISTINCT s.driver_id), 2)
--   IFNULL(..., 0) 处理分母为 0 的月份
-- 【复杂度分析】
-- 时间复杂度：O(M * D + R)，其中 M=12 为月份数，D、R 分别为司机表和行程表的行数。
-- 空间复杂度：O(M * D + R)，用于存储中间 CTE 结果集。
-- ============================================================================

# Write your MySQL query statement below
WITH RECURSIVE
    -- 递归生成 1 到 12 月的完整月份维表
    Month AS (
        SELECT 1 AS month
        UNION
        SELECT month + 1
        FROM Month
        WHERE month < 12
    ),
    -- 关联截至当月已入职的在册司机列表
    S AS (
        SELECT month, driver_id, join_date
        FROM Month AS m
        LEFT JOIN Drivers AS d
            ON YEAR(d.join_date) < 2020
            OR (YEAR(d.join_date) = 2020 AND MONTH(d.join_date) <= month)
    ),
    -- 筛选 2020 年所有被接受的行程记录
    T AS (
        SELECT driver_id, requested_at
        FROM Rides
        JOIN AcceptedRides USING (ride_id)
        WHERE YEAR(requested_at) = 2020
    )
SELECT
    month,
    IFNULL(
        -- 计算当月接单司机占在册司机的百分比，分母为 0 时由 IFNULL 置 0
        ROUND(COUNT(DISTINCT t.driver_id) * 100 / COUNT(DISTINCT s.driver_id), 2),
        0
    ) AS working_percentage
FROM S AS s
LEFT JOIN T AS t
    ON s.driver_id = t.driver_id
    AND s.join_date <= t.requested_at
    AND s.month = MONTH(t.requested_at)
GROUP BY 1;
