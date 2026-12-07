-- ============================================================================
-- 2701. 连续递增交易 - 方法一：左连接标记断点 + 窗口前缀和分段
-- 
-- 【算法思路】
-- 将 Transactions 自左连接：尝试为每条交易 t1 匹配同一客户前一天（DATEDIFF = 1）且金额更小（t1.amount > t2.amount）的交易 t2。
-- 若匹配失败（t2.customer_id IS NULL），说明 t1 是某段连续递增区间的起点（断点标记为 1，否则为 0）。按 (customer_id, transaction_date) 对断点标记求窗口前缀和得到段号 s，最后按 (customer_id, s) 分组筛选出连续天数 >= 3 的区间。
-- 
-- 【图示推演】
-- 以 customer 101 在 5/1(100), 5/2(150), 5/3(200), 5/4(180) 为例：
-- 1. 左连前一天更小金额：5/1 无前驱(断点=1), 5/2 命中(0), 5/3 命中(0), 5/4 金额下降(断点=1)
-- 2. 窗口前缀和分段 s：5/1..5/3 均为 s=1（共 3 天 >= 3），5/4 为 s=2（共 1 天）
-- 3. 分组聚合输出 (101, 2023-05-01, 2023-05-03)
-- 
-- 【复杂度分析】
--  - 时间复杂度：O(n log n)，自连接、窗口排序与分组聚合的开销，n 为交易表行数。
--  - 空间复杂度：O(n)，用于存储 CTE 临时结果集。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            t1.*,
            SUM(
                CASE
                    -- 无法连上前一天更小金额记录时记为新段起点（1），通过窗口前缀和分配段号 s
                    WHEN t2.customer_id IS NULL THEN 1
                    ELSE 0
                END
            ) OVER (ORDER BY customer_id, transaction_date) AS s
        FROM Transactions AS t1
        LEFT JOIN Transactions AS t2
            ON t1.customer_id = t2.customer_id
            -- 左连接同一客户前一天且交易金额严格更小的记录
            AND t1.amount > t2.amount
            AND DATEDIFF(t1.transaction_date, t2.transaction_date) = 1
    )
SELECT
    customer_id,
    MIN(transaction_date) AS consecutive_start,
    MAX(transaction_date) AS consecutive_end
FROM T
GROUP BY customer_id, s
-- 按客户与段号分组，筛选出至少连续 3 天金额递增的区间
HAVING COUNT(1) >= 3
ORDER BY customer_id;
