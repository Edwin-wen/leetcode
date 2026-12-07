-- ============================================================================
-- 3390. 最长团队传球连击 - 方法一：窗口前缀和分组 + 聚合
-- 【算法思路】
-- 先将 Passes 表两次连接 Teams 表，标记每次传球是否同队（same_team_flag = 1 表示成功，0 表示被截获）。
-- 按发起方球队分区、按时间戳排序，对被截获次数（same_team_flag = 0）做窗口累加和生成 group_id：每次被截获都会使 group_id 加 1，从而把连续的同队传球划入同一分组；过滤出成功传球后按 (team_name, group_id) 计数，再取每队最大值并按队名升序输出。
-- 【图示推演】
-- 某队传球序列 (flag): [1, 1, 0, 1, 1, 1, 0, 1]
-- 累计截获数 group_id: [0, 0, 1, 1, 1, 1, 2, 2]
-- 过滤 flag=1 分组计数: group 0 -> 2次, group 1 -> 3次, group 2 -> 1次
-- 取 MAX(streak_length) -> 该队最长连击为 3
-- 【复杂度分析】
-- 时间复杂度：O(P log P)，主要开销为窗口函数按时间戳排序。空间复杂度：O(P)。
-- ============================================================================

WITH
    PassesWithTeams AS (
        SELECT
            p.pass_from,
            p.pass_to,
            t1.team_name AS team_from,
            t2.team_name AS team_to,
            -- 两次连接 Teams 表，标记本次传球是否为同队成功传球
            IF(t1.team_name = t2.team_name, 1, 0) same_team_flag,
            p.time_stamp
        FROM Passes p
        JOIN Teams t1 ON p.pass_from = t1.player_id
        JOIN Teams t2 ON p.pass_to = t2.player_id
    ),
    StreakGroups AS (
        SELECT
            team_from AS team_name,
            time_stamp,
            same_team_flag,
            -- 按队内时间顺序对截获事件做前缀和，以此划分连续成功传球段
            SUM(
                CASE
                    WHEN same_team_flag = 0 THEN 1
                    ELSE 0
                END
            ) OVER (
                PARTITION BY team_from
                ORDER BY time_stamp
            ) AS group_id
        FROM PassesWithTeams
    ),
    StreakLengths AS (
        SELECT
            team_name,
            group_id,
            -- 仅保留成功传球并按分组统计每段连击长度，外层再取每队最大值
            COUNT(*) AS streak_length
        FROM StreakGroups
        WHERE same_team_flag = 1
        GROUP BY 1, 2
    ),
    LongestStreaks AS (
        SELECT
            team_name,
            MAX(streak_length) AS longest_streak
        FROM StreakLengths
        GROUP BY 1
    )
SELECT
    team_name,
    longest_streak
FROM LongestStreaks
ORDER BY 1;
