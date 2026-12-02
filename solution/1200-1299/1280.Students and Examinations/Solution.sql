-- ============================================================================
-- 1280. 学生们参加各科测试的次数 - 方法一：交叉连接 + 左连接分组统计
-- 【算法思路】
-- 要求输出每个学生对每一门科目的参加次数（包括 0 次），因此先将 Students 与 Subjects 做笛卡尔积（JOIN），生成全部（学生，科目）组合。
-- 再将组合结果 LEFT JOIN Examinations 表，匹配条件为 student_id 与 subject_name 均相等，保留未参加考试的记录（右表字段为 NULL）。
-- 最后按 student_id 和 subject_name 分组，用 COUNT(e.student_id) 统计非 NULL 行数（即实际考试次数，未参加自然计为 0），并按要求排序。
-- 【图示推演】
-- Students = {(1, Alice)}, Subjects = {Math, Physics}, Examinations = {(1, Math), (1, Math)}
--   1. Students JOIN Subjects -> (1, Alice, Math), (1, Alice, Physics)
--   2. LEFT JOIN Examinations -> (1, Alice, Math, 1), (1, Alice, Math, 1), (1, Alice, Physics, NULL)
--   3. GROUP BY + COUNT(e.student_id) -> (1, Alice, Math, 2), (1, Alice, Physics, 0)
-- 【复杂度分析】
-- 时间复杂度：O(S * C + E)，其中 S、C、E 分别为学生数、科目数和考试记录数；空间复杂度：O(S * C)。
-- ============================================================================

# Write your MySQL query statement below
SELECT student_id, student_name, subject_name, COUNT(e.student_id) AS attended_exams
FROM Students
-- 与科目表做笛卡尔积，生成所有（学生，科目）组合
JOIN Subjects
-- 左连接考试记录表，未参加考试的组合右侧为 NULL，COUNT 计为 0
LEFT JOIN Examinations AS e USING (student_id, subject_name)
GROUP BY 1, 3
ORDER BY 1, 3;
