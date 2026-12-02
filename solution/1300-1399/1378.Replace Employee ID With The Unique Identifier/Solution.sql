-- ============================================================================
-- 1378. 使用唯一标识码替换员工ID - 方法一：LEFT JOIN
-- 【算法思路】
-- 题目要求展示所有员工的唯一标识码 unique_id 和姓名 name，若员工没有对应的唯一标识码则填充 NULL。
-- 以 Employees 为左表，使用 LEFT JOIN 连接 EmployeeUNI 表，连接条件为两表的 id 相等，确保左表所有员工记录都被保留。
-- 【图示推演】
-- Employees: (1, Alice), (7, Bob), (11, Meir), (90, Winston), (3, Jonathan)
-- EmployeeUNI: (3, 1), (11, 2), (90, 3)
-- LEFT JOIN USING (id) 结果:
--   (NULL, Alice), (NULL, Bob), (2, Meir), (3, Winston), (1, Jonathan)
-- 【复杂度分析】
-- 时间复杂度：O(m + n)，其中 m、n 分别为两张表的行数（哈希连接/索引连接场景）。
-- 空间复杂度：O(m + n)，用于存储连接结果或中间哈希表。
-- ============================================================================

# Write your MySQL query statement below
SELECT unique_id, name
FROM Employees
-- 按 id 左连接 EmployeeUNI，保留无唯一标识码的员工并填充 NULL
LEFT JOIN EmployeeUNI USING (id);
