-- ============================================================================
-- 577. 员工奖金 - 方法一：左连接
-- 
-- 【算法思路】
-- 题目要求同时保留奖金少于 1000 的员工以及完全没有奖金记录的员工。
-- 以 Employee 为左表 LEFT JOIN Bonus 后，未发放奖金的员工其 bonus 为 NULL，用 IFNULL(bonus, 0) < 1000 即可一并筛出。
-- 
-- 【图示推演】
--   Employee LEFT JOIN Bonus USING (empId):
--   (3, Brad, null)   -> IFNULL(null, 0) = 0 < 1000  [保留]
--   (1, Dan, 500)     -> IFNULL(500, 0) = 500 < 1000 [保留]
--   (4, Thomas, 2000) -> 2000 >= 1000                [过滤]
-- 
-- 【复杂度分析】
-- 时间复杂度 O(N + M)，空间复杂度 O(N + M)，其中 N、M 分别为 Employee 和 Bonus 表的行数。
-- ============================================================================

# Write your MySQL query statement below
SELECT name, bonus
FROM Employee
-- 左连接 Bonus 表以保留没有任何奖金记录的员工
LEFT JOIN Bonus USING (empId)
-- 将缺失奖金 NULL 视为 0，统一筛选奖金低于 1000 的记录
WHERE IFNULL(bonus, 0) < 1000;
