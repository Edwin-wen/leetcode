-- ============================================================================
-- 1699. 两人之间的通话次数 - 方法一：IF 规范化 + 分组统计
-- 【算法思路】
-- 通话关系是无向的，(a, b) 与 (b, a) 属于同一对用户，题目要求 person1 < person2。
-- 使用 IF(from_id < to_id, ...) 将较小编号映射为 person1、较大编号映射为 person2，再按 (person1, person2) 分组统计通话次数与总时长。
-- 【图示推演】
-- 原始记录：(1, 2, 59) 与 (2, 1, 11)
-- 规范化后：均映射为 person1 = 1, person2 = 2
-- 分组聚合：COUNT(1) = 2, SUM(duration) = 59 + 11 = 70
-- 【复杂度分析】
-- 时间复杂度：O(n log n) 或 O(n)（取决于数据库分组实现，n 为通话记录数）；空间复杂度：O(n)。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    -- 用 IF 取较小编号作为 person1，较大编号作为 person2
    IF(from_id < to_id, from_id, to_id) AS person1,
    IF(from_id < to_id, to_id, from_id) AS person2,
    COUNT(1) AS call_count,
    SUM(duration) AS total_duration
FROM Calls
-- 按规范化后的两人编号分组统计次数与总时长
GROUP BY 1, 2;
