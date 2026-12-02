-- ============================================================================
-- 1988. 找出每所学校的最低分数要求 - 方法一：左连接 + 分组取最小值
-- 
-- 【算法思路】
-- 1. 每所学校需要选择 Exam 中满足 student_count <= capacity 的最低分数线（分数越低，达标人数越多且不超过容量）。
-- 2. 使用 LEFT JOIN 将 Schools 与 Exam 按 s.capacity >= e.student_count 连接，确保没有可行分数线的学校也能保留。
-- 3. 按 school_id 分组，对 score 取 MIN 并用 IFNULL 将空值替换为 -1。
-- 
-- 【图示推演】
-- School(id=11, cap=151) LEFT JOIN Exam(student_count <= 151):
--   匹配分数线 {975(10), 966(60), 844(76), 749(76)} -> MIN = 749
--   若无匹配行 -> score 为 NULL -> IFNULL 转为 -1
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n * m)，其中 n、m 分别为 Schools 与 Exam 表行数。
-- 空间复杂度：O(n)，用于存储按 school_id 分组聚合结果。
-- ============================================================================

# Write your MySQL query statement below
-- 取每所学校可行分数线的最小值，无可行分数线时返回 -1
SELECT school_id, MIN(IFNULL(score, -1)) AS score
FROM Schools AS s
-- 左连接筛选容纳能力大于等于达标人数的所有分数线
LEFT JOIN Exam AS e ON s.capacity >= e.student_count
GROUP BY school_id;
