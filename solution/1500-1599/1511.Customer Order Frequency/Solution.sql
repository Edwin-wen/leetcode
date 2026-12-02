-- ============================================================================
-- 1511. 消费者下单频率 - 方法一：等值连接 + 分组求和
-- 【算法思路】
-- 题目要求找出 2020 年 6 月和 7 月消费总额均不少于 100 的顾客。
-- 将 Orders、Product、Customers 三表通过商品编号与顾客编号等值连接，筛选 2020 年订单后按顾客分组。
-- 在 HAVING 子句中用条件求和分别统计 6 月与 7 月的 quantity * price，同时满足均 >= 100 即为结果。
-- 【图示推演】
-- 三表连接后按 customer_id 分组：
--   customer_id=1 (Winston): 6月=10*10+20*1=120 (>=100), 7月=30*10=300 (>=100) -> 保留
--   customer_id=2 (Jonathan): 6月=20*2=40 (<100), 7月=0 (<100) -> 过滤
--   customer_id=3 (Moustafa): 6月=10*20=200 (>=100), 7月=0 (<100) -> 过滤
-- 最终输出 customer_id=1, name=Winston。
-- 【复杂度分析】
-- 时间复杂度：O(N log N)，N 为订单记录数，主要开销在连接与分组聚合。
-- 空间复杂度：O(N)，用于存储连接结果及分组哈希表。
-- ============================================================================

# Write your MySQL query statement below
SELECT customer_id, name
FROM Orders
-- 连接商品表与顾客表以获取单价和姓名
JOIN Product USING (product_id)
JOIN Customers USING (customer_id)
-- 仅保留 2020 年的订单记录
WHERE YEAR(order_date) = 2020
GROUP BY 1
HAVING
    -- 条件求和统计 6 月消费额并要求不少于 100
    SUM(IF(MONTH(order_date) = 6, quantity * price, 0)) >= 100
    -- 条件求和统计 7 月消费额并要求不少于 100
    AND SUM(IF(MONTH(order_date) = 7, quantity * price, 0)) >= 100;
