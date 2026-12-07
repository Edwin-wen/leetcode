-- ============================================================================
-- 1112. 每位学生的最高成绩 - 方法一：RANK() OVER() 窗口函数
-- 【题目描述】
-- 表：Enrollments
-- 
-- +---------------+---------+
-- | Column Name | Type |
-- +---------------+---------+
-- | student_id | int |
-- | course_id | int |
-- | grade | int |
-- +---------------+---------+
-- (student_id, course_id) 是该表的主键（具有唯一值的列的组合）。
-- grade 不会为 NULL。
-- 
-- 编写解决方案，找出每位学生获得的最高成绩和它所对应的科目，若科目成绩并列，取 course_id 最小的一门。查询结果需按 student_id 增序进行排序。
-- 
-- 查询结果格式如下所示。
-- 
-- 示例 1：
-- 
-- 输入：
-- Enrollments 表：
-- +------------+-------------------+
-- | student_id | course_id | grade |
-- +------------+-----------+-------+
-- | 2 | 2 | 95 |
-- | 2 | 3 | 95 |
-- | 1 | 1 | 90 |
-- | 1 | 2 | 99 |
-- | 3 | 1 | 80 |
-- | 3 | 2 | 75 |
-- | 3 | 3 | 82 |
-- +------------+-----------+-------+
-- 输出：
-- +------------+-------------------+
-- | student_id | course_id | grade |
-- +------------+-----------+-------+
-- | 1 | 2 | 99 |
-- | 2 | 2 | 95 |
-- | 3 | 3 | 82 |
-- +------------+-----------+-------+
-- 
-- 【算法思路】
-- 使用窗口函数 RANK() OVER(PARTITION BY student_id ORDER BY grade DESC, course_id) 对每位学生的成绩按分数降序、同分按课程号升序排名。
-- 在公共表表达式 T 中筛选出排名 rk = 1 的记录，即每位学生的最高成绩及对应最小课程号，最后按 student_id 升序输出。
-- 【图示推演】
-- Enrollments 按 student_id 分区排序：
-- student_id=1: (course=2, grade=99, rk=1), (course=1, grade=90, rk=2)
-- student_id=2: (course=2, grade=95, rk=1), (course=3, grade=95, rk=2)
-- student_id=3: (course=3, grade=82, rk=1), (course=1, grade=80, rk=2)
-- 过滤 rk = 1 并按 student_id 升序 -> (1,2,99), (2,2,95), (3,3,82)
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，窗口函数排序开销，n 为表行数。
-- 空间复杂度：O(n)，存储排序窗口中间结果。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            *,
            -- 按学生分区，成绩降序、课程号升序计算排名
            RANK() OVER (
                PARTITION BY student_id
                ORDER BY grade DESC, course_id
            ) AS rk
        FROM Enrollments
    )
SELECT student_id, course_id, grade
FROM T
-- 仅保留每位学生排名第一的记录
WHERE rk = 1
ORDER BY student_id;
