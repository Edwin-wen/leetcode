-- ============================================================================
-- 1795. 每个产品在不同商店的价格 - 方法一：UNION 行转列合并
-- 
-- 【算法思路】
-- 原表 Products 为宽表，每行包含三个商店列 store1、store2、store3。
-- 将其转为长表 (product_id, store, price) 时，分别对每个商店列筛选非空记录并赋予对应的商店名常量，
-- 最后使用 UNION 将三个子查询的结果纵向合并即可。
-- 
-- 【图示推演】
-- Products: (0, 95, 100, 105), (1, 70, NULL, 80)
-- store1 非空 -> (0, 'store1', 95), (1, 'store1', 70)
-- store2 非空 -> (0, 'store2', 100)
-- store3 非空 -> (0, 'store3', 105), (1, 'store3', 80)
-- UNION 合并得 5 行结果。
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n)，对表进行三次线性扫描与合并。
-- 空间复杂度：O(n)，存储合并后的结果集。
-- ============================================================================

# Write your MySQL query statement below
-- 筛选 store1 有售价的记录并标记商店名
SELECT product_id, 'store1' AS store, store1 AS price FROM Products WHERE store1 IS NOT NULL
UNION
-- 筛选 store2 有售价的记录并标记商店名
SELECT product_id, 'store2' AS store, store2 AS price FROM Products WHERE store2 IS NOT NULL
UNION
-- 筛选 store3 有售价的记录并与前两段合并
SELECT product_id, 'store3' AS store, store3 AS price FROM Products WHERE store3 IS NOT NULL;
