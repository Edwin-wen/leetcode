-- ============================================================================
-- 1303. 求团队人数 - 方法二：左连接
-- 【算法思路】
-- 将 Employee 表按 team_id 进行自左连接，使每位员工与其同团队的所有成员（含自身）配对。
-- 随后按 e1.employee_id 分组并统计匹配行数，即为该员工所在团队的总人数。
-- 【图示推演】
-- e1(1, team=8) 左连接 e2(team=8) -> 匹配 e2.id ∈ {1, 2, 3} -> COUNT = 3
-- e1(4, team=7) 左连接 e2(team=7) -> 匹配 e2.id ∈ {4}       -> COUNT = 1
-- e1(5, team=9) 左连接 e2(team=9) -> 匹配 e2.id ∈ {5, 6}    -> COUNT = 2
-- 【复杂度分析】
-- 时间复杂度：O(sum(c_i^2))，其中 c_i 为各团队人数，自连接按团队产生笛卡尔积。
-- 空间复杂度：O(n)，用于分组聚合。
-- ============================================================================

# Write your MySQL query statement below
SELECT e1.employee_id, COUNT(1) AS team_size
FROM Employee AS e1
-- 按 team_id 自左连接同团队所有成员，再按员工 ID 分组计数
LEFT JOIN Employee AS e2 USING (team_id)
GROUP BY 1;
