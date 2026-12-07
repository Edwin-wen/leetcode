-- ============================================================================
-- 3421. 查找进步的学生 - 方法一：窗口函数 + 自连接 + 条件过滤
-- 
-- 【题目描述】
-- 表：Scores
-- 
-- +-------------+---------+
-- | Column Name | Type |
-- +-------------+---------+
-- | student_id | int |
-- | subject | varchar |
-- | score | int |
-- | exam_date | varchar |
-- +-------------+---------+
-- (student_id, subject, exam_date) 是这张表的主键。
-- 每一行包含有关学生在特定考试日期特定科目成绩的信息。分数范围从 0 到 100（包括边界）。
-- 
-- 编写一个解决方案来查找 进步的学生。如果 同时 满足以下两个条件，则该学生被认为是进步的：
-- 
--  - 在 同一科目 至少参加过两个不同日期的考试。
-- 
--  - 他们在该学科 最近的分数 比他们 第一次该学科考试的分数更高。
-- 
-- 返回结果表以 student_id，subject 升序 排序。
-- 
-- 结果格式如下所示。
-- 
-- 示例：
-- 
-- 输入：
-- 
-- Scores 表：
-- 
-- +------------+----------+-------+------------+
-- | student_id | subject | score | exam_date |
-- +------------+----------+-------+------------+
-- | 101 | Math | 70 | 2023-01-15 |
-- | 101 | Math | 85 | 2023-02-15 |
-- | 101 | Physics | 65 | 2023-01-15 |
-- | 101 | Physics | 60 | 2023-02-15 |
-- | 102 | Math | 80 | 2023-01-15 |
-- | 102 | Math | 85 | 2023-02-15 |
-- | 103 | Math | 90 | 2023-01-15 |
-- | 104 | Physics | 75 | 2023-01-15 |
-- | 104 | Physics | 85 | 2023-02-15 |
-- +------------+----------+-------+------------+
-- 
-- 出：
-- 
-- +------------+----------+-------------+--------------+
-- | student_id | subject | first_score | latest_score |
-- +------------+----------+-------------+--------------+
-- | 101 | Math | 70 | 85 |
-- | 102 | Math | 80 | 85 |
-- | 104 | Physics | 75 | 85 |
-- +------------+----------+-------------+--------------+
-- 
-- 解释：
-- 
--  - 学生 101 的数学：从 70 分进步到 85 分。
-- 
--  - 学生 101 的物理：没有进步（从 65 分退步到 60分）
-- 
--  - 学生 102 的数学：从 80 进步到 85 分。
-- 
--  - 学生 103 的数学：只有一次考试，不符合资格。
-- 
--  - 学生 104 的物理：从 75 分进步到 85 分。
-- 
-- 结果表以 student_id，subject 升序排序。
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
