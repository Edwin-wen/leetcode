-- ============================================================================
-- 2084. 为订单类型为 0 的客户删除类型为 1 的订单 - 方法一：CTE + NOT EXISTS
-- 
-- 【算法思路】
-- 1. 规则等价于：保留所有 order_type = 0 的订单，以及那些「不存在类型为 0 订单的客户」的订单。
-- 2. 先用 CTE 临时表 T 找出所有拥有 order_type = 0 订单的去重 customer_id。
-- 3. 查询 Orders 表时，筛选满足 order_type = 0 或客户不在 T 中（NOT EXISTS）的记录。
-- 
-- 【图示推演】
-- Orders: (c=1,t=0), (c=2,t=0), (c=2,t=1), (c=4,t=1)
-- CTE T (有类型0的客户): {1, 2}
--   (c=1, t=0) -> order_type=0 保留
--   (c=2, t=0) -> order_type=0 保留
--   (c=2, t=1) -> 2 在 T 中，丢弃
--   (c=4, t=1) -> 4 不在 T 中，保留
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n)，构造 CTE 并通过哈希半连接/反连接过滤。
-- 空间复杂度：O(k)，k 为拥有类型 0 订单的客户数量。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        -- CTE 提取所有至少有一笔类型 0 订单的客户集合
        SELECT DISTINCT customer_id
        FROM Orders
        WHERE order_type = 0
    )
SELECT *
FROM Orders AS o
-- 保留类型 0 订单，或客户不在类型 0 集合中的类型 1 订单
WHERE order_type = 0 OR NOT EXISTS (SELECT 1 FROM T AS t WHERE t.customer_id = o.customer_id);
