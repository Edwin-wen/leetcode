-- ============================================================================
-- 3268. 查找重叠的班次 II - 方法一：合并 + 连接
-- 【算法思路】
-- 首先收集每个员工所有班次的起止时间点并去重（CTE T），再用窗口函数 LEAD(st) 将相邻时间点连成原子区间 [st, ed]（CTE P），与原表连接统计每个原子区间被多少个班次覆盖（CTE S），从而求出最大并发班次数。
-- 其次通过原表自连接（限定 t1.start_time < t2.start_time 且 t1.end_time > t2.start_time），用 TIMESTAMPDIFF 计算每对重叠班次的分钟数并按员工求和（CTE U）；最后左连接 S 与 U 按 employee_id 聚合输出。
-- 【图示推演】
-- 员工 1 班次：[09:00,17:00] 与 [15:00,20:00]：
-- 去重时间点 T: 09:00, 15:00, 17:00, 20:00
-- 原子区间 P: [09:00,15:00](并发1), [15:00,17:00](并发2), [17:00,20:00](并发1) -> max=2
-- 两两重叠时长 U: [15:00, min(17:00,20:00)] = 120 分钟。
-- 【复杂度分析】
-- 时间复杂度 O(n^2)（最坏单员工所有班次两两重叠），空间复杂度 O(n)。
-- ============================================================================

WITH
    T AS (
        -- 合并同一员工的所有班次起止时间点并去重
        SELECT DISTINCT employee_id, start_time AS st
        FROM EmployeeShifts
        UNION DISTINCT
        SELECT DISTINCT employee_id, end_time AS st
        FROM EmployeeShifts
    ),
    P AS (
        SELECT
            *,
            -- 用 LEAD 将相邻时间点组成不重叠的原子时间段 [st, ed]
            LEAD(st) OVER (
                PARTITION BY employee_id
                ORDER BY st
            ) AS ed
        FROM T
    ),
    S AS (
        SELECT
            P.*,
            COUNT(1) AS concurrent_count
        FROM P
        INNER JOIN EmployeeShifts USING (employee_id)
        -- 统计每个原子时间段同时被多少个班次覆盖
        WHERE P.st >= EmployeeShifts.start_time AND P.ed <= EmployeeShifts.end_time
        GROUP BY 1, 2, 3
    ),
    U AS (
        SELECT
            t1.employee_id,
            SUM(
                -- 自连接计算每对重叠班次的分钟数并累加总重叠时长
                TIMESTAMPDIFF(MINUTE, t2.start_time, LEAST(t1.end_time, t2.end_time))
            ) total_overlap_duration
        FROM EmployeeShifts t1
        JOIN EmployeeShifts t2
            ON t1.employee_id = t2.employee_id
            AND t1.start_time < t2.start_time
            AND t1.end_time > t2.start_time
        GROUP BY 1
    )
SELECT
    employee_id,
    MAX(concurrent_count) max_overlapping_shifts,
    IFNULL(AVG(total_overlap_duration), 0) total_overlap_duration
FROM S
LEFT JOIN U USING (employee_id)
GROUP BY 1
ORDER BY 1;
