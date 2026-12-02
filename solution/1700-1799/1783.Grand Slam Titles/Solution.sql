-- ============================================================================
-- 1783. 大满贯数量 - 方法一：合并 + 等值连接 + 分组
-- 
-- 【算法思路】
-- Championships 表将四项大满贯冠军存储在四列中（宽表），需先「列转行」以便统一计数。
-- 使用 UNION ALL 将四项赛事的冠军 player_id 纵向合并为临时表 T，再与 Players 表等值连接并按 player_id 分组统计 COUNT(1)。
-- 由于仅包含 T 中出现过的球员，零冠球员自然被过滤。
-- 
-- 【图示推演】
-- 以 Championships = [(2018, 1, 1, 1, 1)] 为例：
--   UNION ALL 展开 T = [1, 1, 1, 1]
--   JOIN Players 后按 player_id 分组计数 -> (1, 'Nadal', 4)
--   未夺冠的球员不在 T 中，自动排除
-- 
-- 【复杂度分析】
-- 时间复杂度：O(Y + P)，其中 Y 为年份行数，P 为球员数。
-- 空间复杂度：O(Y)，CTE 临时表存储 4Y 条夺冠记录。
-- ============================================================================

# Write your MySQL query statement below
WITH
    -- 用 UNION ALL 将四项大满贯冠军列纵向合并为一列 player_id
    T AS (
        SELECT Wimbledon AS player_id
        FROM Championships
        UNION ALL
        SELECT Fr_open AS player_id
        FROM Championships
        UNION ALL
        SELECT US_open AS player_id
        FROM Championships
        UNION ALL
        SELECT Au_open AS player_id
        FROM Championships
    )
SELECT player_id, player_name, COUNT(1) AS grand_slams_count
FROM T
-- 与 Players 表等值连接获取球员姓名并自动过滤零冠球员
JOIN Players USING (player_id)
-- 按 player_id 分组统计每位球员的大满贯总次数
GROUP BY 1;
