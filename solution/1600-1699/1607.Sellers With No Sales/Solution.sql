-- ============================================================================
-- 1607. 没有卖出的卖家 - 方法一：左连接 + 分组 + 筛选
-- 
-- 【算法思路】
-- 需要找出在 2020 年没有任何销售记录的卖家（包括从未有过任何订单的卖家），因此必须以 Seller 表为主表左连接 Orders 表。
-- 按 seller_id 分组后，利用 SUM(YEAR(sale_date) = 2020) 统计每个卖家在 2020 年的订单数；若卖家完全无订单，聚合结果为 NULL，用 IFNULL(..., 0) 转为 0。
-- 在 HAVING 子句中筛选 2020 年订单数为 0 的卖家，最后按 seller_name 升序排序输出。
-- 
-- 【图示推演】
-- 假设 Seller 有 Alice(1)、Bob(2)，Orders 中仅有 Alice 在 2020 年的订单：
--   LEFT JOIN 后: Alice 有 2020 年记录 -> SUM=1；Bob 无记录 -> SUM=NULL
--   IFNULL(SUM, 0): Alice=1, Bob=0
--   HAVING = 0 且 ORDER BY seller_name -> 输出 Bob。
-- 
-- 【复杂度分析】
-- 时间复杂度：O((m + n) log(m + n))，m、n 分别为 Seller 和 Orders 表行数，主要消耗在连接、分组与排序。
-- 空间复杂度：O(m + n)，用于存储连接及分组聚合的中间结果。
-- ============================================================================

# Write your MySQL query statement below
SELECT seller_name
FROM Seller
-- 以 Seller 为主表左连接 Orders，保留全年无订单的卖家
LEFT JOIN Orders USING (seller_id)
GROUP BY seller_id
-- 统计 2020 年订单数，无订单时 NULL 转为 0 并筛选等于 0 的卖家
HAVING IFNULL(SUM(YEAR(sale_date) = 2020), 0) = 0
ORDER BY 1;
