-- ============================================================================
-- 3601. 寻找燃油效率提升的驾驶员 - 方法一：分组统计 + 连接查询
-- 
-- 【算法思路】
-- 根据行程日期的月份将每条记录划分为上半年（1-6 月，half = 1）和下半年（7-12 月，half = 2），并计算每次行程的燃油效率 distance_km / fuel_consumed。
-- 按 (driver_id, half) 分组求平均燃油效率，再通过自连接或透视表将同一司机的上半年与下半年均值对齐，仅保留两半年均有记录且下半年均值严格高于上半年的司机。
-- 最后关联 drivers 表获取姓名，将均值与提升幅度四舍五入至 2 位小数，按提升幅度降序、姓名升序输出。
-- 
-- 【图示推演】
-- 司机 1 行程：上半年均值 = 10.00，下半年均值 = 12.50
-- 对齐两半年：12.50 > 10.00 -> 保留，efficiency_improvement = 2.50
-- 司机 2 仅有上半年行程 -> 透视/内连接后过滤掉
-- 最终按 efficiency_improvement DESC, driver_name ASC 排序输出
-- 
-- 【复杂度分析】
-- 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为行程记录数。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            driver_id,
            -- 计算每位司机在各半年的平均单次燃油效率
            AVG(distance_km / fuel_consumed) half_avg,
            CASE
                WHEN MONTH(trip_date) <= 6 THEN 1
                ELSE 2
            END half
        FROM trips
        -- 按司机与所属半年分组聚合
        GROUP BY driver_id, half
    )
SELECT
    t1.driver_id,
    d.driver_name,
    ROUND(t1.half_avg, 2) first_half_avg,
    ROUND(t2.half_avg, 2) second_half_avg,
    ROUND(t2.half_avg - t1.half_avg, 2) efficiency_improvement
FROM T t1
-- 自连接对齐同一司机的上半年 (t1) 与下半年 (t2)，并筛选效率提升者
JOIN T t2 ON t1.driver_id = t2.driver_id AND t1.half < t2.half AND t1.half_avg < t2.half_avg
JOIN drivers d ON t1.driver_id = d.driver_id
ORDER BY efficiency_improvement DESC, d.driver_name;
