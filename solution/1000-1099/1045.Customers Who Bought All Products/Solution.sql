-- ============================================================================
-- 1045. 买下所有产品的客户 - 方法一：分组统计 + 子查询
-- 
-- 【算法思路】
-- 由于 Customer 表中同一客户可能重复购买同一产品，且 product_key 是 Product 表的外键，因此某客户买下所有产品等价于其购买的去重产品数等于 Product 表的总行数。
-- 按 customer_id 分组后，在 HAVING 子句中用 COUNT(DISTINCT product_key) 与子查询 (SELECT COUNT(1) FROM Product) 进行比较筛选。
-- 
-- 【图示推演】
-- Product 表：{5, 6} -> 总产品数 = 2
-- Customer 按 customer_id 分组去重计数：
--   customer 1: {5, 6} -> 2 == 2 (保留)
--   customer 2: {6}    -> 1 != 2 (过滤)
--   customer 3: {5, 6} -> 2 == 2 (保留)
-- 
-- 【复杂度分析】
--  - 时间复杂度：O(n + m)，其中 n、m 分别为 Customer 表和 Product 表的行数。
--  - 空间复杂度：O(n)，分组去重聚合所需的临时存储空间。
-- ============================================================================

# Write your MySQL query statement below
SELECT customer_id
FROM Customer
GROUP BY 1
-- 筛选购买去重产品数等于 Product 表总产品数的客户
HAVING COUNT(DISTINCT product_key) = (SELECT COUNT(1) FROM Product);
