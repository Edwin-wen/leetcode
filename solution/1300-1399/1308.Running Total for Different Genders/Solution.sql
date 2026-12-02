-- ============================================================================
-- 1308. 不同性别每日分数总计 - 方法一：窗口函数
-- 【算法思路】
-- 题目要求按性别分别统计截至每一天的累计总分，并按 gender、day 升序输出。
-- 使用窗口函数 SUM(score_points) OVER (PARTITION BY gender ORDER BY gender, day)，按性别分区并按日期排序，自动计算每行截至当日的滚动前缀和。
-- 【图示推演】
-- 输入 Scores (gender='F'): (2020-01-01, 17), (2020-01-07, 23)
-- 按 gender 分区、day 排序后窗口累加:
-- F | 2020-01-01 | 17 -> total = 17
-- F | 2020-01-07 | 23 -> total = 17 + 23 = 40
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，按分区与日期排序耗时 O(n log n)，窗口累加 O(n)。
-- 空间复杂度：O(n)，窗口排序所需临时空间。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    gender,
    day,
    -- 利用窗口函数按性别分区、按日期排序计算滚动累计得分
    SUM(score_points) OVER (
        -- 按 gender 分区使男女各自独立累加
        PARTITION BY gender
        ORDER BY gender, day
    ) AS total
FROM Scores;
