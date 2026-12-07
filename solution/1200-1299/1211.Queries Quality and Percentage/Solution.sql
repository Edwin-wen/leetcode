-- ============================================================================
-- 1211. 查询结果的质量和占比 - 方法一：分组聚合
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
