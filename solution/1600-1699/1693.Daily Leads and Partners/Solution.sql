-- ============================================================================
-- 1693. 每天的领导和合伙人 - 方法一：分组统计
-- 【算法思路】
-- 按日期 date_id 与产品名称 make_name 进行分组，统计每组内去重后的领导数量与合伙人数量。
-- 在 SELECT 中分别使用 COUNT(DISTINCT lead_id) 和 COUNT(DISTINCT partner_id) 即可得到结果。
-- 【图示推演】
-- DailySales 按 (date_id, make_name) 分组示例：
--   (2020-12-8, toyota) -> lead_id: {0, 1, 1} -> 去重计数 2
--                       -> partner_id: {1, 0, 2} -> 去重计数 3
--   输出行：(2020-12-8, toyota, 2, 3)
-- 【复杂度分析】
-- 时间复杂度：O(n log n) 或 O(n)（取决于数据库分组实现，n 为表行数）；空间复杂度：O(n)。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    date_id,
    make_name,
    -- 统计每组中不同 lead_id 的数量
    COUNT(DISTINCT lead_id) AS unique_leads,
    COUNT(DISTINCT partner_id) AS unique_partners
FROM DailySales
-- 按第 1 列 date_id 和第 2 列 make_name 分组
GROUP BY 1, 2;
