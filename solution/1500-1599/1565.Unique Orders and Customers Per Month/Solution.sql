-- ============================================================================
-- 1565. 按月统计订单数与顾客数 - 方法一：条件筛选 + 分组统计
-- 【算法思路】
-- 1. 先按条件 invoice > 20 过滤出符合金额要求的订单记录。
-- 2. 将 order_date 提取为「YYYY-MM」格式的月份字段，按月份分组。
-- 3. 在每个月份分组内，统计订单总数 COUNT(order_id) 与去重后的顾客数 COUNT(DISTINCT customer_id)。
-- 【图示推演】
--   输入 Orders 中 invoice > 20 的行：
--   (1, 2020-09-15, cust=1, 30), (2, 2020-09-17, cust=2, 90), (4, 2020-10-20, cust=3, 21)
--   按月分组汇总：
--   2020-09 -> order_count=2, customer_count=2
--   2020-10 -> order_count=1, customer_count=1
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，空间复杂度：O(n)，其中 n 为订单表行数。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    -- 格式化日期为年月用于分组
    DATE_FORMAT(order_date, '%Y-%m') AS month,
    COUNT(order_id) AS order_count,
    COUNT(DISTINCT customer_id) AS customer_count
FROM Orders
-- 仅保留发票金额大于 20 的订单
WHERE invoice > 20
GROUP BY 1;
