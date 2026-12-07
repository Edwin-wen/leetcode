-- ============================================================================
-- 3182. 查找得分最高的学生 - 方法一：连接表 + 分组
-- 
-- 【算法思路】
-- 先将 students 与 courses 按 major 内连接，得到每个学生本专业应修的全部课程清单。
-- 再按 (student_id, course_id) 左连接 enrollments 表，若学生未修某门专业课则其 grade 为 NULL。
-- 按 student_id 分组，使用 HAVING SUM(grade = 'A') = COUNT(major) 筛选出本专业所有课程均已修读且全部获得 A 的学生，最后按 student_id 升序排序。
-- 
-- 【图示推演】
--   students JOIN courses ON major -> 生成 (学生, 本专业应修课) 全量对
--   LEFT JOIN enrollments          -> 补充成绩 grade（未选课为 NULL）
--   GROUP BY student_id            -> COUNT(major) = 应修总数，SUM(grade='A') = 得 A 数
--   HAVING 两者相等                -> 仅保留全专业课均拿 A 的学生
-- 
-- 【复杂度分析】
-- 时间复杂度：取决于连接与分组策略（通常为 O(S * C + E) 级别），空间复杂度：O(S * C)。
-- ============================================================================

# Write your MySQL query statement below
SELECT student_id
FROM students
-- 按专业内连接，列出每个学生应修的全部专业课程
JOIN courses USING (major)
-- 左连接选课成绩表，保留未修课程（grade 为 NULL）
LEFT JOIN enrollments USING (student_id, course_id)
GROUP BY 1
-- 筛选得 A 的课程数等于本专业应修课程总数的学生
HAVING SUM(grade = 'A') = COUNT(major)
ORDER BY 1;
