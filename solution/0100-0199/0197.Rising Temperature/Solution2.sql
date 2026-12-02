-- ============================================================================
-- 197. 上升的温度 - 方法二：自连接 + SUBDATE
-- 
-- 【算法思路】
-- 与方法一思路相同，但将连接条件改写为 SUBDATE(w1.recordDate, 1) = w2.recordDate。
-- 该写法直接把「今天减 1 天」作为等值键去匹配 w2.recordDate，有助于数据库优化器在 recordDate 上利用等值哈希连接或索引查找。
-- 
-- 【图示推演】
-- SUBDATE(w1.recordDate, 1) = w2.recordDate：
--   w1=2015-01-02 -> 减 1 天得 2015-01-01 -> 命中 w2(id=1)，25 > 10 -> 保留 id=2
--   w1=2015-01-04 -> 减 1 天得 2015-01-03 -> 命中 w2(id=3)，30 > 20 -> 保留 id=4
-- 
-- 【复杂度分析】
--  - 时间复杂度：O(n)（若 recordDate 有索引并走等值连接）或 O(n^2) 最坏情况（n 为记录数）。
--  - 空间复杂度：O(1) 额外辅助空间（不计输出）。
-- ============================================================================

# Write your MySQL query statement below
SELECT w1.id
FROM Weather AS w1
-- 用 SUBDATE(w1.recordDate, 1) = w2.recordDate 做等值日期匹配并比较温度
JOIN Weather AS w2 ON SUBDATE(w1.recordDate, 1) = w2.recordDate AND w1.temperature > w2.temperature;
