-- ============================================================================
-- 2990. 贷款类型 - 方法一：分组条件求和
-- 【题目描述】
-- 表： Loans
-- 
-- +-------------+---------+
-- | Column Name | Type |
-- +-------------+---------+
-- | loan_id | int |
-- | user_id | int |
-- | loan_type | varchar |
-- +-------------+---------+
-- loan_id 是这张表具有唯一值的列。
-- 该表包含 loan_id, user_id,和 loan_type。
-- 
-- 编写一个解决方案，找出所有具有同时具有 Refinance 贷款类型和 Mortgage 贷款类型的 user_id（需去重）。
-- 
-- 按 升序 返回结果表中的 user_id。
-- 
-- 返回结果表格式如下例所示。
-- 
-- 示例 1:
-- 
-- 输入：
-- Loans table:
-- +---------+---------+-----------+
-- | loan_id | user_id | loan_type |
-- +---------+---------+-----------+
-- | 683 | 101 | Mortgage |
-- | 218 | 101 | AutoLoan |
-- | 802 | 101 | Inschool |
-- | 593 | 102 | Mortgage |
-- | 138 | 102 | Refinance |
-- | 294 | 102 | Inschool |
-- | 308 | 103 | Refinance |
-- | 389 | 104 | Mortgage |
-- +---------+---------+-----------+
-- 输出
-- +---------+
-- | user_id |
-- +---------+
-- | 102 |
-- +---------+
-- 解释
--  - User_id 101 有三种贷款类型，其中之一是 Mortgage。但是，此用户没有任何类别为 Refinance 的贷款类型，因此用户 101 不会被考虑。
--  - User_id 102 拥有三种贷款类型：一种是 Mortgage，一种是 Refinance。因此，用户 102 将包括在结果中。
--  - User_id 103 有一种 Refinance 贷款类型，但没有 Mortgage 贷款类型，因此用户 103 不会被考虑。
--  - User_id 104 有一种 Mortgage 贷款类型，但没有 Refinance 贷款类型，因此用户 104 不会被考虑。
-- 输出表以升序按 user_id 排序。
-- 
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
