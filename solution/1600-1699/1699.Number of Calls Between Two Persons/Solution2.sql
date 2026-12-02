-- ============================================================================
-- 1699. 两人之间的通话次数 - 方法二：LEAST/GREATEST 规范化 + 分组统计
-- 【算法思路】
-- 与方法一思想相同，使用 SQL 内置函数 LEAST(from_id, to_id) 和 GREATEST(from_id, to_id) 直接规范化两人编号顺序。
-- 再按规范化后的 (person1, person2) 分组，分别用 COUNT(1) 和 SUM(duration) 统计次数与总时长。
-- 【图示推演】
-- 原始记录：(3, 4, 100), (4, 3, 499)
-- LEAST/GREATEST -> 均映射为 (3, 4)
-- 分组聚合 -> call_count = 2, total_duration = 599
-- 【复杂度分析】
-- 时间复杂度：O(n log n) 或 O(n)（取决于数据库分组实现，n 为通话记录数）；空间复杂度：O(n)。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    -- 用 LEAST/GREATEST 规范化两人编号使 person1 < person2
    LEAST(from_id, to_id) AS person1,
    GREATEST(from_id, to_id) AS person2,
    COUNT(1) AS call_count,
    SUM(duration) AS total_duration
FROM Calls
-- 按两人编号分组聚合通话次数和总时长
GROUP BY 1, 2;
