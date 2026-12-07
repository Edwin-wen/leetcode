-- ============================================================================
-- 3057. 员工项目分配 - 方法一：分组统计 + 等值连接
-- 
-- 【算法思路】
-- 先按 employee_id 将 Project 表与 Employees 表连接，得到每条项目分配对应的团队 team，
-- 再按 team 分组求出每个团队的平均工作量 avg_workload。
-- 随后将团队平均工作量按 team 回连到项目分配记录上，筛选出 workload > avg_workload 的记录，
-- 最后按 employee_id、project_id 升序排列输出。
-- 
-- 【图示推演】
-- 连接 Project 与 Employees 后按 team 分组求均值：
--   Team A 均值 = 20 -> 筛选 Team A 中 workload > 20 的员工项目
--   Team B 均值 = 35 -> 筛选 Team B 中 workload > 35 的员工项目
-- 将筛选结果按 (employee_id ASC, project_id ASC) 排序。
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，其中 n 为记录数，连接聚合 O(n)，最终排序 O(n log n)。
-- 空间复杂度：O(n)，存储连接表与团队均值临时表。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        -- 在 CTE T 中按 team 分组计算各团队平均工作量
        SELECT team, AVG(workload) AS avg_workload
        FROM Project
        JOIN Employees USING (employee_id)
        GROUP BY 1
    )
SELECT
    employee_id,
    project_id,
    name AS employee_name,
    workload AS project_workload
FROM Project
JOIN Employees USING (employee_id)
-- 将项目分配记录与团队均值表按 team 连接
JOIN T USING (team)
-- 筛选工作量严格超过团队平均值的员工项目记录
WHERE workload > avg_workload
ORDER BY 1, 2;
