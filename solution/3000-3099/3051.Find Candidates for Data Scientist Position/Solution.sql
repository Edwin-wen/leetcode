-- ============================================================================
-- 3051. 寻找数据科学家职位的候选人 - 方法一：条件筛选 + 分组统计
-- 
-- 【题目描述】
-- 表：Candidates
-- 
-- +--------------+---------+
-- | Column Name | Type |
-- +--------------+---------+
-- | candidate_id | int |
-- | skill | varchar |
-- +--------------+---------+
-- (candidate_id, skill) 是这张表的主键（有不同值的列）。
-- 每一行包括 candidate_id 和 skill。
-- 
-- 编写一个查询来找到最适合数据科学家职位的 候选人。应聘者必须精通 Python，Tableau 和 PostgreSQL。
-- 
-- 返回结果表，以 candidate_id 升序 排序。
-- 
-- 结果格式如下所示。
-- 
-- 示例 1：
-- 
-- 输入：
-- Candidates 表：
-- +---------------+--------------+
-- | candidate_id | skill |
-- +---------------+--------------+
-- | 123 | Python |
-- | 234 | R |
-- | 123 | Tableau |
-- | 123 | PostgreSQL |
-- | 234 | PowerBI |
-- | 234 | SQL Server |
-- | 147 | Python |
-- | 147 | Tableau |
-- | 147 | Java |
-- | 147 | PostgreSQL |
-- | 256 | Tableau |
-- | 102 | DataAnalysis |
-- +---------------+--------------+
-- 输出：
-- +--------------+
-- | candidate_id |
-- +--------------+
-- | 123 |
-- | 147 |
-- +--------------+
-- 解释：
--  - 候选人 123 和 147 具备数据科学家职位必要的 Python，Tableau 和 PostgreSQL 技能。
--  - 候选人 234 和 102 不具备该职位所需的任何技能。
--  - 候选人 256 精通 Tableau 但没有掌握 Python 和 PostgreSQL。
-- 输出表以 candidate_id 升序排序。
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
