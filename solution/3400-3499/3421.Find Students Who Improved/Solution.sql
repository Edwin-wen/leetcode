-- ============================================================================
-- 3421. 查找进步的学生 - 方法一：窗口函数 + 自连接 + 条件过滤
-- 
-- 【算法思路】
-- 在 CTE RankedScores 中按 (student_id, subject) 分区，使用 ROW_NUMBER() 分别按 exam_date 升序与降序编号，标记首次考试 rn_first = 1 与最近一次考试 rn_latest = 1。
-- 自连接取出同一学生同一科目的首次与最近一次成绩，再筛选 latest_score > first_score（隐含至少两次不同日期考试），最后按 student_id、subject 升序输出。
-- 
-- 【图示推演】
-- 示例: 学生 101 Math 成绩 (2023-01-15: 70), (2023-02-15: 85)
--   ROW_NUMBER 升序 -> rn_first=1 对应 70
--   ROW_NUMBER 降序 -> rn_latest=1 对应 85
--   自连接合并 -> first_score=70, latest_score=85 -> 85 > 70 保留
-- 
-- 【复杂度分析】
-- 时间复杂度：O(N log N)，窗口函数分区排序耗时 O(N log N)。
-- 空间复杂度：O(N)，用于存储临时表与窗口排序状态。
-- ============================================================================

WITH
    RankedScores AS (
        SELECT
            student_id,
            subject,
            score,
            exam_date,
            -- 按学生与科目分区，分别标注首次考试和最近一次考试排名
            ROW_NUMBER() OVER (
                PARTITION BY student_id, subject
                ORDER BY exam_date ASC
            ) AS rn_first,
            ROW_NUMBER() OVER (
                PARTITION BY student_id, subject
                ORDER BY exam_date DESC
            ) AS rn_latest
        FROM Scores
    ),
    FirstAndLatestScores AS (
        SELECT
            f.student_id,
            f.subject,
            f.score AS first_score,
            l.score AS latest_score
        FROM RankedScores f
        -- 自连接将同一学生同一科目的首次成绩与最近成绩对齐
        JOIN RankedScores l ON f.student_id = l.student_id AND f.subject = l.subject
        WHERE f.rn_first = 1 AND l.rn_latest = 1
    )
SELECT *
FROM FirstAndLatestScores
-- 筛选最近成绩严格高于首次成绩的记录并按学生、科目升序输出
WHERE latest_score > first_score
ORDER BY 1, 2;
