-- ============================================================================
-- 2292. 连续两年有 3 个及以上订单的产品 - 方法一：分组标记 + 自连接
-- 
-- 【算法思路】
-- 先在 CTE P 中按 (product_id, YEAR(purchase_date)) 分组，用 COUNT(1) >= 3 标记该产品在该年是否至少有 3 笔订单（mark）。
-- 再将 P 与自身连接，匹配同一产品且年份相差 1（p1.y = p2.y - 1）的记录，筛选两年 mark 均为真的产品并去重返回。
-- 
-- 【图示推演】
-- 以 product_id = 1 在 2020 年有 3 笔、2021 年有 3 笔为例：
--   CTE P: (1, 2020, mark=1), (1, 2021, mark=1), (2, 2022, mark=0)
--   自连接 p1.y = p2.y - 1: 匹配 (1, 2020) 与 (1, 2021) 且两行 mark 均为 1
--   去重输出：product_id = 1。
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，主要为分组聚合与自连接排序/哈希开销，其中 n 为订单表行数。
-- 空间复杂度：O(n)，用于存储中间 CTE 结果集。
-- ============================================================================

# Write your MySQL query statement below
WITH
    P AS (
        -- 按产品与年份分组，标记该年订单数是否不少于 3
        SELECT product_id, YEAR(purchase_date) AS y, COUNT(1) >= 3 AS mark
        FROM Orders
        GROUP BY 1, 2
    )
SELECT DISTINCT p1.product_id
FROM P AS p1
-- 自连接同一产品的相邻两年，筛选两年均达标的产品并去重
JOIN P AS p2 ON p1.y = p2.y - 1 AND p1.product_id = p2.product_id
WHERE p1.mark AND p2.mark;
