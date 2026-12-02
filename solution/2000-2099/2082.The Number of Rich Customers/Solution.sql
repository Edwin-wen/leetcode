-- ============================================================================
-- 2082. 富有客户的数量 - 方法一：条件过滤 + 去重计数
-- 
-- 【算法思路】
-- 1. 题目要求统计至少有一笔订单金额严格大于 500 的客户数量。
-- 2. 先通过 WHERE amount > 500 过滤出符合条件的订单记录，再用 COUNT(DISTINCT customer_id) 对客户去重计数，避免同一客户多笔大额订单被重复统计。
-- 
-- 【图示推演】
-- Store 表：
--   (bill=6,  cust=1, amt=549) -> >500 保留 (cust=1)
--   (bill=8,  cust=1, amt=834) -> >500 保留 (cust=1)
--   (bill=4,  cust=2, amt=394) -> 过滤
--   (bill=11, cust=3, amt=657) -> >500 保留 (cust=3)
-- 去重计数 DISTINCT customer_id: {1, 3} -> rich_count = 2
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n)，扫描 Store 表并去重统计，n 为记录数。
-- 空间复杂度：O(k)，k 为满足条件的去重客户数。
-- ============================================================================

# Write your MySQL query statement below
-- 对满足条件的客户 ID 去重计数
SELECT COUNT(DISTINCT customer_id) AS rich_count
FROM Store
-- 筛选订单金额严格大于 500 的记录
WHERE amount > 500;
