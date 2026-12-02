-- ============================================================================
-- 1978. 上级经理已离职的公司员工 - 方法一：自左连接
-- 
-- 【算法思路】
-- 1. 员工的上级经理已离职，意味着员工的 manager_id 非空，但在 Employees 表中找不到对应的 employee_id。
-- 2. 将 Employees 表自左连接（e1.manager_id = e2.employee_id），筛选薪水小于 30000、e1.manager_id IS NOT NULL 且匹配失败（e2.employee_id IS NULL）的记录，按 employee_id 升序输出。
-- 
-- 【图示推演】
-- e1(id=11, salary=21000, mgr=6) LEFT JOIN e2(无 id=6)
--   -> e2.employee_id IS NULL 且 e1.salary < 30000 -> 员工 11 入选
--   -> 按 employee_id 升序排列返回
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，其中 n 为员工表行数，索引连接为 O(n)，排序为 O(n log n)。
-- 空间复杂度：O(n)，用于存储连接和排序的中间结果。
-- ============================================================================

# Write your MySQL query statement below
SELECT e1.employee_id
FROM Employees AS e1
-- 自左连接匹配上级经理记录
LEFT JOIN Employees AS e2 ON e1.manager_id = e2.employee_id
-- 筛选薪水低于 30000 且上级经理非空但已不在表中的员工
WHERE e1.salary < 30000 AND e1.manager_id IS NOT NULL AND e2.employee_id IS NULL
ORDER BY 1;
