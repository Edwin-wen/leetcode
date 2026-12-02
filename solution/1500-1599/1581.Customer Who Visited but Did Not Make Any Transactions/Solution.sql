-- ============================================================================
-- 1581. 进店却未进行过交易的顾客 - 方法一：子查询 + 分组统计
-- 
-- 【算法思路】
-- 1. 子查询获取 Transactions 表中所有产生过交易的 visit_id 集合。
-- 2. 外层在 Visits 表中通过 NOT IN 过滤出未产生交易的访问记录，再按 customer_id 分组计数。
-- 
-- 【图示推演】
-- Transactions.visit_id 集合: {1, 2, 5}
-- Visits 过滤 NOT IN 后保留: (4, 30), (6, 96), (7, 54), (8, 54)
-- GROUP BY customer_id: (30, 1), (96, 1), (54, 2)
-- 
-- 【复杂度分析】
--  - 时间复杂度：O(m + n)，其中 m、n 分别为 Visits 与 Transactions 表行数（哈希反半连接）。
--  - 空间复杂度：O(n)，用于构建子查询去重集合与分组哈希表。
-- ============================================================================

# Write your MySQL query statement below
SELECT customer_id, COUNT(1) AS count_no_trans
FROM Visits
-- 过滤掉在 Transactions 表中存在交易记录的 visit_id
WHERE visit_id NOT IN (SELECT visit_id FROM Transactions)
GROUP BY 1;
