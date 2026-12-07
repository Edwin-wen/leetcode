-- ============================================================================
-- 2991. 最好的三家酒庄 - 方法一：分组聚合 + 窗口函数 + 自左连接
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
