-- ============================================================================
-- 3308. 寻找表现最佳的司机 - 方法一：等值连接 + 分组 + 窗口函数
-- 【算法思路】
-- 需要按每种燃料类型（fuel_type）找出平均评分最高、总行驶里程最大、总事故次数最少的司机，且并列第一时全部保留。
-- 先将 Drivers、Vehicles、Trips 三表等值连接并按 (fuel_type, driver_id) 分组聚合出 rating、distance、accidents；再用 RANK() 窗口函数按燃料类型分区排名，最后筛选 rk = 1 并按 fuel_type 升序输出。
-- 【图示推演】
-- Drivers JOIN Vehicles (driver_id) JOIN Trips (vehicle_id)
-- CTE T: GROUP BY fuel_type, driver_id -> ROUND(AVG(rating),2), SUM(distance), SUM(accidents)
-- CTE P: RANK() OVER (PARTITION BY fuel_type ORDER BY rating DESC, distance DESC, accidents ASC)
-- 最终查询: WHERE rk = 1 ORDER BY fuel_type
-- 【复杂度分析】
-- 时间复杂度：O(N log N)，其中 N 为连接后的行程记录数，分组与窗口排序占主导。
-- 空间复杂度：O(N)，用于存储临时 CTE 结果。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            fuel_type,
            driver_id,
            ROUND(AVG(rating), 2) rating,
            SUM(distance) distance,
            SUM(accidents) accidents
        FROM Drivers
        JOIN Vehicles USING (driver_id)
        JOIN Trips USING (vehicle_id)
        -- 三表连接后按燃料类型与司机分组，聚合平均评分、总里程和事故数
        GROUP BY fuel_type, driver_id
    ),
    P AS (
        SELECT
            *,
            -- 按燃料类型分区，依评分降序、里程降序、事故升序计算并列排名
            RANK() OVER (
                PARTITION BY fuel_type
                ORDER BY rating DESC, distance DESC, accidents
            ) rk
        FROM T
    )
SELECT fuel_type, driver_id, rating, distance
FROM P
-- 筛选每种燃料类型排名第一的司机并按燃料类型升序输出
WHERE rk = 1
ORDER BY 1;
