-- ============================================================================
-- 178. 分数排名 - 方法一：使用窗口函数 DENSE_RANK()
-- 
-- 【算法思路】
-- 题目要求按分数从高到低排名，相同分数获得相同名次，且相邻不同分数的名次必须连续不跳号。
-- 这正是稠密排名函数 DENSE_RANK() 的定义（区别于会跳号的 RANK() 和拆散并列的 ROW_NUMBER()）。
-- 直接使用 DENSE_RANK() OVER (ORDER BY score DESC) 即可同时完成降序排列与连续并列排名。
-- 
-- 【图示推演】
-- Scores = [4.00, 4.00, 3.85, 3.65, 3.65, 3.50]
--   score=4.00 -> rank=1 | score=4.00 -> rank=1
--   score=3.85 -> rank=2 | score=3.65 -> rank=3
--   score=3.65 -> rank=3 | score=3.50 -> rank=4
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，按 score 降序排序计算窗口排名。
-- 空间复杂度：O(n)，窗口排序所需的缓冲空间。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    score,
    -- DENSE_RANK() 按 score 降序赋予连续排名，且别名加引号避开保留字冲突
    DENSE_RANK() OVER (ORDER BY score DESC) AS 'rank'
FROM Scores;
