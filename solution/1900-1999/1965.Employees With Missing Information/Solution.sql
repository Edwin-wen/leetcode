-- ============================================================================
-- 1965. 丢失信息的雇员 - 方法一：子查询 + UNION 合并
-- 
-- 【算法思路】
-- 1. 丢失信息等价于雇员仅出现在 Employees 表或仅出现在 Salaries 表中（即两表的对称差集）。
-- 2. 先用 NOT IN 子查询找出存在于 Employees 但不在 Salaries 中的 employee_id，再找出存在于 Salaries 但不在 Employees 中的 employee_id。
-- 3. 使用 UNION 将两部分结果合并去重，最后按 employee_id 升序排列。
-- 
-- 【图示推演】
-- Employees: {2, 4, 5}   Salaries: {1, 4, 5}
--   Employees - Salaries = {2}
--   Salaries  - Employees = {1}
--   UNION + ORDER BY 1   => [1, 2]
-- 
-- 【复杂度分析】
-- 时间复杂度：O((n + m) log(n + m))，其中 n、m 分别为两表行数，主要开销在反连接与结果排序。
-- 空间复杂度：O(n + m)，用于存储合并后的临时结果集。
-- ============================================================================

# Write your MySQL query statement below
SELECT employee_id
FROM Employees
-- 筛选有姓名但缺失薪水记录的雇员
WHERE employee_id NOT IN (SELECT employee_id FROM Salaries)
UNION
SELECT employee_id
FROM Salaries
-- 筛选有薪水但缺失姓名记录的雇员
WHERE employee_id NOT IN (SELECT employee_id FROM Employees)
-- 按第一列 employee_id 升序输出
ORDER BY 1;
