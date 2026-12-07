-- ============================================================================
-- 3390. 最长团队传球连击 - 方法一：窗口前缀和分组 + 聚合
-- 【题目描述】
-- 表：Teams
-- 
-- +-------------+---------+
-- | Column Name | Type |
-- +-------------+---------+
-- | player_id | int |
-- | team_name | varchar |
-- +-------------+---------+
-- player_id 是这张表的唯一主键。
-- 每行包含队员的唯一标识符以及在该场比赛中参赛的某支队伍的名称。
-- 
-- 表：Passes
-- 
-- +-------------+---------+
-- | Column Name | Type |
-- +-------------+---------+
-- | pass_from | int |
-- | time_stamp | varchar |
-- | pass_to | int |
-- +-------------+---------+
-- (pass_from, time_stamp) 是这张表的唯一主键。
-- pass_from 是 Teams 表中 player_id 的外键。
-- 每一行代表比赛中的一次传球，time_stamp 表示传球发生的分钟时间（00:00-90:00）。
-- pass_to 是接收传球队员的 player_id。
-- 
-- 编写一个解决方案以找到比赛中 每个队伍 的 最长连续成功传球。规则如下：
-- 
--  - 成功连击的定义为同一支球队的连续传球，即：
-- 
--  - pass_from 和 pass_to 表示的队员来自同一队伍
-- 
--  - 当出现以下情况时，连击就会中断：
-- 
--  - 传球被截获（由对方球队的一名球员接住）
-- 
-- 返回结果表以 team_name 升序 排序。
-- 
-- 结果格式如下所示。
-- 
-- 示例：
-- 
-- 输入：
-- 
-- Teams 表：
-- 
-- +-----------+-----------+
-- | player_id | team_name |
-- +-----------+-----------+
-- | 1 | Arsenal |
-- | 2 | Arsenal |
-- | 3 | Arsenal |
-- | 4 | Arsenal |
-- | 5 | Chelsea |
-- | 6 | Chelsea |
-- | 7 | Chelsea |
-- | 8 | Chelsea |
-- +-----------+-----------+
-- 
-- Passes 表：
-- 
-- +-----------+------------+---------+
-- | pass_from | time_stamp | pass_to |
-- +-----------+------------+---------+
-- | 1 | 00:05 | 2 |
-- | 2 | 00:07 | 3 |
-- | 3 | 00:08 | 4 |
-- | 4 | 00:10 | 5 |
-- | 6 | 00:15 | 7 |
-- | 7 | 00:17 | 8 |
-- | 8 | 00:20 | 6 |
-- | 6 | 00:22 | 5 |
-- | 1 | 00:25 | 2 |
-- | 2 | 00:27 | 3 |
-- +-----------+------------+---------+
-- 
-- 输出：
-- 
-- +-----------+----------------+
-- | team_name | longest_streak |
-- +-----------+----------------+
-- | Arsenal | 3 |
-- | Chelsea | 4 |
-- +-----------+----------------+
-- 
-- 解释：
-- 
--  - 阿森纳的 连击：
-- 
--  - 第一次连击：3 次传球（1→2→3→4）当队员 4 传球给切尔西的队员 5 时结束
-- 
--  - 第二次连击：2 次传球（1→2→3）
-- 
--  - 最长连击 = 3
-- 
--  - 切尔西的 连击：
-- 
--  - 第一次连击：3 次传球（6→7→8→6→5）
-- 
--  - 最长连击 = 4
-- 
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
