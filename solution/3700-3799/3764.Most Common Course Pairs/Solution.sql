-- ============================================================================
-- 3764. 最常见的课程组合 - 方法一：分组统计 + 窗口位移
-- 
-- 【算法思路】
-- 首先按 user_id 分组，筛选出完成课程数 >= 5 且平均评分 >= 4 的顶尖学生（top_students）。
-- 接着仅保留这些顶尖学生的完课记录，按 user_id 分区、completion_date 升序排列，利用窗口函数 LEAD（或 pandas 的 shift(-1)）取出每门课紧接着完成的下一门课，构成连续课程对 (first_course, second_course)。
-- 过滤掉每个学生最后一门课对应的空值后，按 (first_course, second_course) 分组计数，并按频次降序、两门课程名称升序排列输出。
-- 
-- 【图示推演】
-- 假设顶尖学生 u1 按日期完成的课程为: A -> B -> C：
-- 窗口 LEAD / shift(-1) 生成相邻对：
--   (A, B), (B, C), (C, NULL)
-- 过滤掉 second_course 为 NULL 的记录，保留 (A, B) 与 (B, C)。
-- 汇总所有顶尖学生的课程对，按 (first_course, second_course) 统计出现次数并排序。
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，主要开销在于按用户和完成日期排序及最终结果排序。
-- 空间复杂度：O(n)，用于存储筛选后的中间表与课程对计数结果。
-- ============================================================================

# Write your MySQL query statement below
WITH
    top_students AS (
        SELECT user_id
        FROM course_completions
        GROUP BY user_id
        -- 筛选完成至少 5 门课程且平均评分不低于 4 的顶尖学生
        HAVING COUNT(1) >= 5 AND AVG(course_rating) >= 4
    ),
    course_pairs AS (
        SELECT
            course_name AS first_course,
            -- 用窗口函数 LEAD 按完成日期取同一用户的下一门课程构成连续课程对
            LEAD(course_name) OVER (
                PARTITION BY user_id
                ORDER BY completion_date
            ) second_course
        FROM top_students
        JOIN course_completions USING (user_id)
    )
SELECT
    *,
    COUNT(1) transition_count
FROM course_pairs
-- 过滤每个学生最后一门课产生的 NULL，按课程对分组计数并排序
WHERE second_course IS NOT NULL
GROUP BY 1, 2
ORDER BY 3 DESC, 1, 2;
