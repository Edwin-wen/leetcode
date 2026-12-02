-- ============================================================================
-- 1783. 大满贯数量 - 方法二：交叉连接 + 条件求和
-- 
-- 【算法思路】
-- 不拆分宽表，直接将 Championships 与 Players 做 CROSS JOIN，对每位球员在每一年份中检查四项赛事冠军是否等于该球员 ID。
-- 用四个 CASE WHEN 分别计 1 或 0 并求和得到总大满贯数，最后用 HAVING grand_slams_count > 0 过滤零冠球员。
-- 
-- 【图示推演】
-- 对球员 1 ('Nadal') 扫描 2018 年记录 (1, 1, 1, 1)：
--   4 个 CASE 分别匹配 -> 1 + 1 + 1 + 1 = 4
--   对未夺冠球员 3 ('Novak') 汇总为 0 -> HAVING > 0 滤除
-- 
-- 【复杂度分析】
-- 时间复杂度：O(Y * P)，交叉连接产生 Y * P 行再分组聚合。
-- 空间复杂度：O(P)，分组聚合按球员数维护累加器。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    player_id,
    player_name,
    -- 使用四个 CASE WHEN 分别判断该球员是否赢得对应大满贯并累加
    SUM(
        (
            CASE
                WHEN Wimbledon = player_id THEN 1
                ELSE 0
            END
        ) + (
            CASE
                WHEN Fr_open = player_id THEN 1
                ELSE 0
            END
        ) + (
            CASE
                WHEN US_open = player_id THEN 1
                ELSE 0
            END
        ) + (
            CASE
                WHEN Au_open = player_id THEN 1
                ELSE 0
            END
        )
    ) AS grand_slams_count
FROM Championships
-- 将赛事表与球员表交叉连接以逐一核对每位球员
CROSS JOIN Players
GROUP BY player_id
-- 使用 HAVING 过滤掉大满贯次数为 0 的球员
HAVING grand_slams_count > 0;
