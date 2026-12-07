-- ============================================================================
-- 3322. 英超积分榜排名 III - 方法一：窗口函数
-- 
-- 【算法思路】
-- 根据题意，每支球队在每个赛季的积分 points = wins * 3 + draws，净胜球 goal_difference = goals_for - goals_against。
-- 在同一赛季内，按积分降序、净胜球降序、球队名称升序确定唯一排名（由于队名唯一，不存在最终并列）。
-- SQL 中使用窗口函数 RANK() OVER (PARTITION BY season_id ORDER BY ...) 计算排名，Pandas 中按多键排序后通过 groupby(「season_id」).cumcount() + 1 生成赛季内排名，最后按要求排序输出。
-- 
-- 【图示推演】
-- 以单赛季两支同分球队为例：
--   TeamA: wins=20, draws=5, gf=50, ga=20 -> points=65, gd=+30
--   TeamB: wins=20, draws=5, gf=48, ga=20 -> points=65, gd=+28
--   按 (points DESC, gd DESC, team_name ASC) 排序：
--   1. TeamA (points=65, gd=+30) -> position = 1
--   2. TeamB (points=65, gd=+28) -> position = 2
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，主要开销在按赛季及排名规则排序。
-- 空间复杂度：O(n)，用于存储中间计算列及排序结果。
-- ============================================================================

SELECT
    season_id,
    team_id,
    team_name,
    -- 计算积分与净胜球
    wins * 3 + draws points,
    goals_for - goals_against goal_difference,
    -- 按赛季分区，依积分降序、净胜球降序、队名升序计算排名
    RANK() OVER (
        PARTITION BY season_id
        ORDER BY wins * 3 + draws DESC, goals_for - goals_against DESC, team_name
    ) position
FROM SeasonStats
-- 按 season_id、position、team_name 升序输出结果
ORDER BY 1, 6, 3;
