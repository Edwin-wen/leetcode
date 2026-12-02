-- ============================================================================
-- 1777. 每家商店的产品价格 - 方法一：分组条件聚合（行转列）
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
