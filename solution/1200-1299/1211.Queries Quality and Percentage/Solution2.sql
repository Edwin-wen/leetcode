-- ============================================================================
-- 1211. 查询结果的质量和占比 - 方法二：分组聚合（CAST + CASE 表达式）
-- 【算法思路】
-- 1. 与方法一同按 query_name 分组并排除空查询名，使用 CAST(rating AS DECIMAL) 确保除法为小数运算，具备更好跨数据库可移植性。
-- 2. 使用 CASE WHEN rating < 3 THEN 1 ELSE 0 END 统计劣质行总数，再除以 COUNT(*) 乘以 100 并四舍五入到两位小数。
-- 【图示推演】
-- 按 query_name 分组 -> 每行计算 DECIMAL(rating)/position 与 CASE 劣质标记
-- AVG(...) 得 quality，SUM(CASE)/COUNT(*)*100 得 poor_query_percentage
-- ROUND(..., 2) 保留两位小数输出
-- 【复杂度分析】
-- 时间复杂度：O(n log n) 或 O(n)；空间复杂度：O(k)。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    query_name,
    -- 显式转为 DECIMAL 避免整数除法，求均值并保留两位小数
    ROUND(AVG(CAST(rating AS DECIMAL) / position), 2) AS quality,
    ROUND(
        SUM(
            CASE
                -- 使用 CASE 表达式统计评分小于 3 的劣质查询行数
                WHEN rating < 3 THEN 1
                ELSE 0
            END
        ) / COUNT(*) * 100,
        2
    ) AS poor_query_percentage
FROM Queries
-- 过滤掉 query_name 为 NULL 的脏数据行
WHERE query_name IS NOT NULL
GROUP BY query_name;
