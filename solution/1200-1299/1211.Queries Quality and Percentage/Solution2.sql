-- ============================================================================
-- 1211. 查询结果的质量和占比 - 方法二：分组聚合（CAST + CASE 表达式）
-- 【题目描述】
-- Queries 表：
-- 
-- +-------------+---------+
-- | Column Name | Type |
-- +-------------+---------+
-- | query_name | varchar |
-- | result | varchar |
-- | position | int |
-- | rating | int |
-- +-------------+---------+
-- 此表可能有重复的行。
-- 此表包含了一些从数据库中收集的查询信息。
-- “位置”（position）列的值为 1 到 500 。
-- “评分”（rating）列的值为 1 到 5 。评分小于 3 的查询被定义为质量很差的查询。
-- 
-- 将查询结果的质量 quality 定义为：
-- 
-- 各查询结果的评分与其位置之间比率的平均值。
-- 
-- 将劣质查询百分比 poor_query_percentage 定义为：
-- 
-- 评分小于 3 的查询结果占全部查询结果的百分比。
-- 
-- 编写解决方案，找出每次的 query_name 、 quality 和 poor_query_percentage。
-- 
-- quality 和 poor_query_percentage 都应 四舍五入到小数点后两位 。
-- 
-- 当四舍五入到小数点后两位时，位于两个可能结果中间的值会被四舍五入到远离零的结果。例如，0.125 会被四舍五入到 0.13。
-- 
-- 以 任意顺序 返回结果表。
-- 
-- 结果格式如下所示：
-- 
-- 示例 1：
-- 
-- 输入：
-- Queries table:
-- +------------+-------------------+----------+--------+
-- | query_name | result | position | rating |
-- +------------+-------------------+----------+--------+
-- | Dog | Golden Retriever | 1 | 5 |
-- | Dog | German Shepherd | 2 | 5 |
-- | Dog | Mule | 200 | 1 |
-- | Cat | Shirazi | 5 | 2 |
-- | Cat | Siamese | 3 | 3 |
-- | Cat | Sphynx | 7 | 4 |
-- +------------+-------------------+----------+--------+
-- 输出：
-- +------------+---------+-----------------------+
-- | query_name | quality | poor_query_percentage |
-- +------------+---------+-----------------------+
-- | Dog | 2.50 | 33.33 |
-- | Cat | 0.66 | 33.33 |
-- +------------+---------+-----------------------+
-- 解释：
-- Dog 查询结果的质量为 ((5 / 1) + (5 / 2) + (1 / 200)) / 3 = 2.50
-- Dog 查询结果的劣质查询百分比为 (1 / 3) * 100 = 33.33
-- 
-- Cat 查询结果的质量为 ((2 / 5) + (3 / 3) + (4 / 7)) / 3 = 0.66
-- Cat 查询结果的劣质查询百分比为 (1 / 3) * 100 = 33.33
-- 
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
