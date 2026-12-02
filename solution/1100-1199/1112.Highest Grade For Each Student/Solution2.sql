-- ============================================================================
-- 1112. 每位学生的最高成绩 - 方法二：子查询
-- 【算法思路】
-- 先在子查询中按 student_id 分组求出每位学生的最高成绩 MAX(grade)。
-- 外层查询通过 (student_id, grade) IN (...) 筛出达到最高分的记录，再按 student_id 分组取 MIN(course_id) 解决并列最高分情况，最后按 student_id 升序排序。
-- 【图示推演】
-- 子查询求最高分：{(1, 99), (2, 95), (3, 82)}
-- 外层筛选匹配行：(1,2,99), (2,2,95), (2,3,95), (3,3,82)
-- 按 student_id 分组取 MIN(course_id) -> (1,2,99), (2,2,95), (3,3,82)
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，分组聚合与排序开销，n 为表行数。
-- 空间复杂度：O(n)，用于存储子查询结果与分组哈希表。
-- ============================================================================

# Write your MySQL query statement below
-- 同分时取最小的 course_id
SELECT student_id, MIN(course_id) AS course_id, grade
FROM Enrollments
WHERE
    -- 筛选出成绩等于该学生最高分的记录
    (student_id, grade) IN (
        SELECT student_id, MAX(grade) AS grade
        FROM Enrollments
        GROUP BY 1
    )
GROUP BY 1
ORDER BY 1;
