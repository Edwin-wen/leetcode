-- ============================================================================
-- 2372. 计算每个销售人员的影响力 - 方法一：多表左连接 + 分组求和
-- 
-- 【算法思路】
-- 需要返回每位销售人员的总销售额，且没有客户或没有订单的销售人员也必须保留并显示为 0。
-- 以 Salesperson 为主表依次左连接 Customer 与 Sales，按 salesperson_id 分组后使用 IFNULL(SUM(price), 0) 计算总销售额。
-- 
-- 【图示推演】
-- 1. Salesperson LEFT JOIN Customer：关联销售与其客户（无客户则右侧为 NULL）
-- 2. LEFT JOIN Sales：关联客户的所有订单金额 price
-- 3. GROUP BY salesperson_id -> IFNULL(SUM(price), 0) 输出每位销售的影响力
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n + m + k)，取决于数据库对三表连接与分组的执行计划。
-- 空间复杂度：O(n + m + k)，用于连接与分组聚合。
-- ============================================================================

# Write your MySQL query statement below
-- 左连接保留无订单销售，并用 IFNULL 将空销售额置为 0
SELECT sp.salesperson_id, name, IFNULL(SUM(price), 0) AS total
FROM Salesperson AS sp
LEFT JOIN Customer AS c ON sp.salesperson_id = c.salesperson_id
LEFT JOIN Sales AS s ON s.customer_id = c.customer_id
GROUP BY 1;
