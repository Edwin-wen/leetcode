-- ============================================================================
-- 183. 从不订购的客户 - 方法一：NOT IN
-- 
-- 【算法思路】
-- 「从不订购的客户」等价于客户 id 不在 Orders 表的 customerId 集合中的记录（集合差集）。
-- 先通过子查询取出 Orders 表中的所有 customerId，再在 Customers 表中筛选 id NOT IN 该集合的行。
-- 需注意：SQL 中若子查询结果含 NULL，NOT IN 会恒返回 UNKNOWN；本题外键列通常非空，且 Pandas 的 isin 可安全处理。
-- 
-- 【图示推演】
-- Customers id 集合：{1:Joe, 2:Henry, 3:Sam, 4:Max}
-- Orders customerId 集合：{3, 1}
-- 集合差：{1, 2, 3, 4} - {1, 3} = {2, 4}
-- 对应输出姓名：[Henry, Max]
-- 
-- 【复杂度分析】
--  - 时间复杂度：O(n + m)，哈希半连接或集合查表完成过滤（n、m 分别为客户数与订单数）。
--  - 空间复杂度：O(m)，存储订单客户集合。
-- ============================================================================

# Write your MySQL query statement below
SELECT name AS Customers
FROM Customers
WHERE
    -- 使用 NOT IN 判断客户 id 是否不在已下单客户集合中
    id NOT IN (
        -- 子查询收集 Orders 表中所有产生过订单的 customerId
        SELECT customerId
        FROM Orders
    );
