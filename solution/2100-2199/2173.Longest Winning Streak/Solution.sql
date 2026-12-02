-- ============================================================================
-- 2173. 最多连胜的次数 - 方法一：窗口函数构造连续段分组
-- 
-- 【算法思路】
-- 按选手分组并按比赛日期排序，计算全局行号与「按 (player_id, result) 分组」行号之差 rk：在同一段连续相同结果内，两个行号同步递增，差值 rk 保持恒定；一旦结果变化，差值随之改变，从而将连续相同结果的场次划入同一组。
-- 按 (player_id, rk) 分组统计每段中 result = 'Win' 的场次数 s（非胜场段统计为 0，确保无胜场选手也能输出 0），最后按 player_id 取 MAX(s) 即为最长连胜数。
-- 
-- 【图示推演】
-- 以 player 1 为例：[Win, Win, Win, Draw, Win]：
--   全局行号：1, 2, 3, 4, 5
--   按结果行号：1, 2, 3, 1, 4
--   差值 rk ：0, 0, 0, 3, 1 -> 分出三段：rk=0(3胜), rk=3(0胜), rk=1(1胜)
--   取 MAX(3, 0, 1) = 3
-- 
-- 【复杂度分析】
--  - 时间复杂度：O(n log n)，其中 n 为比赛记录数，窗口函数排序占主导。
--  - 空间复杂度：O(n)，用于存储中间 CTE 结果集。
-- ============================================================================

# Write your MySQL query statement below
WITH
    S AS (
        SELECT
            *,
            -- 用全局日期行号减去按 (选手, 结果) 分区的行号，构造连续相同结果的分组键 rk
            ROW_NUMBER() OVER (
                PARTITION BY player_id
                ORDER BY match_day
            ) - ROW_NUMBER() OVER (
                PARTITION BY player_id, result
                ORDER BY match_day
            ) AS rk
        FROM Matches
    ),
    T AS (
        -- 统计每个连续段中的获胜场次，非胜场段自动得 0 以保留无胜场选手
        SELECT player_id, SUM(result = 'Win') AS s
        FROM S
        GROUP BY player_id, rk
    )
-- 按选手聚合取最大连续胜场数
SELECT player_id, MAX(s) AS longest_streak
FROM T
GROUP BY player_id;
