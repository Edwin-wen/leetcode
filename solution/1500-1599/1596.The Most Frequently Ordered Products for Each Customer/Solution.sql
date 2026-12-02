-- ============================================================================
-- 1596. 每位顾客最经常订购的商品 - 方法一：分组 + 窗口函数
-- 
-- 【算法思路】
-- 先在 CTE 表 T 中按 (customer_id, product_id) 分组统计每位顾客对每种商品的订购次数 COUNT(1)。
-- 在分组结果上使用窗口函数 RANK() OVER (PARTITION BY customer_id ORDER BY COUNT(1) DESC)，为每位顾客的各类商品按订购次数降序排名，RANK() 可确保并列第一的商品排名均为 1。
-- 最后将 T 与 Products 表按 product_id 连接，筛选 rk = 1 的记录并输出顾客 ID、商品 ID 和商品名称。
-- 
-- 【图示推演】
-- 假设顾客 1 订购商品 A 共 2 次、商品 B 共 2 次、商品 C 共 1 次：
--   GROUP BY (customer_id, product_id) -> (1, A, cnt=2), (1, B, cnt=2), (1, C, cnt=1)
--   RANK() OVER (PARTITION BY 1 ORDER BY cnt DESC) -> A:rk=1, B:rk=1, C:rk=3
--   JOIN Products + WHERE rk = 1 -> 输出 (1, A, nameA) 与 (1, B, nameB)。
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，主要消耗在分组聚合与窗口函数排序上，n 为 Orders 表行数。
-- 空间复杂度：O(n)，用于存储分组聚合及临时表 T 的中间结果。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            customer_id,
            product_id,
            -- 按顾客分区、按订购次数降序计算并列排名 rk
            RANK() OVER (
                PARTITION BY customer_id
                ORDER BY COUNT(1) DESC
            ) AS rk
        FROM Orders
        -- 按 customer_id 和 product_id 分组统计订购频次
        GROUP BY 1, 2
    )
SELECT customer_id, product_id, product_name
FROM T
-- 关联商品表获取 product_name，仅保留排名第一的商品
JOIN Products USING (product_id)
WHERE rk = 1;
