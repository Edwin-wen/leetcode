-- ============================================================================
-- 1211. 查询结果的质量和占比 - 方法一：分组聚合
-- 【算法思路】
-- 1. 过滤掉 query_name 为 NULL 的记录后，按 query_name 分组。
-- 2. 用 AVG(rating / position) 计算查询质量 quality，用 AVG(rating < 3) * 100 计算劣质查询占比，并用 ROUND 保留两位小数。
-- 【图示推演】
-- Dog 组: (rating=5,pos=1), (rating=5,pos=2), (rating=1,pos=200)
-- quality = AVG(5/1, 5/2, 1/200) = 2.50
-- poor_query_percentage = AVG(0, 0, 1) * 100 = 33.33
-- 【复杂度分析】
-- 时间复杂度：O(n log n) 或 O(n)；空间复杂度：O(k)，k 为不同 query_name 数量。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    query_name,
    -- 计算评分与位置比值的均值并保留两位小数
    ROUND(AVG(rating / position), 2) AS quality,
    -- 利用布尔均值计算评分小于 3 的劣质查询百分比
    ROUND(AVG(rating < 3) * 100, 2) AS poor_query_percentage
FROM Queries
WHERE query_name IS NOT NULL
GROUP BY 1;
