-- ============================================================================
-- 2991. 最好的三家酒庄 - 方法一：分组聚合 + 窗口函数 + 自左连接
-- 【题目描述】
-- 表： Wineries
-- 
-- +-------------+----------+
-- | Column Name | Type |
-- +-------------+----------+
-- | id | int |
-- | country | varchar |
-- | points | int |
-- | winery | varchar |
-- +-------------+----------+
-- id 是这张表具有唯一值的列。
-- 这张表包含 id, country, points,和 winery。
-- 
-- 编写一个解决方案，根据每家酒庄的 总分 找出 每个国家 的 前三名酒庄。如果有 多个酒庄 的总分 相同，则按 winery 名称升序排列。如果没有 分数排在第二的酒庄，则输出 'No Second Winery'，如果没有 分数排在第三的酒庄，则输出 'No Third Winery'。
-- 
-- 返回结果表按 country 升序 排列。
-- 
-- 结果表格格式如下例所示。
-- 
-- 示例 1:
-- 
-- 输入：
-- Wineries table:
-- +-----+-----------+--------+-----------------+
-- | id | country | points | winery |
-- +-----+-----------+--------+-----------------+
-- | 103 | Australia | 84 | WhisperingPines |
-- | 737 | Australia | 85 | GrapesGalore |
-- | 848 | Australia | 100 | HarmonyHill |
-- | 222 | Hungary | 60 | MoonlitCellars |
-- | 116 | USA | 47 | RoyalVines |
-- | 124 | USA | 45 | Eagle'sNest |
-- | 648 | India | 69 | SunsetVines |
-- | 894 | USA | 39 | RoyalVines |
-- | 677 | USA | 9 | PacificCrest |
-- +-----+-----------+--------+-----------------+
-- 输出：
-- +-----------+---------------------+-------------------+----------------------+
-- | country | top_winery | second_winery | third_winery |
-- +-----------+---------------------+-------------------+----------------------+
-- | Australia | HarmonyHill (100) | GrapesGalore (85) | WhisperingPines (84) |
-- | Hungary | MoonlitCellars (60) | No second winery | No third winery |
-- | India | SunsetVines (69) | No second winery | No third winery |
-- | USA | RoyalVines (86) | Eagle'sNest (45) | PacificCrest (9) |
-- +-----------+---------------------+-------------------+----------------------+
-- 解释：
-- 对于 Australia
--  - HarmonyHill 酒庄获得了 Australia 的最高分数，为 100 分。
--  - GrapesGalore 酒庄总共获得 85 分，位列 Australia 的第二位。
--  - WhisperingPines 酒庄总共获得 80 分，位列 Australia 的第三位。
-- 对于 Hungary
--  - MoonlitCellars 是唯一的酒庄，获得 60 分，自动成为最高分数的酒庄。没有第二或第三家酒庄。
-- 对于 India
--  - SunsetVines 是唯一的酒庄，获得 69 分，成为最高的酒庄。没有第二或第三家酒庄。
-- 对于 USA
--  - RoyalVines Wines 累计了总分 47 + 39 = 86 分，占据了 USA 的最高位置。
--  - Eagle'sNest 总共获得 45 分，位列 USA 的第二高位置。
--  - PacificCrest 累计了 9 分，位列 USA 的第三高酒庄。
-- 输出表按国家首字母升序排列。
-- 
-- 【算法思路】
-- 先按 country 和 winery 分组汇总每家酒庄的总分，再按 country 分区、points 降序和 winery 升序用 RANK() 赋予排名 rk，并格式化拼接「酒庄名 (总分)」。
-- 以 rk = 1 的记录为主表，连续两次左连接自身分别匹配 rk = 2 和 rk = 3 的酒庄，缺失时用 IFNULL 填充默认占位文本。
-- 【图示推演】
-- 1. 分组汇总并排名（表 T）：
--    Australia: rk=1 HarmonyHill (100), rk=2 GrapesGalore (85), rk=3 WhisperingPines (84)
--    Hungary:   rk=1 MoonlitCellars (60)（无 rk=2, 3）
-- 2. 自左连接展开为列：
--    Australia | HarmonyHill (100)  | GrapesGalore (85) | WhisperingPines (84)
--    Hungary   | MoonlitCellars (60)| No second winery  | No third winery
-- 【复杂度分析】
-- 时间复杂度 O(n log n)，排序与窗口排名主导；空间复杂度 O(n)。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            country,
            -- 将酒庄名与总分拼接为目标输出格式
            CONCAT(winery, ' (', points, ')') AS winery,
            -- 按国家分区，按总分降序、酒庄名升序计算排名
            RANK() OVER (
                PARTITION BY country
                ORDER BY points DESC, winery
            ) AS rk
        FROM (SELECT country, SUM(points) AS points, winery FROM Wineries GROUP BY 1, 3) AS t
    )
SELECT
    t1.country,
    t1.winery AS top_winery,
    IFNULL(t2.winery, 'No second winery') AS second_winery,
    IFNULL(t3.winery, 'No third winery') AS third_winery
FROM T AS t1
-- 自左连接依次匹配每个国家的第 2 名和第 3 名酒庄
LEFT JOIN T AS t2 ON t1.country = t2.country AND t1.rk = t2.rk - 1
LEFT JOIN T AS t3 ON t2.country = t3.country AND t2.rk = t3.rk - 1
WHERE t1.rk = 1
ORDER BY 1;
