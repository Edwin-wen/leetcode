-- ============================================================================
-- 3611. 查找超预订员工 - 方法一：分组聚合 + 连接查询
-- 
-- 【算法思路】
-- 从会议日期提取年份与周一至周日的周序号，按 (employee_id, year, week) 分组对会议时长求和，得到每位员工每周的会议总时长。
-- 筛选出每周会议总时长 >= 20 小时的记录（即会议密集周），再按员工分组统计密集周数 meeting_heavy_weeks。
-- 关联 employees 表并保留 meeting_heavy_weeks >= 2 的员工，最后按密集周数降序、员工姓名升序输出。
-- 
-- 【图示推演】
-- 员工 1：第 1 周共 22 小时（密集），第 2 周共 15 小时，第 3 周共 25 小时（密集）
-- 按周聚合后筛选 hours >= 20 -> 得到第 1 周、第 3 周
-- 按员工计数：meeting_heavy_weeks = 2 >= 2 -> 保留并关联员工信息输出
-- 
-- 【复杂度分析】
-- 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为会议记录数。
-- ============================================================================

# Write your MySQL query statement below
WITH
    week_meeting_hours AS (
        SELECT
            employee_id,
            YEAR(meeting_date) AS year,
            -- 使用 WEEK(meeting_date, 1) 按周一为一周起始计算周号
            WEEK(meeting_date, 1) AS week,
            SUM(duration_hours) hours
        FROM meetings
        -- 按员工、年份、周号分组汇总每周会议总时长
        GROUP BY 1, 2, 3
    ),
    intensive_weeks AS (
        SELECT
            employee_id,
            employee_name,
            department,
            count(1) AS meeting_heavy_weeks
        FROM week_meeting_hours
        JOIN employees USING (employee_id)
        -- 筛选会议密集周（时长 >= 20 小时）并按员工统计周数
        WHERE hours >= 20
        GROUP BY 1
    )
SELECT employee_id, employee_name, department, meeting_heavy_weeks
FROM intensive_weeks
-- 保留至少有 2 个会议密集周的员工并按要求排序
WHERE meeting_heavy_weeks >= 2
ORDER BY 4 DESC, 2;
