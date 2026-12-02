-- ============================================================================
-- 1327. 列出指定时间段内所有的下单产品 - 方法一：连接与分组过滤
-- 【算法思路】
-- 将订单表 Orders 与产品表 Products 通过 product_id 内连接，利用 WHERE 筛选出 2020 年 2 月份的订单记录。
-- 按 product_id 分组累加下单数量 SUM(unit)，最后通过 HAVING 过滤出总下单量不少于 100 的产品。
-- 【图示推演】
-- Orders 过滤 2020-02 -> 关联 Products 获取 product_name
-- GROUP BY o.product_id 计算每个产品的 SUM(unit)
-- HAVING unit >= 100 保留达标产品并输出
-- 【复杂度分析】
-- 时间复杂度：O(n + m)，其中 n、m 分别为 Orders 和 Products 的行数。
-- 空间复杂度：O(k)，k 为 2020 年 2 月有订单的不同产品数。
-- ============================================================================

# Write your MySQL query statement below
SELECT product_name, SUM(unit) AS unit
FROM Orders AS o
JOIN Products AS p ON o.product_id = p.product_id
-- 筛选 2020 年 2 月份的订单
WHERE DATE_FORMAT(order_date, '%Y-%m') = '2020-02'
GROUP BY o.product_id
-- 分组聚合后仅保留总下单量不少于 100 的产品
HAVING unit >= 100;
