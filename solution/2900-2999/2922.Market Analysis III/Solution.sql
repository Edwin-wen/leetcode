-- ============================================================================
-- 2922. 市场分析 III - 方法一：多表连接 + 分组统计 + 子查询
-- 
-- 【题目描述】
-- 表： Users
-- 
-- +----------------+---------+
-- | Column Name | Type |
-- +----------------+---------+
-- | seller_id | int |
-- | join_date | date |
-- | favorite_brand | varchar |
-- +----------------+---------+
-- seller_id 是该表具有唯一值的列。
-- 该表包含卖家的 ID, 加入日期以及最喜欢的品牌。
-- 
-- 表： Items
-- 
-- +---------------+---------+
-- | Column Name | Type |
-- +---------------+---------+
-- | item_id | int |
-- | item_brand | varchar |
-- +---------------+---------+
-- item_id 是该表具有唯一值的列。
-- 该表包含商品 ID 和商品品牌。
-- 
-- 表： Orders
-- 
-- +---------------+---------+
-- | Column Name | Type |
-- +---------------+---------+
-- | order_id | int |
-- | order_date | date |
-- | item_id | int |
-- | seller_id | int |
-- +---------------+---------+
-- order_id 是该表具有唯一值的列。
-- item_id 是指向 Items 表的外键。
-- seller_id 是指向 Users 表的外键。
-- 该表包含订单 ID、下单日期、商品 ID 和卖家 ID。
-- 
-- 编写一个解决方案，找到卖出数量 最多 的 非 最喜欢的品牌的 不同 商品的顶级卖家。如果有多个卖家有相同的最高卖出数量，返回所有这些卖家。
-- 
-- 返回按 seller_id 升序排序 的结果表。
-- 
-- 结果格式如下示例所示。
-- 
-- 示例 1:
-- 
-- 输入：
-- Users table:
-- +-----------+------------+----------------+
-- | seller_id | join_date | favorite_brand |
-- +-----------+------------+----------------+
-- | 1 | 2019-01-01 | Lenovo |
-- | 2 | 2019-02-09 | Samsung |
-- | 3 | 2019-01-19 | LG |
-- +-----------+------------+----------------+
-- Orders table:
-- +----------+------------+---------+-----------+
-- | order_id | order_date | item_id | seller_id |
-- +----------+------------+---------+-----------+
-- | 1 | 2019-08-01 | 4 | 2 |
-- | 2 | 2019-08-02 | 2 | 3 |
-- | 3 | 2019-08-03 | 3 | 3 |
-- | 4 | 2019-08-04 | 1 | 2 |
-- | 5 | 2019-08-04 | 4 | 2 |
-- +----------+------------+---------+-----------+
-- Items table:
-- +---------+------------+
-- | item_id | item_brand |
-- +---------+------------+
-- | 1 | Samsung |
-- | 2 | Lenovo |
-- | 3 | LG |
-- | 4 | HP |
-- +---------+------------+
-- 输出：
-- +-----------+-----------+
-- | seller_id | num_items |
-- +-----------+-----------+
-- | 2 | 1 |
-- | 3 | 1 |
-- +-----------+-----------+
-- 解释：
--  - 卖家 ID 为 2 的用户销售了三件商品，但只有两件不是他最喜欢的商品。由于这两个商品相同，所以我们只计数 1。
--  - 卖家 ID 为 3 的用户销售了两件商品，但只有一件不是他最喜欢的商品。我们将只把非最喜欢商品列入计数中。
-- 因为卖家 ID 为 2 和 3 的卖家都有一件商品列入计数，所以他们都将显示在输出中。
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
