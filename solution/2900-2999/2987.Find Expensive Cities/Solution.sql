-- ============================================================================
-- 2987. 寻找房价最贵的城市 - 方法一：分组聚合 + 标量子查询
-- 【算法思路】
-- 按 city 对 Listings 表分组，计算每个城市的平均房价 AVG(price)。
-- 在 HAVING 子句中与标量子查询算出的全国平均房价进行比较，保留高于全国均价的城市，并按城市名升序排列。
-- 【图示推演】
-- 假设全国平均房价 AVG(price) = 5,500,000：
--   Chicago      -> AVG = 7,048,706 > 5,500,000 (保留)
--   LosAngeles   -> AVG = 6,262,754 > 5,500,000 (保留)
--   SanFrancisco -> AVG = 3,917,180 <= 5,500,000 (过滤)
-- 最终按 city 升序输出：Chicago, LosAngeles。
-- 【复杂度分析】
-- 时间复杂度 O(n + k log k)，n 为房源数、k 为城市数；空间复杂度 O(k)。
-- ============================================================================

# Write your MySQL query statement below
SELECT city
FROM Listings
GROUP BY city
-- 筛选城市平均房价严格高于全国平均房价的分组
HAVING AVG(price) > (SELECT AVG(price) FROM Listings)
ORDER BY 1;
