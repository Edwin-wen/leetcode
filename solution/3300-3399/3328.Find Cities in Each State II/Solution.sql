-- ============================================================================
-- 3328. 查找每个州的城市 II - 方法一：分组聚合 + 过滤
-- 
-- 【算法思路】
-- 按州名 state 分组，对每个州聚合三项指标：按字典序拼接城市列表、统计城市名与州名首字母相同的数量 matching_letter_count、以及该州的城市总数。
-- 过滤保留城市总数 >= 3 且 matching_letter_count > 0 的州，最终按 matching_letter_count 降序、state 升序输出结果。
-- 
-- 【图示推演】
-- 以 New York 为例（4 个城市：Buffalo, New York City, Newark, Rochester）：
--   首字母匹配 'N' 的城市：New York City, Newark -> matching_letter_count = 2
--   city_count = 4 >= 3 且 matching_letter_count = 2 > 0 -> 保留该州
--   拼接结果：Buffalo, New York City, Newark, Rochester。
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，主要耗时在组内城市排序拼接及结果排序。
-- 空间复杂度：O(n)，用于存储分组聚合后的中间表。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    state,
    -- 将同州城市按字母顺序以逗号和空格拼接
    GROUP_CONCAT(city ORDER BY city SEPARATOR ', ') AS cities,
    COUNT(
        CASE
            WHEN LEFT(city, 1) = LEFT(state, 1) THEN 1
        END
    ) AS matching_letter_count
FROM cities
GROUP BY 1
-- 过滤保留至少 3 个城市且存在首字母匹配城市的州
HAVING COUNT(city) >= 3 AND matching_letter_count > 0
ORDER BY 3 DESC, 1;
