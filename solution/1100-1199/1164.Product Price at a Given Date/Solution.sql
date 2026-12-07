-- ============================================================================
-- 1164. 指定日期的产品价格 - 方法一：子查询 + 连接
-- 【题目描述】
-- 产品数据表: Products
-- 
-- +---------------+---------+
-- | Column Name | Type |
-- +---------------+---------+
-- | product_id | int |
-- | new_price | int |
-- | change_date | date |
-- +---------------+---------+
-- (product_id, change_date) 是此表的主键（具有唯一值的列组合）。
-- 这张表的每一行分别记录了 某产品 在某个日期 更改后 的新价格。
-- 
-- 一开始，所有产品价格都为 10。
-- 
-- 编写一个解决方案，找出在 2019-08-16 所有产品的价格。
-- 
-- 以 任意顺序 返回结果表。
-- 
-- 结果格式如下例所示。
-- 
-- 示例 1:
-- 
-- 输入：
-- Products 表:
-- +------------+-----------+-------------+
-- | product_id | new_price | change_date |
-- +------------+-----------+-------------+
-- | 1 | 20 | 2019-08-14 |
-- | 2 | 50 | 2019-08-14 |
-- | 1 | 30 | 2019-08-15 |
-- | 1 | 35 | 2019-08-16 |
-- | 2 | 65 | 2019-08-17 |
-- | 3 | 20 | 2019-08-18 |
-- +------------+-----------+-------------+
-- 输出：
-- +------------+-------+
-- | product_id | price |
-- +------------+-------+
-- | 2 | 50 |
-- | 1 | 35 |
-- | 3 | 10 |
-- +------------+-------+
-- 
-- 【算法思路】
-- 每个产品在 2019-08-16 的价格等于该日期（含）之前最后一次改价的 new_price，若此前从未改价则默认为 10。
-- 先用 CTE T 取出所有去重 product_id，再用 CTE P 通过聚合 MAX(change_date) 找出每个产品在 2019-08-16 及之前的最新价格，最后 T LEFT JOIN P 并用 IFNULL 补默认值 10。
-- 【图示推演】
-- Products 表中 2019-08-16 及之前的最新改价 P：
--   product 1 -> 2019-08-16 -> price = 35
--   product 2 -> 2019-08-14 -> price = 50
--   product 3 -> 无记录 -> 左连为 NULL -> IFNULL 补 10。
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，分组聚合与连接扫描；空间复杂度：O(n)。
-- ============================================================================

# Write your MySQL query statement below
WITH
    -- 提取全部不重复的产品 ID
    T AS (SELECT DISTINCT product_id FROM Products),
    P AS (
        SELECT product_id, new_price AS price
        FROM Products
        WHERE
            (product_id, change_date) IN (
                -- 聚合每个产品在 2019-08-16 及之前的最后一次改价日期
                SELECT product_id, MAX(change_date) AS change_date
                FROM Products
                WHERE change_date <= '2019-08-16'
                GROUP BY 1
            )
    )
-- 左连接最新价格，缺失时默认价格为 10
SELECT product_id, IFNULL(price, 10) AS price
FROM T
LEFT JOIN P USING (product_id);
