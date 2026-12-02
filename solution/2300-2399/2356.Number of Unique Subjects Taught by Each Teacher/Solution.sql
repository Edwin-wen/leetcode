-- ============================================================================
-- 2356. 每位教师所教授的科目种类的数量 - 方法一：分组去重统计
-- 
-- 【算法思路】
-- 同一位教师可能在多个不同院系教授同一门科目，因此需要按 teacher_id 分组。
-- 在每个分组内对 subject_id 使用 COUNT(DISTINCT subject_id) 统计不重复的科目种类数。
-- 
-- 【图示推演】
-- Teacher 表：教师 1 教 (2, dept3), (2, dept4), (3, dept3)
-- 1. GROUP BY teacher_id 将教师 1 的记录归为一组
-- 2. COUNT(DISTINCT subject_id) 对 {2, 2, 3} 去重计数 -> 得 cnt = 2
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n log n) 或 O(n)，取决于数据库分组采用排序还是哈希聚合。
-- 空间复杂度：O(n)，用于分组与去重集合。
-- ============================================================================

# Write your MySQL query statement below
-- 按教师分组并对 subject_id 去重计数，得到各自教授的不同科目数
SELECT teacher_id, COUNT(DISTINCT subject_id) AS cnt
FROM Teacher
GROUP BY 1;
