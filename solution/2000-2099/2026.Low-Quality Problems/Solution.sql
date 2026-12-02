-- ============================================================================
-- 2026. 低质量的问题 - 方法一：条件过滤 + 排序
-- 
-- 【算法思路】
-- 直接查询 Problems 表，利用 WHERE 子句过滤出喜欢率 likes / (likes + dislikes) 严格小于 0.6 的题目。
-- 最后按 problem_id 升序排列返回结果。
-- 
-- 【图示推演】
--   Problems 表逐行计算 likes / (likes + dislikes)：
--   problem_id=6: 1290/1715 = 0.752 (>= 0.6, 过滤)
--   problem_id=7: 8569/14655 = 0.585 (< 0.6, 保留)
--   按 problem_id 升序输出：7, 10, 11, 13
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，排序筛选后的结果集。
-- 空间复杂度：O(n)。
-- ============================================================================

# Write your MySQL query statement below
SELECT problem_id
FROM Problems
-- 筛选喜欢率严格低于 60% 的低质量题目并按 ID 升序排列
WHERE likes / (likes + dislikes) < 0.6
ORDER BY problem_id;
