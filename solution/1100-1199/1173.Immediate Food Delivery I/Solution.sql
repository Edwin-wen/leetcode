-- ============================================================================
-- 1173. 即时食物配送 I - 方法一：条件布尔求和
-- 
-- 【算法思路】
-- 根据题意，当下单日期 order_date 与期望配送日期 customer_pref_delivery_date 相等时为「即时订单」。
-- 在 MySQL 中布尔表达式成立返回 1、否则返回 0，因此用 SUM(order_date = customer_pref_delivery_date) 即可直接统计即时订单总数，再除以 COUNT(1) 乘以 100 并四舍五入保留两位小数。
-- 
-- 【图示推演】
-- Delivery 表行: (id=1, 08-01, 08-02)->0, (id=2, 08-02, 08-02)->1, (id=3, 08-11, 08-12)->0
-- 假设共 6 条记录且有 1 条满足 order_date = customer_pref_delivery_date
-- SUM(...) = 1, COUNT(1) = 6 -> 1 / 6 * 100 = 16.666... -> ROUND(..., 2) = 16.67
-- 
-- 【复杂度分析】
-- 时间复杂度 O(n)，全表一次聚合扫描；空间复杂度 O(1)。
-- ============================================================================

# Write your MySQL query statement below
SELECT ROUND(
    -- 布尔等式在 SUM 中视为 0/1 计数，除以总行数并乘 100 后四舍五入保留两位小数
    SUM(order_date = customer_pref_delivery_date) / COUNT(1) * 100,
    2
) AS immediate_percentage
FROM Delivery;
