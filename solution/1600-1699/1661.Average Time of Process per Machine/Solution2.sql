-- ============================================================================
-- 1661. 每台机器的进程平均运行时间 - 方法二：分组统计（IF 表达式）
-- 
-- 【算法思路】
-- 与方法一思路一致，按 machine_id 分组后将 start 时间戳乘以 -1、end 时间戳乘以 1。
-- 使用更简洁的 IF(activity_type = 'start', -1, 1) * timestamp 替代 CASE WHEN，
-- 求均值后再乘以 2 并用 ROUND 保留 3 位小数。
-- 
-- 【图示推演】
--   机器 0：进程 0 (-0.712, +1.520)，进程 1 (-3.140, +4.120)
--   AVG = 1.788 / 4 = 0.447
--   ROUND(AVG * 2, 3) = 0.894
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n)，单次全表扫描与分组聚合。
-- 空间复杂度：O(m)，其中 m 为机器数量。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    machine_id,
    -- 用 IF 给 start/end 赋正负号，AVG 乘以 2 并保留 3 位小数
    ROUND(AVG(IF(activity_type = 'start', -1, 1) * timestamp) * 2, 3) AS processing_time
FROM Activity
GROUP BY 1;
