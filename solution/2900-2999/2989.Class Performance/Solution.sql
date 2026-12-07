-- ============================================================================
-- 2989. 班级表现 - 方法一：极值聚合函数
-- 【算法思路】
-- 每位学生的总分为 assignment1 + assignment2 + assignment3。
-- 直接对全表该表达式分别求 MAX 与 MIN 并作差，一次扫描即可得到最高总分与最低总分之差。
-- 【图示推演】
-- 学生总分计算：
--   Owen:   88 + 47 + 87 = 222
--   Claire: 98 + 95 + 37 = 230
-- 全表极差：MAX(总分) - MIN(总分) = 230 - 222 = 8。
-- 【复杂度分析】
-- 时间复杂度 O(n)，单次全表扫描；空间复杂度 O(1)。
-- ============================================================================

# Write your MySQL query statement below
-- 直接计算全表三次作业总分的最大值与最小值之差
SELECT MAX(assignment1 + assignment2 + assignment3) - MIN(
    assignment1 + assignment2 + assignment3
) AS difference_in_score
FROM Scores;
