-- ============================================================================
-- 3188. 查找得分最高的学生 II - 方法一：连接 + 分组 + 条件过滤
-- 
-- 【算法思路】
-- 首先通过 CTE（表 T）从 enrollments 中按学生分组，筛选出所有课程平均 GPA >= 2.5 的候选学生。
-- 随后将 T 与 students、courses 按专业内连接，得到候选学生本专业的所有必修课与选修课清单，再左连接 enrollments 获取每门课的成绩（未修课程 grade 为 NULL）。
-- 最后按 student_id 分组，在 HAVING 中同时校验三项条件：所有必修课均得 A、所有已修选修课均为 A 或 B、且已修选修课不少于 2 门。
-- 
-- 【图示推演】
--   CTE T: enrollments GROUP BY student_id HAVING AVG(GPA) >= 2.5
--   T JOIN students JOIN courses (major) -> 展开候选学生的全量专业课程
--   LEFT JOIN enrollments                -> 关联成绩（未修课 grade 为 NULL）
--   HAVING 必修得A数 = 必修总数 AND 已修选修数 = 选修得A/B数 AND 已修选修数 >= 2
-- 
-- 【复杂度分析】
-- 时间复杂度：取决于连接与分组策略（通常为 O(E + S * C) 级别），空间复杂度：O(S * C)。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT student_id
        FROM enrollments
        GROUP BY 1
        -- 先在 CTE 中筛出平均 GPA >= 2.5 的学生
        HAVING AVG(GPA) >= 2.5
    )
SELECT student_id
FROM T
JOIN students USING (student_id)
JOIN courses USING (major)
-- 左连接选课记录，使未修课程的 grade 保持为 NULL
LEFT JOIN enrollments USING (student_id, course_id)
GROUP BY 1
HAVING
    -- 校验所有本专业必修课均已修读且成绩为 A
    SUM(mandatory = 'yes' AND grade = 'A') = SUM(mandatory = 'yes')
    -- 校验所有已修选修课成绩均为 A 或 B，且至少修读 2 门
    AND SUM(mandatory = 'no' AND grade IS NOT NULL) = SUM(mandatory = 'no' AND grade IN ('A', 'B'))
    AND SUM(mandatory = 'no' AND grade IS NOT NULL) >= 2
ORDER BY 1;
