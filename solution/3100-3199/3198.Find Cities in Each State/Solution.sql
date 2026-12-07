-- ============================================================================
-- 3198. 查找每个州的城市 - 方法一：分组聚合
-- 
-- 【算法思路】
-- 按 state 字段对记录分组，在每个分组内部将 city 按字典序升序排列，并以逗号加空格（', '）拼接为一个字符串。
-- SQL 中直接使用 GROUP_CONCAT(city ORDER BY city SEPARATOR ', ') 并按 state 升序排序；Pandas 中使用 groupby('state')['city'].apply 排序拼接并重置索引。
-- 
-- 【图示推演】
--   输入: (Texas, Houston), (Texas, Austin), (Texas, Dallas)
--   GROUP BY state -> Texas 组内城市 [Houston, Austin, Dallas]
--   组内排序并拼接 -> 「Austin, Dallas, Houston」
--   按 state 升序输出每州一行
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n log n)（排序与分组），空间复杂度：O(n)，其中 n 为记录行数。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    state,
    -- 组内按城市名升序排列并用 ', ' 拼接
    GROUP_CONCAT(city ORDER BY city SEPARATOR ', ') cities
FROM cities
-- 按 state 分组并升序输出
GROUP BY 1
ORDER BY 1;