-- ============================================================================
-- 3564. 季节性销售分析 - 方法一：等值连接 + 分组聚合 + 窗口函数
-- 【算法思路】
-- 将 sales 与 products 按 product_id 内连接，根据 sale_date 的月份将每条记录映射到四个季节（Winter/Spring/Summer/Fall）。
-- 按 (season, category) 分组聚合，计算每个季节各分类的总销量 total_quantity 与总收入 total_revenue = SUM(quantity * price)。
-- 在每个季节分区内，按 total_quantity 降序、total_revenue 降序、category 升序排名，筛选排名第一的分类，最后按 season 升序返回。
-- 【图示推演】
-- 1. 连接并映射季节：2023-01-15 -> Winter, category='Apparel', qty=10, rev=200
-- 2. 按 (season, category) 聚合：得到每个季节各分类的 (total_quantity, total_revenue)
-- 3. 窗口排名 RANK() OVER (PARTITION BY season ORDER BY qty DESC, rev DESC, category ASC) 取 rk = 1
-- 【复杂度分析】
-- 时间复杂度：O(N log N)，其中 N 为销售记录数，主要开销在分组聚合与窗口排序。
-- 空间复杂度：O(N)，用于存储连接与聚合后的中间表。
-- ============================================================================

# Write your MySQL query statement below
WITH
    -- CTE SeasonalSales：连接两表、按月份划分四季并聚合总销量与总收入
    SeasonalSales AS (
        SELECT
            CASE
                WHEN MONTH(sale_date) IN (12, 1, 2) THEN 'Winter'
                WHEN MONTH(sale_date) IN (3, 4, 5) THEN 'Spring'
                WHEN MONTH(sale_date) IN (6, 7, 8) THEN 'Summer'
                WHEN MONTH(sale_date) IN (9, 10, 11) THEN 'Fall'
            END AS season,
            category,
            SUM(quantity) AS total_quantity,
            SUM(quantity * price) AS total_revenue
        FROM sales
        JOIN products USING (product_id)
        GROUP BY 1, 2
    ),
    -- CTE TopCategoryPerSeason：按季节分区并对销量、收入降序及类别升序排名
    TopCategoryPerSeason AS (
        SELECT
            *,
            RANK() OVER (
                PARTITION BY season
                ORDER BY total_quantity DESC, total_revenue DESC, category ASC
            ) AS rk
        FROM SeasonalSales
    )
-- 筛选每个季节排名第 1 的分类并按季节升序输出
SELECT season, category, total_quantity, total_revenue
FROM TopCategoryPerSeason
WHERE rk = 1
ORDER BY 1;
