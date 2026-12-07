-- ============================================================================
-- 3705. 寻找黄金时段客户 - 方法一：分组统计
-- 
-- 【算法思路】
-- 1. 先标记每笔订单是否落在高峰时段（11:00-14:00 或 18:00-21:00），再按 customer_id 分组聚合，统计总订单数、高峰时段订单数、非空评分数与平均评分。
-- 2. 按题目要求筛选同时满足四个条件的客户：总订单数 >= 3、高峰时段占比 >= 60%、平均评分 >= 4.0、已评价订单占比 >= 50%。
-- 3. 最后按 average_rating 降序、customer_id 降序排列并输出指定列。
-- 
-- 【图示推演】
-- 按 customer_id 聚合示例：
--   C1: total=5, peak=4 (80%>=60%), rated=3 (60%>=50%), avg=4.33 (>=4.0) -> 保留
--   C2: total=2 (<3) -> 过滤
--   C3: total=4, peak=2 (50%<60%) -> 过滤
-- 排序输出: 按 average_rating DESC, customer_id DESC -> [C1]
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，分组聚合耗时 O(n)，结果排序耗时 O(k log k)。
-- 空间复杂度：O(n)，用于存储分组聚合后的中间结果。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    customer_id,
    COUNT(1) total_orders,
    -- 计算高峰时段订单占比并四舍五入取整
    ROUND(
        SUM(
            TIME(order_timestamp) BETWEEN '11:00:00' AND '14:00:00'
            OR TIME(order_timestamp) BETWEEN '18:00:00' AND '21:00:00'
        ) / COUNT(1) * 100
    ) peak_hour_percentage,
    ROUND(AVG(order_rating), 2) average_rating
FROM restaurant_orders
-- 按客户 ID 分组聚合
GROUP BY customer_id
HAVING
    -- 过滤满足总订单数、高峰占比、平均评分及评价率条件的客户
    total_orders >= 3
    AND 5 * SUM(
        TIME(order_timestamp) BETWEEN '11:00:00' AND '14:00:00'
        OR TIME(order_timestamp) BETWEEN '18:00:00' AND '21:00:00'
    ) >= 3 * COUNT(1)
    AND average_rating >= 4.0
    AND SUM(order_rating IS NOT NULL) / total_orders >= 0.5
-- 按平均评分降序、客户 ID 降序输出
ORDER BY average_rating DESC, customer_id DESC;
