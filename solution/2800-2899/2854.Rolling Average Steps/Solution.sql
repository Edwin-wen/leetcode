-- ============================================================================
-- 2854. 滚动平均步数 - 方法一：窗口函数
-- 
-- 【算法思路】
-- 按 user_id 分区、steps_date 升序排列后，使用窗口函数 AVG(...) OVER (... ROWS 2 PRECEDING) 计算当前行及前两行共 3 天的平均步数并保留 2 位小数。
-- 同时使用 LAG(steps_date, 2) 取出往前第 2 行的日期，用 DATEDIFF(steps_date, prev2_date) = 2 判断这 3 行是否恰好为连续 3 天。
-- 外层过滤出满足连续 3 天的记录，按 user_id、steps_date 升序输出。
-- 
-- 【图示推演】
-- 以 user_id = 1 的记录 (09-02:687, 09-04:395, 09-05:499, 09-06:712) 为例：
--   09-05: LAG2 = 09-02, DATEDIFF = 3 != 2 -> 跳过
--   09-06: LAG2 = 09-04, DATEDIFF = 2 == 2 -> 保留，均值 = ROUND((395+499+712)/3, 2) = 535.33
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，窗口函数需按 (user_id, steps_date) 排序。
-- 空间复杂度：O(n)，用于存储 CTE 中间结果。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            user_id,
            steps_date,
            ROUND(
                AVG(steps_count) OVER (
                    PARTITION BY user_id
                    ORDER BY steps_date
                    -- 取当前行及前 2 行共 3 行计算滚动平均步数
                    ROWS 2 PRECEDING
                ),
                2
            ) AS rolling_average,
            DATEDIFF(
                steps_date,
                LAG(steps_date, 2) OVER (
                    -- 获取同一用户往前第 2 条记录的日期，判断日期差是否为 2
                    PARTITION BY user_id
                    ORDER BY steps_date
                )
            ) = 2 AS st
        FROM Steps
    )
SELECT
    user_id,
    steps_date,
    rolling_average
FROM T
-- 仅保留确实连续 3 天都有记录的日期
WHERE st = 1
ORDER BY 1, 2;
