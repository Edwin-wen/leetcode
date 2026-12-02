-- ============================================================================
-- 534. 游戏玩法分析 III - 方法一：窗口函数累加求和
-- 
-- 【算法思路】
-- 需要按玩家分别统计截止到每个登录日期（含当日）的累计游戏次数，本质上是按 player_id 分组、按 event_date 升序的前缀和问题。
-- 使用 SQL 窗口函数 SUM(games_played) OVER (PARTITION BY player_id ORDER BY event_date)，可在一次扫描排序内为每一行直接计算其所属分区的累加和，无需再做自连接或子查询。
-- 
-- 【图示推演】
-- 示例 Activity 玩家 1 的记录：
-- 2016-03-01 (5) -> 窗口累加 = 5
-- 2016-05-02 (6) -> 窗口累加 = 5 + 6 = 11
-- 2017-06-25 (1) -> 窗口累加 = 11 + 1 = 12
-- 
-- 【复杂度分析】
--  - 时间复杂度：O(n log n)，主要开销为窗口函数按 (player_id, event_date) 排序，n 为表记录行数。
--  - 空间复杂度：O(n)，排序与窗口计算缓冲占用线性空间。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    player_id,
    event_date,
    -- 窗口函数按玩家分区并按日期排序，实时计算截止当日的累计游戏局数
    SUM(games_played) OVER (
        PARTITION BY player_id
        ORDER BY event_date
    ) AS games_played_so_far
-- 从 Activity 表直接查询输出，无需自连接
FROM Activity;
