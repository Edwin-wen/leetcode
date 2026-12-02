-- ============================================================================
-- 1789. 员工的直属部门 - 方法一：合并
-- 
-- 【算法思路】
-- 员工的直属部门分为两类：一是明确标记了 primary_flag = 'Y' 的部门；二是仅隶属一个部门的员工对应的唯一部门。
-- 分别写出两条查询并用 UNION 合并去重即可得到所有员工的直属部门。
-- 
-- 【图示推演】
-- 查询 1：WHERE primary_flag = 'Y' -> 取出多部门员工的直属部门
-- 查询 2：GROUP BY employee_id HAVING COUNT(1) = 1 -> 取出单部门员工的唯一部门
-- UNION 合并两类结果并自动去重（若单部门员工标记为 'Y' 也不会重复）
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n)，两次扫描并按 employee_id 分组后合并去重。
-- 空间复杂度：O(n)，用于分组聚合与 UNION 去重临时表。
-- ============================================================================

# Write your MySQL query statement below
SELECT employee_id, department_id
FROM Employee
-- 筛选已明确标记 primary_flag = 'Y' 的直属部门
WHERE primary_flag = 'Y'
UNION
SELECT employee_id, department_id
FROM Employee
-- 按员工分组并筛选仅属于一个部门的记录，UNION 合并去重
GROUP BY 1
HAVING COUNT(1) = 1;
