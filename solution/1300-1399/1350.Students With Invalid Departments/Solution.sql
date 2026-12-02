-- ============================================================================
-- 1350. 院系无效的学生 - 方法一：子查询
-- 【算法思路】
-- 需要找出 Students 表中 department_id 不在 Departments 表中的学生。
-- 先用子查询取出 Departments 表的所有 id，再用 NOT IN 过滤 Students 表即可。
-- 【图示推演】
-- Departments.id = {1, 7, 13}
-- Students: (2, Alice, 1) -> 1 在集合中，保留
-- Students: (3, Bob, 11)  -> 11 不在集合中，输出 (3, Bob)
-- 【复杂度分析】
-- 时间复杂度：O(m + n)，空间复杂度：O(m)，其中 m、n 分别为两表行数。
-- ============================================================================

# Write your MySQL query statement below
SELECT id, name
FROM Students
-- 筛选院系编号不在 Departments 表中的学生
WHERE department_id NOT IN (SELECT id FROM Departments);
