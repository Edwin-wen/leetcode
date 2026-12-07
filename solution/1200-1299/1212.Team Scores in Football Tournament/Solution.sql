-- ============================================================================
-- 1212. 查询球队积分 - 方法一：左连接 + 分组 + CASE 表达式
-- 【题目描述】
-- 表: Teams
-- 
-- +---------------+----------+
-- | Column Name | Type |
-- +---------------+----------+
-- | team_id | int |
-- | team_name | varchar |
-- +---------------+----------+
-- team_id 是该表具有唯一值的列。
-- 表中的每一行都代表一支独立足球队。
-- 
-- 表: Matches
-- 
-- +---------------+---------+
-- | Column Name | Type |
-- +---------------+---------+
-- | match_id | int |
-- | host_team | int |
-- | guest_team | int |
-- | host_goals | int |
-- | guest_goals | int |
-- +---------------+---------+
-- match_id 是该表具有唯一值的列。
-- 表中的每一行都代表一场已结束的比赛。
-- 比赛的主客队分别由它们自己的 id 表示，他们的进球由 host_goals 和 guest_goals 分别表示。
-- 
-- 你希望在所有比赛之后计算所有球队的比分。积分奖励方式如下:
-- 
--  - 如果球队赢了比赛(即比对手进更多的球)，就得 3 分。
-- 
--  - 如果双方打成平手(即，与对方得分相同)，则得 1 分。
-- 
--  - 如果球队输掉了比赛(例如，比对手少进球)，就 不得分 。
-- 
-- 编写解决方案，以找出每个队的 team_id，team_name 和 num_points。
-- 
-- 返回的结果根据 num_points 降序排序，如果有两队积分相同，那么这两队按 team_id 升序排序。
-- 
-- 返回结果格式如下。
-- 
-- 示例 1:
-- 
-- 输入：
-- Teams table:
-- +-----------+--------------+
-- | team_id | team_name |
-- +-----------+--------------+
-- | 10 | Leetcode FC |
-- | 20 | NewYork FC |
-- | 30 | Atlanta FC |
-- | 40 | Chicago FC |
-- | 50 | Toronto FC |
-- +-----------+--------------+
-- Matches table:
-- +------------+--------------+---------------+-------------+--------------+
-- | match_id | host_team | guest_team | host_goals | guest_goals |
-- +------------+--------------+---------------+-------------+--------------+
-- | 1 | 10 | 20 | 3 | 0 |
-- | 2 | 30 | 10 | 2 | 2 |
-- | 3 | 10 | 50 | 5 | 1 |
-- | 4 | 20 | 30 | 1 | 0 |
-- | 5 | 50 | 30 | 1 | 0 |
-- +------------+--------------+---------------+-------------+--------------+
-- 输出：
-- +------------+--------------+---------------+
-- | team_id | team_name | num_points |
-- +------------+--------------+---------------+
-- | 10 | Leetcode FC | 7 |
-- | 20 | NewYork FC | 3 |
-- | 50 | Toronto FC | 3 |
-- | 30 | Atlanta FC | 1 |
-- | 40 | Chicago FC | 0 |
-- +------------+--------------+---------------+
-- 
-- 【算法思路】
-- 1. 以 Teams 为主表 LEFT JOIN Matches（条件 team_id = host_team OR team_id = guest_team），确保从未参加比赛的球队也保留在结果中且积分为 0。
-- 2. 按 team_id 分组，在 SUM(CASE ...) 中按主客队胜平负规则累计 3/1/0 分，最后按积分降序、team_id 升序排列。
-- 【图示推演】
-- Teams LEFT JOIN Matches -> 每支球队关联其所有主客场比赛（无比赛则右表为 NULL）
-- CASE 判分: 主胜=3, 客胜=3, 平局=1, 其余(含 NULL)=0
-- GROUP BY team_id 求和 -> ORDER BY num_points DESC, team_id ASC
-- 【复杂度分析】
-- 时间复杂度：O(T * M)（连接规模）+ O(T log T)；空间复杂度：O(T + M)。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    team_id,
    team_name,
    SUM(
        CASE
            -- 主客队胜场得 3 分、平局得 1 分、负场或无比赛得 0 分
            WHEN team_id = host_team AND host_goals > guest_goals THEN 3
            WHEN team_id = guest_team AND guest_goals > host_goals THEN 3
            WHEN host_goals = guest_goals THEN 1
            ELSE 0
        END
    ) AS num_points
FROM Teams
-- 左连接保证未参赛球队仍被保留并计为 0 分
LEFT JOIN Matches ON team_id = host_team OR team_id = guest_team
GROUP BY 1
-- 按总积分降序、球队编号升序输出
ORDER BY 3 DESC, 1;
