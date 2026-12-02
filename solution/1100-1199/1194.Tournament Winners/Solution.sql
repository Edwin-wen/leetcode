-- ============================================================================
-- 1194. 锦标赛优胜者 - 方法一：UNION ALL 拆表 + 窗口函数排名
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
