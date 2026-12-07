-- ============================================================================
-- 3262. 查找重叠的班次 - 方法一：自连接 + 分组计数
-- 【算法思路】
-- 将 EmployeeShifts 表按 employee_id 自连接为 t1 与 t2，为避免同一对重叠班次被重复统计且排除自身，限定 t1.start_time < t2.start_time。
-- 在此有序前提下，两班次重叠的充要条件为 t1.end_time > t2.start_time。最后按 employee_id 分组计数，过滤掉无重叠的员工并按 employee_id 升序输出。
-- 【图示推演】
-- 员工 1 的班次：[08:00,12:00], [11:00,15:00], [14:00,18:00]：
-- 自连接且 t1.start < t2.start：
-- (08:00-12:00, 11:00-15:00): 12:00 > 11:00 -> 重叠
-- (11:00-15:00, 14:00-18:00): 15:00 > 14:00 -> 重叠
-- (08:00-12:00, 14:00-18:00): 12:00 <= 14:00 -> 不重叠，共 2 对。
-- 【复杂度分析】
-- 时间复杂度 O(n^2)（最坏单员工所有班次两两配对），空间复杂度 O(n)。
-- ============================================================================

SELECT
    t1.employee_id,
    COUNT(*) AS overlapping_shifts
FROM EmployeeShifts t1
JOIN EmployeeShifts t2
    ON t1.employee_id = t2.employee_id
    -- 限定 t1 早于 t2 开始且 t1 结束晚于 t2 开始，去重判定重叠
    AND t1.start_time < t2.start_time
    AND t1.end_time > t2.start_time
-- 按员工分组统计重叠班次数并升序排序
GROUP BY 1
HAVING overlapping_shifts > 0
ORDER BY 1;
