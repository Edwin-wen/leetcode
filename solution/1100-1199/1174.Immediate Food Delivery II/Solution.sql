-- ============================================================================
-- 1174. 即时食物配送 II - 方法一：子查询定位首次订单
-- 
-- 【算法思路】
-- 题设保证每位顾客的首次订单唯一且为 order_date 最早的那一笔，因此先用子查询按 customer_id 分组并取 MIN(order_date)。
-- 外层查询用 (customer_id, order_date) IN (...) 筛选出所有顾客的首单记录，再对「order_date = customer_pref_delivery_date」求平均值 AVG 并乘以 100、保留两位小数。
-- 
-- 【图示推演】
-- customer=1: (08-01, 08-02), (08-11, 08-12) -> 首单 MIN=08-01 (计划订单 -> 0)
-- customer=2: (08-02, 08-02), (08-11, 08-11) -> 首单 MIN=08-02 (即时订单 -> 1)
-- customer=3: (08-21, 08-22)                 -> 首单 MIN=08-21 (计划订单 -> 0)
-- customer=4: (08-09, 08-09)                 -> 首单 MIN=08-09 (即时订单 -> 1)
-- 首单共 4 笔，即时 2 笔 -> AVG = 0.5 -> 0.5 * 100 = 50.00
-- 
-- 【复杂度分析】
-- 时间复杂度 O(n)（哈希聚合/索引扫描）或 O(n log n)；空间复杂度 O(u)，u 为不同顾客数。
-- ============================================================================

# Write your MySQL query statement below
-- 对首单是否即时取平均值并乘以 100 保留两位小数
SELECT ROUND(AVG(order_date = customer_pref_delivery_date) * 100, 2) AS immediate_percentage
FROM Delivery
WHERE
    -- 子查询按顾客分组取最早下单日期，过滤出所有首单
    (customer_id, order_date) IN (
        SELECT customer_id, MIN(order_date)
        FROM Delivery
        GROUP BY 1
    );
