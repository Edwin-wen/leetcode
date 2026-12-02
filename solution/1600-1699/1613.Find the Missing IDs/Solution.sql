-- ============================================================================
-- 1613. 找到遗失的ID - 方法一：递归 CTE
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
