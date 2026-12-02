-- ============================================================================
-- 2084. 为订单类型为 0 的客户删除类型为 1 的订单 - 方法二：自连接 LEFT JOIN
-- 
-- 【算法思路】
-- 1. 将 Orders 表自连接为 a 与 b，连接条件为同一客户且订单类型不同（a.order_type != b.order_type）。
-- 2. 若 b.order_type IS NULL，说明该客户只有单一类型的订单（全 0 或全 1），全部保留；若 b.order_type = 1，说明当前行 a 的类型为 0，也应保留；仅当 b.order_type = 0（即 a 为类型 1 且该客户有类型 0）时丢弃。
-- 3. 由于同一客户可能有多笔异型订单导致左连接产生重复行，使用 SELECT DISTINCT 去重。
-- 
-- 【图示推演】
-- a=(c=2,t=0) LEFT JOIN b=(c=2,t=1) -> b.type=1 保留
-- a=(c=2,t=1) LEFT JOIN b=(c=2,t=0) -> b.type=0 过滤
-- a=(c=4,t=1) LEFT JOIN NULL        -> b.type IS NULL 保留
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n + m)，m 为同客户异型订单配对数。
-- 空间复杂度：O(n)，用于连接与去重。
-- ============================================================================

SELECT DISTINCT
    a.order_id,
    a.customer_id,
    a.order_type
FROM Orders AS a
-- 自连接同一客户的不同类型订单，用于探测是否存在异型订单
LEFT JOIN Orders AS b ON a.customer_id = b.customer_id AND a.order_type != b.order_type
-- 无异型订单或异型为类型 1（即自身为类型 0）时保留
WHERE b.order_type IS NULL OR b.order_type = 1;
