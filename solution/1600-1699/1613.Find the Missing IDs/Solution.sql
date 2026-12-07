-- ============================================================================
-- 1613. 找到遗失的ID - 方法一：递归 CTE
-- 【题目描述】
-- 表: Customers
-- 
-- +---------------+---------+
-- | Column Name | Type |
-- +---------------+---------+
-- | customer_id | int |
-- | customer_name | varchar |
-- +---------------+---------+
-- customer_id 是该表主键.
-- 该表第一行包含了顾客的名字和 id.
-- 
-- 编写一个解决方案, 找到所有遗失的顾客 id。遗失的顾客 id 是指那些不在 Customers 表中, 值却处于 1 和表中 最大 customer_id 之间的 id.
-- 
-- 注意: 最大的 customer_id 值不会超过 100.
-- 
-- 返回结果按 ids 升序 排列
-- 
-- 查询结果格式如下例所示。
-- 
-- 示例 1:
-- 
-- 输入：
-- Customers 表:
-- +-------------+---------------+
-- | customer_id | customer_name |
-- +-------------+---------------+
-- | 1 | Alice |
-- | 4 | Bob |
-- | 5 | Charlie |
-- +-------------+---------------+
-- 输出：
-- +-----+
-- | ids |
-- +-----+
-- | 2 |
-- | 3 |
-- +-----+
-- 解释：
-- 表中最大的 customer_id 是 5, 所以在范围 [1,5] 内, ID2 和 3 从表中遗失.
-- 
-- 【算法思路】
-- 由于题目保证最大 customer_id 不超过 100，可使用 MySQL 的递归公共表表达式（WITH RECURSIVE）先构造 1 到 100 的连续正整数序列 t。
-- 外层查询在 t 中筛选出严格小于表中最大 customer_id 且未出现在 Customers 表中的编号，天然按升序输出所有遗失的 ID。
-- 【图示推演】
-- 以 Customers 中 customer_id = {1, 4, 5} 为例：
-- 递归 CTE t 生成：1, 2, 3, ..., 100
-- 条件 n < MAX(customer_id) (= 5) 过滤得：1, 2, 3, 4
-- 条件 n NOT IN (1, 4, 5) 过滤得：2, 3 -> 输出 ids = [2, 3]
-- 【复杂度分析】
-- 时间复杂度：O(M + N)，其中 M <= 100 为递归序列上限，N 为 Customers 表行数。
-- 空间复杂度：O(M)，存储递归生成的临时数字表。
-- ============================================================================

# Write your MySQL query statement below
-- 使用递归 CTE 生成 1 到 100 的连续整数候选集
WITH RECURSIVE
    t AS (
        SELECT 1 AS n
        UNION ALL
        SELECT n + 1
        FROM t
        WHERE n < 100
    )
SELECT n AS ids
FROM t
WHERE
    -- 限制候选编号小于表中最大 customer_id
    n < (
        SELECT MAX(customer_id)
        FROM Customers
    )
    -- 排除已在 Customers 表中存在的编号
    AND n NOT IN (
        SELECT customer_id
        FROM Customers
    );
