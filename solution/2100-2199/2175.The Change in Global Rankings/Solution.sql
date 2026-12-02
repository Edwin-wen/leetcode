-- ============================================================================
-- 2175. 世界排名的变化 - 方法一：窗口函数
-- 
-- 【算法思路】
-- 先在 CTE 中按 team_id 汇总积分变动 delta，再与 TeamPoints 表按 team_id 连接。
-- 使用窗口函数 RANK() 分别按 (points DESC, name ASC) 计算旧排名、按 (points + delta DESC, name ASC) 计算新排名；由于 MySQL 中 RANK() 返回无符号整数，相减前需 CAST 为 SIGNED 防止下溢，用旧排名减去新排名即得排名变化 rank_diff。
-- 
-- 【图示推演】
-- 假设 A(100分, +20), B(110分, 0)：
--   旧排名：B=1, A=2
--   新积分：A=120, B=110 -> 新排名：A=1, B=2
--   rank_diff = 旧排名 - 新排名：A = 2 - 1 = +1 (上升1位), B = 1 - 2 = -1 (下降1位)
-- 
-- 【复杂度分析】
--  - 时间复杂度：O(n log n)，其中 n 为队伍数量，两次窗口函数排序各需 O(n log n)。
--  - 空间复杂度：O(n)，用于存储 CTE 与排序临时表。
-- ============================================================================

# Write your MySQL query statement below
WITH
    P AS (
        -- 汇总每支队伍的积分变化量 delta
        SELECT team_id, SUM(points_change) AS delta
        FROM PointsChange
        GROUP BY team_id
    )
SELECT
    team_id,
    name,
    -- 将旧排名与新排名转为有符号整数后相减，避免无符号减法下溢
    CAST(RANK() OVER (ORDER BY points DESC, name) AS SIGNED) - CAST(
        RANK() OVER (ORDER BY (points + delta) DESC, name) AS SIGNED
    ) AS 'rank_diff'
FROM
    TeamPoints
    -- 按 team_id 连接原积分表与积分变化表
    JOIN P USING (team_id);
