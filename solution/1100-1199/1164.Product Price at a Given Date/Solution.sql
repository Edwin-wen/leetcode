-- ============================================================================
-- 1164. 指定日期的产品价格 - 方法一：子查询 + 连接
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
