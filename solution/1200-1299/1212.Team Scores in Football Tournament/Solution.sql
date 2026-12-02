-- ============================================================================
-- 1212. 查询球队积分 - 方法一：左连接 + 分组 + CASE 表达式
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
