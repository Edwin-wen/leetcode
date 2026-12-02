-- ============================================================================
-- 1841. 联赛信息统计 - 方法一：UNION ALL 拆分主客场 + 分组聚合
-- 
-- 【算法思路】
-- 1. 每场比赛涉及主队与客队两支球队，使用 CTE 与 UNION ALL 将 Matches 表拆分为「主队视角」和「客队视角」两份战绩记录。
-- 2. 在各自视角下，用 CASE WHEN 按胜 3 分、平 1 分、负 0 分计算单场积分，同时记录本队进球数与失球数。
-- 3. 将合并后的战绩表与 Teams 表按 team_id 连接，按 team_id 分组统计场次、总积分、总进球、总失球与净胜球，最后按题目要求排序输出。
-- 
-- 【图示推演】
-- 以单场比赛 (home=1, away=4, goals=0:1) 为例：
--   主队视角 -> (team_id=1, score=0, goals=0, away_goals=1)
--   客队视角 -> (team_id=4, score=3, goals=1, away_goals=0)
--   按 team_id 聚合汇总后，JOIN Teams 取队名并按 points DESC, goal_diff DESC, team_name 排序
-- 
-- 【复杂度分析】
--  - 时间复杂度：O(M log T)，其中 M 为比赛场数，T 为球队数（分组与排序开销）。
--  - 空间复杂度：O(M)，CTE 临时结果集存储 2M 条战绩记录。
-- ============================================================================

# Write your MySQL query statement below
WITH
    Scores AS (
        -- 主队视角：胜3分、负0分、平1分，记录主队进失球
        SELECT
            home_team_id AS team_id,
            CASE
                WHEN home_team_goals > away_team_goals THEN 3
                WHEN home_team_goals < away_team_goals THEN 0
                ELSE 1
            END AS score,
            home_team_goals AS goals,
            away_team_goals AS away_goals
        FROM Matches
        -- 使用 UNION ALL 合并主客场记录，避免误去重
        UNION ALL
        -- 客队视角：计算客队积分与进失球
        SELECT
            away_team_id AS team_id,
            CASE
                WHEN home_team_goals > away_team_goals THEN 0
                WHEN home_team_goals < away_team_goals THEN 3
                ELSE 1
            END AS score,
            away_team_goals AS goals,
            home_team_goals AS away_goals
        FROM Matches
    )
SELECT
    team_name,
    COUNT(1) AS matches_played,
    SUM(score) AS points,
    SUM(goals) AS goal_for,
    SUM(away_goals) AS goal_against,
    (SUM(goals) - SUM(away_goals)) AS goal_diff
FROM Scores AS s
JOIN Teams AS t ON s.team_id = t.team_id
-- 按球队分组聚合总场次、积分与净胜球
GROUP BY s.team_id
-- 按积分降序、净胜球降序、队名升序排列
ORDER BY points DESC, goal_diff DESC, team_name;
