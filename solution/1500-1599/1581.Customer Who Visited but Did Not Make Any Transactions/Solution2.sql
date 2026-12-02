-- ============================================================================
-- 1581. 进店却未进行过交易的顾客 - 方法二：左连接 + 分组统计
-- 
-- 【算法思路】
-- 1. 将 Visits 表与 Transactions 表按 visit_id 进行左连接（LEFT JOIN），未发生交易的访问其右表列 amount 为 NULL。
-- 2. 过滤 WHERE amount IS NULL 的行，再按 customer_id 分组统计次数。
-- 
-- 【图示推演】
-- Visits LEFT JOIN Transactions:
-- (visit=1, cid=23, amt=310) -> 过滤
-- (visit=4, cid=30, amt=NULL), (visit=7, cid=54, amt=NULL), (visit=8, cid=54, amt=NULL)
-- GROUP BY customer_id -> (30, 1), (54, 2)
-- 
-- 【复杂度分析】
--  - 时间复杂度：O(m + n)，其中 m、n 分别为两表行数（哈希连接）。
--  - 空间复杂度：O(m + n)，用于存储连接与分组中间结果。
-- ============================================================================

# Write your MySQL query statement below
SELECT customer_id, COUNT(1) AS count_no_trans
FROM Visits
LEFT JOIN Transactions USING (visit_id)
-- 左连接后右表 amount 为 NULL 即表示该次进店未发生交易
WHERE amount IS NULL
GROUP BY 1;
