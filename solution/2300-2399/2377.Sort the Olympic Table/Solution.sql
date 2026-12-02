-- ============================================================================
-- 2377. 整理奥运表 - 方法一：多列排序
-- 
-- 【算法思路】
-- 直接对 Olympic 表执行全列查询，并使用 ORDER BY 依次按金牌数、银牌数、铜牌数降序，国家名称升序排列即可。
-- 由于表结构列序依次为 country(1), gold_medals(2), silver_medals(3), bronze_medals(4)，可简写为 ORDER BY 2 DESC, 3 DESC, 4 DESC, 1。
-- 
-- 【图示推演】
-- 比较优先级：gold_medals DESC -> silver_medals DESC -> bronze_medals DESC -> country ASC
-- 示例：China(10,10,20) 与 USA(10,10,20) 奖牌全平
--   按 country 字典序升序：China 排在 USA 之前
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，按多键对表记录进行排序。
-- 空间复杂度：O(n)，用于排序缓冲。
-- ============================================================================

# Write your MySQL query statement below
SELECT *
FROM Olympic
-- 依次按金、银、铜牌数降序，奖牌完全相同时按国家名字典序升序
ORDER BY 2 DESC, 3 DESC, 4 DESC, 1;
