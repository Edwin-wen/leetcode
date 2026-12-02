-- ============================================================================
-- 1158. 市场分析 I - 方法二：LEFT JOIN + 条件求和
-- 【算法思路】
-- 先将 Users 与 Orders 按 user_id = buyer_id 左连接保留全部用户及其所有年份的订单。
-- 按用户分组后，利用 MySQL 布尔表达式 YEAR(order_date) = 2019 返回 1/0 的特性求和，并用 IFNULL(..., 0) 处理无任何订单的用户。
-- 【图示推演】
-- Users LEFT JOIN Orders (ON user_id = buyer_id)：
--   user 1: 订单年份 [2019, 2018] -> SUM([1, 0]) = 1
--   user 3: 无订单 -> SUM(NULL) = NULL -> IFNULL 转为 0
-- 按 user_id 分组即可得到每位用户 2019 年的订单数。
-- 【复杂度分析】
-- 时间复杂度：O(n + m)，连接与分组聚合；空间复杂度：O(n)。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    user_id AS buyer_id,
    join_date,
    -- 条件求和统计 2019 年订单数，无订单时用 IFNULL 转为 0
    IFNULL(SUM(YEAR(order_date) = 2019), 0) AS orders_in_2019
FROM Users AS u
-- 左连接保留全部用户，按第一列 user_id 分组
LEFT JOIN Orders AS o ON u.user_id = buyer_id
GROUP BY 1;
