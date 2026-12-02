-- ============================================================================
-- 183. 从不订购的客户 - 方法二：LEFT JOIN
-- 
-- 【算法思路】
-- 以 Customers 为左表、Orders 为右表按 c.id = o.customerId 进行左外连接（LEFT JOIN）。
-- 有订单的客户能匹配到至少一条订单记录；从未下单的客户在右表对应列（如 o.id）全部填充为 NULL。
-- 过滤 WHERE o.id IS NULL 即可精确找出从未下单的客户，且规避了 NOT IN 对 NULL 值的语义陷阱。
-- 
-- 【图示推演】
-- LEFT JOIN (Customers c, Orders o ON c.id = o.customerId)：
--   (1, Joe)   <-> (order.id=2, cid=1)  -> o.id 非空（有订单，淘汰）
--   (2, Henry) <-> (NULL, NULL)         -> o.id IS NULL（保留 Henry）
--   (3, Sam)   <-> (order.id=1, cid=3)  -> o.id 非空（有订单，淘汰）
--   (4, Max)   <-> (NULL, NULL)         -> o.id IS NULL（保留 Max）
-- 
-- 【复杂度分析】
--  - 时间复杂度：O(n + m)，连接后顺序扫描过滤（n、m 分别为客户数与订单数）。
--  - 空间复杂度：O(n + m)，取决于连接执行计划所需的哈希表或输出缓冲。
-- ============================================================================

# Write your MySQL query statement below
SELECT name AS Customers
FROM Customers AS c
-- 左外连接保留全部客户，无订单的客户右表字段将补为 NULL
LEFT JOIN Orders AS o ON c.id = o.customerId
-- 只保留右表主键 o.id 为 NULL 的行，即从不订购的客户
WHERE o.id IS NULL;
