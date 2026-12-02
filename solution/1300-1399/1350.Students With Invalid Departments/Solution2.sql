-- ============================================================================
-- 1350. 院系无效的学生 - 方法二：左连接
-- 【算法思路】
-- 将 Students 表左连接 Departments 表，连接条件为 s.department_id = d.id。
-- 若学生所属院系不存在，则右表对应字段 d.id 为 NULL，据此筛选即可。
-- 【图示推演】
-- Students LEFT JOIN Departments ON s.department_id = d.id:
-- (2, Alice, 1)  <-> (1, EE)  => d.id = 1 (有效)
-- (3, Bob, 11)   <-> NULL     => d.id IS NULL (无效，输出)
-- 【复杂度分析】
-- 时间复杂度：O(m + n)，空间复杂度：O(m + n)，其中 m、n 分别为两表行数。
-- ============================================================================

# Write your MySQL query statement below
SELECT s.id, s.name
FROM Students AS s
-- 按院系编号左连接院系表
LEFT JOIN Departments AS d ON s.department_id = d.id
-- 右表主键为空说明对应院系不存在
WHERE d.id IS NULL;
