-- ============================================================================
-- 1978. 上级经理已离职的公司员工 - 方法二：NOT IN 子查询
-- 
-- 【算法思路】
-- 1. 直接用子查询获取当前仍在职的所有 employee_id 集合。
-- 2. 筛选 salary < 30000 且 manager_id NOT IN 该集合的员工（SQL 中 manager_id 为 NULL 时 NOT IN 判定为 UNKNOWN 自动过滤），最后按 employee_id 升序排列。
-- 
-- 【图示推演】
-- 在职集合：{1, 3, 11, 12, 13}
--   员工 11: salary=21000 < 30000, manager_id=6 NOT IN 在职集合 -> 入选
--   员工 12: manager_id=NULL -> 自动过滤
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，其中 n 为员工表行数。
-- 空间复杂度：O(n)，用于存储子查询结果集。
-- ============================================================================

# Write your MySQL query statement below
SELECT employee_id
FROM Employees
-- 筛选薪水低于 30000 且上级经理编号不在当前在职员工表中的记录
WHERE salary < 30000 AND manager_id NOT IN (SELECT employee_id FROM Employees)
ORDER BY 1;
