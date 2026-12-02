-- ============================================================================
-- 574. 当选者 - 方法一：子查询分组计票后连接
-- 
-- 【算法思路】
-- 先在 Vote 表中按 CandidateId 分组统计得票数，按票数降序排列并取第 1 名获胜者编号。
-- 再将该编号与 Candidate 表按 id 内连接，查询并输出获胜者的姓名。
-- 
-- 【图示推演】
--   Vote 计票: {2: 2票, 4: 2票, ...} -> 题设唯一胜者, 假设 id=2 最高
--   子查询 t 返回 id = 2
--   t INNER JOIN Candidate c ON t.id = c.id -> 输出 Name = 「B」
-- 
-- 【复杂度分析】
-- 时间复杂度 O(V log V)（或仅取最大时等价排序复杂度），空间复杂度 O(C)，V 为投票行数，C 为候选人数。
-- ============================================================================

# Write your MySQL query statement below
SELECT Name
FROM (
    -- 子查询在 Vote 表按候选人分组计票，降序取票数最高的 CandidateId
    SELECT CandidateId AS id
    FROM Vote
    GROUP BY CandidateId
    ORDER BY COUNT(id) DESC
    LIMIT 1
) AS t
-- 内连接 Candidate 表获取获胜候选人姓名
INNER JOIN Candidate AS c ON t.id = c.id;
