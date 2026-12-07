-- ============================================================================
-- 2922. 市场分析 III - 方法一：多表连接 + 分组统计 + 子查询
-- 
-- 【算法思路】
-- 使用公共表表达式 T 将 Orders、Users 和 Items 三张表按 seller_id 与 item_id 等值连接，过滤掉商品品牌等于卖家最喜爱品牌的记录，按 seller_id 分组统计不同商品数 COUNT(DISTINCT item_id)。
-- 外层查询在 T 中通过子查询筛选出 num_items 等于最大值的卖家，并按 seller_id 升序排列返回。
-- 
-- 【图示推演】
-- 查询执行流程：
--   Orders ⋈ Users (seller_id) ⋈ Items (item_id)
--     -> 过滤 item_brand != favorite_brand
--     -> GROUP BY seller_id 计算 num_items = COUNT(DISTINCT item_id)
--     -> 筛选 num_items = MAX(num_items) 并按 seller_id 升序输出
-- 
-- 【复杂度分析】
-- 时间复杂度：O(N log N)，其中 N 为订单记录数，主要开销在连接、分组去重及排序。
-- 空间复杂度：O(N)，用于存储临时 CTE 结果集 T。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        -- 统计每位卖家卖出非最爱品牌的不同商品数量
        SELECT seller_id, COUNT(DISTINCT item_id) AS num_items
        FROM Orders
        JOIN Users USING (seller_id)
        JOIN Items USING (item_id)
        -- 过滤出商品品牌与卖家最喜爱品牌不同的订单
        WHERE item_brand != favorite_brand
        GROUP BY 1
    )
SELECT seller_id, num_items
FROM T
-- 通过标量子查询筛选出不同商品数最多的卖家
WHERE num_items = (SELECT MAX(num_items) FROM T)
ORDER BY 1;
