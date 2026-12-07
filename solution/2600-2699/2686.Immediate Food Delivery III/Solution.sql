-- ============================================================================
-- 2686. 即时食物配送 III - 方法一：分组条件聚合
-- 
-- 【算法思路】
-- 按订单日期 order_date 分组，统计每日中首选交付日期等于订单日期（customer_pref_delivery_date = order_date）的即时订单数。
-- 将每日即时订单数乘以 100 再除以当日总订单数 COUNT(*)，使用 ROUND 保留两位小数，最后按 order_date 升序返回。
-- 
-- 【图示推演】
-- 以 2019-08-01 共 2 笔订单（1 笔即时、1 笔计划）为例：
-- 1. GROUP BY order_date 将同一天的订单归为一组
-- 2. SUM(IF(customer_pref_delivery_date = order_date, 1, 0)) = 1, COUNT(*) = 2
-- 3. ROUND(100 * 1 / 2, 2) = 50.00，按 order_date 升序输出
-- 
-- 【复杂度分析】
--  - 时间复杂度：O(n log n)，分组聚合与按日期排序，n 为 Delivery 表行数。
--  - 空间复杂度：O(n)，用于分组聚合与排序缓冲。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    order_date,
    ROUND(
        -- 统计当日即时交付订单占比并乘以 100 转为百分比
        100 * SUM(IF(customer_pref_delivery_date = order_date, 1, 0)) / COUNT(*),
        2
    ) AS immediate_percentage
FROM Delivery
-- 按订单日期分组统计每日指标
GROUP BY order_date
-- 按订单日期升序排列结果
ORDER BY order_date;
