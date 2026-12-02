-- ============================================================================
-- 586. 订单最多的客户 - 方法一：分组计数 + 排序
-- 
-- 【算法思路】
-- 在 Orders 表中按 customer_number 分组，统计每位客户的订单总数 COUNT(1)。
-- 按订单数量降序排序后通过 LIMIT 1 取出下单最多的客户编号。
-- 
-- 【图示推演】
--   Orders: (1, cust=1), (2, cust=2), (3, cust=3), (4, cust=3)
--   GROUP BY customer_number -> {1: 1单, 2: 1单, 3: 2单}
--   ORDER BY COUNT(1) DESC LIMIT 1 -> 输出 3
-- 
-- 【复杂度分析】
-- 时间复杂度 O(N log C)，空间复杂度 O(C)，其中 N 为订单总数，C 为客户数。
-- ============================================================================

# Write your MySQL query statement below
SELECT customer_number
FROM orders
GROUP BY customer_number
-- 按客户分组统计订单数并降序取第一条记录
ORDER BY COUNT(1) DESC
LIMIT 1;
