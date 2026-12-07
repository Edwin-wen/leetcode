-- ============================================================================
-- 3252. 英超积分榜排名 II - 方法一：窗口函数 + CASE WHEN
-- 【算法思路】
-- 先根据 wins * 3 + draws 计算每支球队积分 points，并用窗口函数 RANK() 按积分降序计算最小并列排名 position，同时用 COUNT(1) OVER () 获取总球队数 total_teams。
-- 再按题目三档划分规则（position <= CEIL(total_teams / 3.0) 为 Tier 1，<= CEIL(2 * total_teams / 3.0) 为 Tier 2，其余为 Tier 3）分配等级，最后按 points 降序、team_name 升序排列。
-- 【图示推演】
-- 假设 total_teams = 10：CEIL(10/3.0) = 4，CEIL(20/3.0) = 7：
-- position in [1..4]  -> Tier 1
-- position in [5..7]  -> Tier 2
-- position in [8..10] -> Tier 3（并列排名共享同一最小 position，自动归入更高档）。
-- 【复杂度分析】
-- 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为球队数量。
-- ============================================================================

WITH
    T AS (
        SELECT
            team_name,
            wins * 3 + draws AS points,
            -- 窗口函数 RANK() 按积分降序计算并列排名
            RANK() OVER (ORDER BY wins * 3 + draws DESC) AS position,
            COUNT(1) OVER () AS total_teams
        FROM TeamStats
    )
SELECT
    team_name,
    points,
    position,
    CASE
        -- 按前 1/3、中间 1/3 与后 1/3 向上取整阈值划分等级
        WHEN position <= CEIL(total_teams / 3.0) THEN 'Tier 1'
        WHEN position <= CEIL(2 * total_teams / 3.0) THEN 'Tier 2'
        ELSE 'Tier 3'
    END tier
FROM T
-- 按积分降序、队名升序输出最终榜单
ORDER BY 2 DESC, 1;
