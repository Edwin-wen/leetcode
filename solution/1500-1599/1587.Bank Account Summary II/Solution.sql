-- ============================================================================
-- 1587. 银行账户概要 II - 方法一：等值连接 + 分组求和
-- 
-- 【算法思路】
-- 1. 将 Users 表与 Transactions 表按 account 进行内连接，关联每个用户的姓名与交易流水。
-- 2. 按 account 分组并计算 SUM(amount) AS balance，使用 HAVING balance > 10000 筛选出余额高于 10000 的用户。
-- 
-- 【图示推演】
-- Users JOIN Transactions 按 account 分组:
-- account=900001 (Alice): 7000 + 7000 - 3000 = 11000 (>10000 保留)
-- account=900002 (Bob)  : 1000 (<=10000 过滤)
-- 输出: (Alice, 11000)
-- 
-- 【复杂度分析】
--  - 时间复杂度：O(m + n)，其中 m、n 分别为 Users 与 Transactions 表行数。
--  - 空间复杂度：O(m)，用于分组聚合哈希表。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    name,
    SUM(amount) AS balance
FROM Users
-- 按 account 关联用户表与交易表
JOIN Transactions USING (account)
GROUP BY account
-- 按账户汇总交易额后，筛选余额大于 10000 的记录
HAVING balance > 10000;
