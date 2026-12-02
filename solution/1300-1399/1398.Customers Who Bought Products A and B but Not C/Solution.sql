-- ============================================================================
-- 1398. 购买了产品 A 和产品 B 却没有购买产品 C 的顾客 - 方法一：LEFT JOIN + GROUP BY + HAVING
-- 【算法思路】
-- 将 Customers 表与 Orders 表按 customer_id 左连接，再按顾客分组。
-- 在 HAVING 子句中利用 MySQL 布尔表达式转 0/1 的特性，通过 SUM(product_name = 'A') > 0、SUM(product_name = 'B') > 0 且 SUM(product_name = 'C') = 0 筛选同时买过 A、B 且未买过 C 的顾客，最后按 customer_id 升序输出。
-- 【图示推演】
-- 顾客 1 (Daniel) 订单：[A, B, D, C] -> A=1, B=1, C=1 -> 排除（买过 C）
-- 顾客 2 (Diana)  订单：[A]          -> A=1, B=0, C=0 -> 排除（未买 B）
-- 顾客 3 (Elizabeth) 订单：[A, B, D] -> A=1, B=1, C=0 -> 保留
-- 最终返回 [(3, Elizabeth)]
-- 【复杂度分析】
-- 时间复杂度：O((N + M) log N)，连接分组与排序；空间复杂度：O(N + M)。
-- ============================================================================

# Write your MySQL query statement below
SELECT customer_id, customer_name
FROM Customers
-- 按 customer_id 左连接订单表
LEFT JOIN Orders USING (customer_id)
GROUP BY 1
-- 筛选买过 A、B 且未买过 C 的顾客
HAVING SUM(product_name = 'A') > 0 AND SUM(product_name = 'B') > 0 AND SUM(product_name = 'C') = 0
-- 按 customer_id 升序排列结果
ORDER BY 1;
