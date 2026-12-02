-- ============================================================================
-- 1479. 周内每天的销售情况 - 方法一：右连接 + 条件聚合
-- 
-- 【算法思路】
-- 1. 题目要求输出所有商品类别在周一至周日的销量，即使某类别没有任何订单也必须保留并显示为 0，因此将 Orders 右连接（RIGHT JOIN）Items 表。
-- 2. 在 MySQL 中，DAYOFWEEK(date) 返回 1 表示周日、2 表示周一、...、7 表示周六。使用 SUM(IF(DAYOFWEEK(order_date) = k, quantity, 0)) 实现行转列条件聚合。
-- 3. 按 item_category 分组并按类别名升序排列输出。
-- 
-- 【图示推演】
-- Items(Book, Phone) RIGHT JOIN Orders：
--   Book  + 2020-06-01(周一, DAYOFWEEK=2, qty=10) -> Monday += 10
--   Phone + NULL(无订单)                          -> 每天均为 0
--   按 category 分组排序输出 7 列汇总结果。
-- 
-- 【复杂度分析】
--  - 时间复杂度：O((N + M) + C log C)，N、M 分别为两表行数，C 为商品类别数。
--  - 空间复杂度：O(C)，用于分组聚合与排序。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    item_category AS category,
    -- DAYOFWEEK 返回 2~7 对应周一至周六，1 对应周日，条件求和行转列
    SUM(IF(DAYOFWEEK(order_date) = '2', quantity, 0)) AS Monday,
    SUM(IF(DAYOFWEEK(order_date) = '3', quantity, 0)) AS Tuesday,
    SUM(IF(DAYOFWEEK(order_date) = '4', quantity, 0)) AS Wednesday,
    SUM(IF(DAYOFWEEK(order_date) = '5', quantity, 0)) AS Thursday,
    SUM(IF(DAYOFWEEK(order_date) = '6', quantity, 0)) AS Friday,
    SUM(IF(DAYOFWEEK(order_date) = '7', quantity, 0)) AS Saturday,
    SUM(IF(DAYOFWEEK(order_date) = '1', quantity, 0)) AS Sunday
FROM Orders AS o
-- 以 Items 为主表右连接，保证无订单的类别也出现在结果中
RIGHT JOIN Items AS i ON o.item_id = i.item_id
-- 按商品类别分组并升序输出
GROUP BY category
ORDER BY category;
