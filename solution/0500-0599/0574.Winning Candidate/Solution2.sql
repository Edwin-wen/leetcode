-- ============================================================================
-- 574. 当选者 - 方法二：左连接候选人后分组排序
-- 
-- 【算法思路】
-- 从 Candidate 表出发左连接 Vote 表，以候选人 id 分组并统计每个人对应的得票记录数 COUNT(1)。
-- 直接按票数降序排列并取第一条记录的 name，省去外层子查询。
-- 
-- 【图示推演】
--   Candidate c LEFT JOIN Vote v ON c.id = v.candidateId
--   按 c.id 分组计数 -> ORDER BY COUNT(1) DESC LIMIT 1
--   直接定位票数最高的候选人并返回 c.name
-- 
-- 【复杂度分析】
-- 时间复杂度 O((C + V) log C)，空间复杂度 O(C)，其中 C 为候选人数，V 为投票数。
-- ============================================================================

# Write your MySQL query statement below
SELECT name
FROM Candidate AS c
-- 将候选人表与投票表按候选人编号左连接
LEFT JOIN Vote AS v ON c.id = v.candidateId
GROUP BY c.id
-- 按候选人分组并依得票数降序取第一名
ORDER BY COUNT(1) DESC
LIMIT 1;
