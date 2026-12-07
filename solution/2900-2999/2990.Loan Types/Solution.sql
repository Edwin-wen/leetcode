-- ============================================================================
-- 2990. 贷款类型 - 方法一：分组条件求和
-- 【算法思路】
-- 按 user_id 对 Loans 表分组，利用 MySQL 中布尔表达式为真返回 1、为假返回 0 的特性，分别统计 Refinance 与 Mortgage 贷款的笔数。
-- 在 HAVING 子句中要求两种贷款笔数均大于 0，即可筛出同时拥有这两种贷款类型的用户，最后按 user_id 升序排列。
-- 【图示推演】
-- 按 user_id 分组统计 (Refinance 笔数, Mortgage 笔数)：
--   user_id=101 -> (0, 1)  不满足
--   user_id=102 -> (1, 1)  均 > 0，满足并保留
--   user_id=103 -> (1, 0)  不满足
--   user_id=104 -> (0, 1)  不满足
-- 【复杂度分析】
-- 时间复杂度 O(n + u log u)，n 为贷款记录数、u 为用户数；空间复杂度 O(u)。
-- ============================================================================

# Write your MySQL query statement below
SELECT user_id
FROM Loans
GROUP BY 1
-- 筛选同时持有至少一笔 Refinance 和一笔 Mortgage 贷款的用户
HAVING SUM(loan_type = 'Refinance') > 0 AND SUM(loan_type = 'Mortgage') > 0
ORDER BY 1;
