-- ============================================================================
-- 2292. 连续两年有 3 个及以上订单的产品 - 方法二：HAVING 过滤 + 自连接
-- 
-- 【算法思路】
-- 在 CTE P 中按 (product_id, YEAR(purchase_date)) 分组后，直接通过 HAVING COUNT(1) >= 3 仅保留订单数达标的 (产品, 年份) 记录。
-- 随后对 P 做自连接，匹配同一产品且年份连续（p1.y = p2.y - 1）的记录并去重输出 product_id。
-- 
-- 【图示推演】
-- 以 product_id = 1 在 2020、2021 年各 3 笔订单为例：
--   CTE P (HAVING 过滤后): (1, 2020), (1, 2021)
--   自连接 p1.y = p2.y - 1: 命中 (1, 2020) <-> (1, 2021)
--   去重输出：product_id = 1。
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，分组过滤后参与自连接的行数更少，其中 n 为订单表行数。
-- 空间复杂度：O(n)，用于存储过滤后的 CTE 中间结果。
-- ============================================================================

# Write your MySQL query statement below
WITH
    P AS (
        SELECT product_id, YEAR(purchase_date) AS y
        FROM Orders
        GROUP BY 1, 2
        -- 分组后直接用 HAVING 仅保留订单数 >= 3 的年份
        HAVING COUNT(1) >= 3
    )
SELECT DISTINCT p1.product_id
FROM P AS p1
-- 自连接同一产品的相邻两年并去重返回产品 ID
JOIN P AS p2 ON p1.y = p2.y - 1 AND p1.product_id = p2.product_id;
