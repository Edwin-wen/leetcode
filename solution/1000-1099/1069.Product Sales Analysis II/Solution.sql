-- ============================================================================
-- 1069. 产品销售分析 II - 方法一：分组聚合求和
-- 
-- 【算法思路】
-- 题目要求统计每种产品的总销售数量，Sales 表中每行对应一次销售记录，字段 quantity 记录了该次售出的数量。
-- 由于结果仅需 product_id 与总销量，无需连接 Product 表，直接按 product_id 分组并对 quantity 求和即可。
-- 
-- 【图示推演】
-- Sales 表记录:
--   (sale_id=1, product_id=100, quantity=10)
--   (sale_id=2, product_id=100, quantity=12)
--   (sale_id=7, product_id=200, quantity=15)
-- 按 product_id 分组求和 -> (100, 22), (200, 15)
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n)，全表扫描并按 product_id 哈希聚合；空间复杂度：O(k)，k 为不同产品数量。
-- ============================================================================

# Write your MySQL query statement below
-- 统计每个产品的所有销售数量之和并命名为 total_quantity
SELECT product_id, SUM(quantity) AS total_quantity
FROM Sales
-- 按 SELECT 中第 1 列即 product_id 进行分组聚合
GROUP BY 1;
