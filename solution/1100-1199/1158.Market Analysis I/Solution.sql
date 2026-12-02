-- ============================================================================
-- 1158. 市场分析 I - 方法一：LEFT JOIN 条件过滤 + GROUP BY
-- 【算法思路】
-- 每位用户都必须出现在结果中，即便 2019 年没有作为买家的订单。
-- 以 Users 为主表 LEFT JOIN Orders，将「买家匹配且年份为 2019」写入 ON 子句（避免 WHERE 过滤掉无订单用户），再按用户分组并用 COUNT(order_id) 统计 2019 年订单数。
-- 【图示推演】
-- Users LEFT JOIN Orders (ON user_id=buyer_id AND YEAR=2019)：
--   user 1 -> 2019 订单 1 条 -> COUNT(order_id) = 1
--   user 3 -> 无 2019 订单 -> order_id 为 NULL -> COUNT(order_id) = 0
-- 按 user_id 分组输出所有用户及其 2019 年购买次数。
-- 【复杂度分析】
-- 时间复杂度：O(n + m)，连接与分组扫描 Users(n) 与 Orders(m)；空间复杂度：O(n)。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    u.user_id AS buyer_id,
    u.join_date,
    -- 统计非空 order_id 数量，无匹配订单时自动为 0
    COUNT(order_id) AS orders_in_2019
FROM Users AS u
-- 将年份过滤放在 ON 条件中以保留无 2019 年订单的用户
LEFT JOIN Orders AS o ON u.user_id = o.buyer_id AND YEAR(order_date) = 2019
GROUP BY user_id;
