-- ============================================================================
-- 2329. 产品销售分析 V - 方法一：表连接 + 分组求和
-- 【算法思路】
-- 将 Sales 表与 Product 表通过 product_id 内连接，以获取每条销售记录对应的产品单价。
-- 按 user_id 分组计算每位用户的总消费额 SUM(quantity * price) 记为 spending。
-- 最终按 spending 降序、user_id 升序排列返回结果。
-- 【图示推演】
-- Sales JOIN Product ON product_id -> 每行得到 (user_id, quantity * price)
-- GROUP BY user_id -> 聚合求和得每位用户总消费额 spending
-- ORDER BY spending DESC, user_id ASC -> 按题目要求排序输出
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，分组聚合与最终排序的时间复杂度。
-- 空间复杂度：O(n)，哈希分组与排序缓冲区占用线性空间。
-- ============================================================================

# Write your MySQL query statement below
-- 关联单价并按用户分组汇总总消费额，按消费降序、用户升序输出
SELECT user_id, SUM(quantity * price) AS spending
FROM Sales
JOIN Product USING (product_id)
GROUP BY 1
ORDER BY 2 DESC, 1;
