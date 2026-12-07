-- ============================================================================
-- 3051. 寻找数据科学家职位的候选人 - 方法一：条件筛选 + 分组统计
-- 
-- 【算法思路】
-- 由于 (candidate_id, skill) 是表的主键，同一候选人不会有重复的技能记录。
-- 先用 WHERE 过滤出技能属于 ('Python', 'Tableau', 'PostgreSQL') 的行，
-- 再按 candidate_id 分组，使用 HAVING COUNT(1) = 3 筛选出同时具备这三项技能的候选人，
-- 最后按 candidate_id 升序排列。
-- 
-- 【图示推演】
-- 候选人 123: Python, Tableau, PostgreSQL -> 筛选后 3 行 -> COUNT=3 保留
-- 候选人 147: Python, Tableau, Java, PostgreSQL -> 筛选后 3 行 -> COUNT=3 保留
-- 候选人 256: Tableau -> 筛选后 1 行 -> COUNT=1 过滤
-- 按 candidate_id 升序输出 123, 147。
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，其中 n 为记录行数，过滤后分组与排序耗时。
-- 空间复杂度：O(n)，分组聚合所需的临时空间。
-- ============================================================================

# Write your MySQL query statement below
SELECT candidate_id
FROM Candidates
-- 仅保留目标三项技能的记录
WHERE skill IN ('Python', 'Tableau', 'PostgreSQL')
GROUP BY 1
-- 因主键唯一，计数恰好为 3 即表示三项技能全部具备
HAVING COUNT(1) = 3
ORDER BY 1;
