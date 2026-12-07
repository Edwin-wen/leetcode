-- ============================================================================
-- 3384. 球队传球成功的优势得分 - 方法一：双表连接 + 分组求和
-- 【算法思路】
-- 将 Passes 表分别按 pass_from 和 pass_to 与 Teams 表进行两次等值连接，得到每次传球的发起方球队与接收方球队。
-- 根据 time_stamp <= '45:00' 划分上半场 (1) 与下半场 (2)，同队传球计 +1 分、跨队截获计 -1 分，最后按发起方球队名和半场编号分组求和并升序排列。
-- 【图示推演】
-- Passes: (p1 -> p2, 12:00), (p1 -> p3, 50:00); Teams: p1,p2 属 TeamA, p3 属 TeamB
-- 连接后: (TeamA, TeamA, 12:00) -> half=1, score=+1
--         (TeamA, TeamB, 50:00) -> half=2, score=-1
-- 按 (team_name, half_number) 分组求和并排序 -> (TeamA, 1, 1), (TeamA, 2, -1)
-- 【复杂度分析】
-- 时间复杂度：O(P log P + T)，其中 P 为传球记录数，T 为球员数。空间复杂度：O(P + T)。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            t1.team_name,
            -- 按时间戳划分上下半场，同队传球计 +1、异队截获计 -1
            IF(time_stamp <= '45:00', 1, 2) half_number,
            IF(t1.team_name = t2.team_name, 1, -1) dominance
        FROM Passes p
        JOIN Teams t1 ON p.pass_from = t1.player_id
        JOIN Teams t2 ON p.pass_to = t2.player_id
    )
-- 按发起方球队名和半场编号分组求和并升序输出
SELECT team_name, half_number, SUM(dominance) dominance
FROM T
GROUP BY 1, 2
ORDER BY 1, 2;
