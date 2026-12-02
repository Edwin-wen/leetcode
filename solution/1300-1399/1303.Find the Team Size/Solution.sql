-- ============================================================================
-- 1303. 求团队人数 - 方法一：分组统计 + 等值连接
-- 【算法思路】
-- 先通过 CTE 按 team_id 分组统计每个团队的总人数，得到临时表 T。
-- 再将原表 Employee 与临时表 T 按 team_id 等值连接，即可为每位员工匹配其所在团队的总人数。
-- 【图示推演】
-- Employee: (1,8), (2,8), (3,8), (4,7), (5,9), (6,9)
-- CTE T (按 team_id 分组): (8, 3), (7, 1), (9, 2)
-- Employee JOIN T USING (team_id):
--  -> (1,3), (2,3), (3,3), (4,1), (5,2), (6,2)
-- 【复杂度分析】
-- 时间复杂度：O(n)，分组聚合与哈希连接均为线性级别。
-- 空间复杂度：O(k)，k 为不同团队的数量。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        -- 按 team_id 分组统计每个团队的人数
        SELECT team_id, COUNT(1) AS team_size
        FROM Employee
        GROUP BY 1
    )
SELECT employee_id, team_size
FROM Employee
-- 将员工表与团队人数表按 team_id 等值连接
JOIN T USING (team_id);
