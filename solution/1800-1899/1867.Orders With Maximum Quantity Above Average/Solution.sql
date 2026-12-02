-- ============================================================================
-- 1867. 最大数量高于平均水平的订单 - 方法一：CTE 分组聚合 + 子查询比较
-- 
-- 【算法思路】
-- 1. 在 CTE 表 t 中按 order_id 分组，分别计算每个订单的最大商品数量 MAX(quantity) 和平均商品数量 SUM(quantity) / COUNT(1)。
-- 2. 不平衡订单要求其最大商品数量严格大于所有订单平均商品数量的最大值。
-- 3. 外层查询筛选满足 max_quantity > (SELECT MAX(avg_quantity) FROM t) 的 order_id 即可。
-- 
-- 【图示推演】
-- 假设各订单聚合结果 t 为：
--   order 1: max=15, avg=12.33
--   order 2: max=8,  avg=6.00
--   order 3: max=20, avg=13.00 -> 所有订单的最大平均值为 13.00
--   筛选 max_quantity > 13.00 -> 返回 order 1 和 order 3
-- 
-- 【复杂度分析】
--  - 时间复杂度：O(N log N)，按 order_id 分组聚合开销。
--  - 空间复杂度：O(M)，其中 M 为不同订单的数量。
-- ============================================================================

# Write your MySQL query statement below
WITH
    t AS (
        SELECT
            order_id,
            -- 按订单分组计算最大数量与平均数量
            MAX(quantity) AS max_quantity,
            SUM(quantity) / COUNT(1) AS avg_quantity
        FROM OrdersDetails
        GROUP BY order_id
    )
SELECT order_id
FROM t
-- 筛选最大数量严格大于所有订单平均数量最大值的订单
WHERE max_quantity > (SELECT MAX(avg_quantity) FROM t);
