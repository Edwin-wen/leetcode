-- ============================================================================
-- 1194. 锦标赛优胜者 - 方法一：UNION ALL 拆表 + 窗口函数排名
-- 【题目描述】
-- Players 玩家表
-- 
-- +-------------+-------+
-- | Column Name | Type |
-- +-------------+-------+
-- | player_id | int |
-- | group_id | int |
-- +-------------+-------+
-- player_id 是此表的主键(具有唯一值的列)。
-- 此表的每一行表示每个玩家的组。
-- 
-- Matches 赛事表
-- 
-- +---------------+---------+
-- | Column Name | Type |
-- +---------------+---------+
-- | match_id | int |
-- | first_player | int |
-- | second_player | int |
-- | first_score | int |
-- | second_score | int |
-- +---------------+---------+
-- match_id 是此表的主键(具有唯一值的列)。
-- 每一行是一场比赛的记录，first_player 和 second_player 表示该场比赛的球员 ID。
-- first_score 和 second_score 分别表示 first_player 和 second_player 的得分。
-- 你可以假设，在每一场比赛中，球员都属于同一组。
-- 
-- 每组的获胜者是在组内累积得分最高的选手。如果平局，player_id 最小 的选手获胜。
-- 
-- 编写解决方案来查找每组中的获胜者。
-- 
-- 返回的结果表单 没有顺序要求 。
-- 
-- 返回结果格式如下所示。
-- 
-- 示例 1:
-- 
-- 输入：
-- Players 表:
-- +-----------+------------+
-- | player_id | group_id |
-- +-----------+------------+
-- | 15 | 1 |
-- | 25 | 1 |
-- | 30 | 1 |
-- | 45 | 1 |
-- | 10 | 2 |
-- | 35 | 2 |
-- | 50 | 2 |
-- | 20 | 3 |
-- | 40 | 3 |
-- +-----------+------------+
-- Matches 表:
-- +------------+--------------+---------------+-------------+--------------+
-- | match_id | first_player | second_player | first_score | second_score |
-- +------------+--------------+---------------+-------------+--------------+
-- | 1 | 15 | 45 | 3 | 0 |
-- | 2 | 30 | 25 | 1 | 2 |
-- | 3 | 30 | 15 | 2 | 0 |
-- | 4 | 40 | 20 | 5 | 2 |
-- | 5 | 35 | 50 | 1 | 1 |
-- +------------+--------------+---------------+-------------+--------------+
-- 输出：
-- +-----------+------------+
-- | group_id | player_id |
-- +-----------+------------+
-- | 1 | 15 |
-- | 2 | 35 |
-- | 3 | 40 |
-- +-----------+------------+
-- 
-- 【算法思路】
-- 1. 每场比赛包含 first_player 与 second_player 两名选手，先分别关联 Players 表并用 UNION ALL 合并为统一的「选手-得分-组别」明细表 s。
-- 2. 按 player_id 聚合求总分得到表 t，再用窗口函数 RANK() OVER (PARTITION BY group_id ORDER BY scores DESC, player_id) 按组内总分降序、编号升序排名，最后筛选 rk = 1。
-- 【图示推演】
-- Matches 拆分 UNION ALL -> (player_id, score, group_id)
-- GROUP BY player_id -> 得到每位选手的总分 scores
-- 按 group_id 分区排序 (scores DESC, player_id ASC) -> 取 rk = 1 即每组冠军
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，n 为比赛记录数；空间复杂度：O(n)。
-- ============================================================================

# Write your MySQL query statement below
WITH
    s AS (
        SELECT first_player AS player_id, first_score AS score, group_id
        FROM Matches AS m
        JOIN Players AS p ON m.first_player = p.player_id
        -- 用 UNION ALL 合并主客场双方得分记录，保留所有得分
        UNION ALL
        SELECT second_player AS player_id, second_score AS score, group_id
        FROM Matches AS m
        JOIN Players AS p ON m.second_player = p.player_id
    ),
    t AS (
        -- 按选手汇总其在所有比赛中的累计总分
        SELECT group_id, player_id, SUM(score) AS scores
        FROM s
        GROUP BY player_id
    ),
    p AS (
        SELECT
            group_id,
            player_id,
            -- 按组内总分降序、player_id 升序计算排名并取第一名
            RANK() OVER (
                PARTITION BY group_id
                ORDER BY scores DESC, player_id
            ) AS rk
        FROM t
    )
SELECT group_id, player_id
FROM p
WHERE rk = 1;
