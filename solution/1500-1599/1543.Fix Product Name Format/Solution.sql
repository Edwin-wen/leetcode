-- ============================================================================
-- 1543. 产品名称格式修复 - 方法一：CTE 规范化 + 分组聚合
-- 
-- 【算法思路】
-- 1. 在公共表表达式 t 中，使用 TRIM 去除 product_name 前后空格并用 LOWER 转为小写，同时使用 DATE_FORMAT 将 sale_date 格式化为 YYYY-MM。
-- 2. 外层查询按规范化后的 product_name 与 sale_date 分组统计销售次数 COUNT(1)，并按两列升序返回结果。
-- 
-- 【图示推演】
-- Sales 原始行 : (1, 「 LCPHONE 」, 2000-01-16), (2, 「LCPhone」, 2000-01-17)
-- CTE 规范化 t : (「lcphone」, 「2000-01」), (「lcphone」, 「2000-01」)
-- GROUP BY 聚合: (「lcphone」, 「2000-01」, total=2)
-- ORDER BY 排序: 按 product_name 升序，再按 sale_date 升序输出
-- 
-- 【复杂度分析】
--  - 时间复杂度：O(n log n)，其中 n 为 Sales 表行数，分组与排序占主要开销。
--  - 空间复杂度：O(n)，用于存储规范化后的中间结果与分组哈希表。
-- ============================================================================

# Write your MySQL query statement below
WITH
    t AS (
        SELECT
            -- 去除商品名首尾空格并统一转为小写
            LOWER(TRIM(product_name)) AS product_name,
            -- 将销售日期格式化为 YYYY-MM 以便按月汇总
            DATE_FORMAT(sale_date, '%Y-%m') AS sale_date
        FROM Sales
    )
SELECT product_name, sale_date, COUNT(1) AS total
FROM t
-- 按规范化后的商品名与年月分组统计，并按两列升序排列
GROUP BY 1, 2
ORDER BY 1, 2;
