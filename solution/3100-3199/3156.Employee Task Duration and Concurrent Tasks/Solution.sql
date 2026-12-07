-- ============================================================================
-- 3156. 员工任务持续时间和并发任务 - 方法一：时间点切分（扫描线）+ 连接统计
-- 
-- 【算法思路】
-- 重叠任务的总持续时间不能重复计算，同时还需要统计任意时刻的最大并发任务数。
-- 将每名员工所有任务的 start_time 和 end_time 去重合并并按时间排序，相邻时间点 [st, ed] 构成互不重叠的原子时间段。
-- 将原子时间段与原 Tasks 表连接，统计完全覆盖该时间段的任务数作为并发数；仅保留至少被 1 个任务覆盖的区间，累加其时长并向下取整为整小时，同时取最大并发数。
-- 
-- 【图示推演】
-- 假设员工 1001 有两个任务：[08:00, 09:00] 和 [08:30, 10:30]：
--   去重时间点 T: 08:00, 08:30, 09:00, 10:30
--   原子区间 P:   [08:00, 08:30] (并发=1, 0.5h)
--                 [08:30, 09:00] (并发=2, 0.5h)
--                 [09:00, 10:30] (并发=1, 1.5h)
--   聚合结果: 总时长 = FLOOR(0.5 + 0.5 + 1.5) = 2h，最大并发 = 2。
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n log n + n * k)，其中 n 为任务总数，k 为单个员工的任务数（排序与区间连接）。
-- 空间复杂度：O(n)，用于存储中间 CTE 表 T、P、S。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        -- 收集每位员工所有任务的起止时间点并去重，作为扫描线切分点
        SELECT DISTINCT employee_id, start_time AS st
        FROM Tasks
        UNION DISTINCT
        SELECT DISTINCT employee_id, end_time AS st
        FROM Tasks
    ),
    P AS (
        SELECT
            *,
            -- 使用 LEAD 窗口函数将相邻时间点配对为原子区间 [st, ed]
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
        INNER JOIN Tasks USING (employee_id)
        -- 连接原表筛选覆盖当前原子区间的所有任务，统计该区间的并发任务数
        WHERE P.st >= Tasks.start_time AND P.ed <= Tasks.end_time
        GROUP BY 1, 2, 3
    )
SELECT
    employee_id,
    -- 累加有效原子区间的秒数并换算为整小时（向下取整）
    FLOOR(SUM(TIME_TO_SEC(TIMEDIFF(ed, st)) / 3600)) AS total_task_hours,
    MAX(concurrent_count) AS max_concurrent_tasks
FROM S
GROUP BY 1
ORDER BY 1;
