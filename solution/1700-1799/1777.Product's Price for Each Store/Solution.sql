-- ============================================================================
-- 1777. 每家商店的产品价格 - 方法一：分组条件聚合（行转列）
-- 
-- 【题目描述】
-- 表：Products
-- 
-- +-------------+---------+
-- | Column Name | Type |
-- +-------------+---------+
-- | product_id | int |
-- | store | enum |
-- | price | int |
-- +-------------+---------+
-- 在 SQL 中，(product_id,store) 是这个表的主键。
-- store 字段是枚举类型，它的取值为以下三种 ('store1', 'store2', 'store3') 。
-- price 是该商品在这家商店中的价格。
-- 
-- 找出每种产品在各个商店中的价格。
-- 
-- 可以以 任何顺序 输出结果。
-- 
-- 返回结果格式如下例所示。
-- 
-- 示例 1：
-- 
-- 输入：
-- Products 表：
-- +-------------+--------+-------+
-- | product_id | store | price |
-- +-------------+--------+-------+
-- | 0 | store1 | 95 |
-- | 0 | store3 | 105 |
-- | 0 | store2 | 100 |
-- | 1 | store1 | 70 |
-- | 1 | store3 | 80 |
-- +-------------+--------+-------+
-- 输出：
-- +-------------+--------+--------+--------+
-- | product_id | store1 | store2 | store3 |
-- +-------------+--------+--------+--------+
-- | 0 | 95 | 100 | 105 |
-- | 1 | 70 | null | 80 |
-- +-------------+--------+--------+--------+
-- 解释：
-- 产品 0 的价格在商店 1 为 95 ，商店 2 为 100 ，商店 3 为 105 。
-- 产品 1 的价格在商店 1 为 70 ，商店 3 的产品 1 价格为 80 ，但在商店 2 中没有销售。
-- 
-- 【算法思路】
-- 题目需要将纵表 (product_id, store, price) 转换为横表 (product_id, store1, store2, store3)。
-- 按 product_id 分组后，对三家商店分别使用 SUM(IF(store = 'storeX', price, NULL)) 进行条件聚合；若某商品在某商店无记录，聚合结果为 NULL。
-- 
-- 【图示推演】
-- 以 product_id = 1 的记录 [(1, store1, 70), (1, store3, 80)] 为例：
--   store1 列：SUM(70, NULL)   = 70
--   store2 列：SUM(NULL, NULL) = NULL
--   store3 列：SUM(NULL, 80)   = 80
--   输出行：(1, 70, NULL, 80)
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n)，全表扫描并按 product_id 分组聚合。
-- 空间复杂度：O(k)，其中 k 为不同 product_id 的数量。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    product_id,
    -- 条件聚合行转列：分别提取三家商店对应的价格，无记录时返回 NULL
    SUM(IF(store = 'store1', price, NULL)) AS store1,
    SUM(IF(store = 'store2', price, NULL)) AS store2,
    SUM(IF(store = 'store3', price, NULL)) AS store3
FROM Products
-- 按 product_id 分组汇总每个商品在各商店的价格
GROUP BY 1;
