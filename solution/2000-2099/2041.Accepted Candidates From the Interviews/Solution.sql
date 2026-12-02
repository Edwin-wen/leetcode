-- ============================================================================
-- 2041. 面试中被录取的候选人 - 方法一：连接表 + 分组 + 过滤
-- 【算法思路】
-- 候选人信息与各轮面试成绩分别存储在 Candidates 和 Rounds 表中，通过 interview_id 关联。
-- 先内连接两表并过滤工作年限 years_of_exp >= 2 的记录，再按 candidate_id 分组累加各轮分数，最后筛出总分严格大于 15 的候选人。
-- 【图示推演】
-- Candidates(id=11, exp=3, interview=104) JOIN Rounds(interview=104, scores=[8, 9])
--   -> 过滤 exp >= 2 保留 id=11
--   -> 按 candidate_id 分组求和：SUM(score) = 8 + 9 = 17
--   -> HAVING SUM(score) > 15 成立，输出 candidate_id = 11
-- 【复杂度分析】
-- 时间复杂度：O(m + n)，其中 m、n 分别为两表的行数（基于哈希连接与哈希分组）。
-- 空间复杂度：O(m + n)。
-- ============================================================================

# Write your MySQL query statement below
SELECT candidate_id
FROM Candidates
-- 通过 interview_id 连接 Candidates 与 Rounds 表
JOIN Rounds USING (interview_id)
-- 在分组前先过滤掉工作年限不足 2 年的候选人
WHERE years_of_exp >= 2
GROUP BY 1
-- 按候选人分组后筛选各轮面试总分严格大于 15 的记录
HAVING SUM(score) > 15;
