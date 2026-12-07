-- ============================================================================
-- 1596. 每位顾客最经常订购的商品 - 方法一：分组 + 窗口函数
-- 
-- 【题目描述】
-- 表：Customers
-- 
-- +---------------+---------+
-- | Column Name | Type |
-- +---------------+---------+
-- | customer_id | int |
-- | name | varchar |
-- +---------------+---------+
-- customer_id 是该表具有唯一值的列
-- 该表包含所有顾客的信息
-- 
-- 表：Orders
-- 
-- +---------------+---------+
-- | Column Name | Type |
-- +---------------+---------+
-- | order_id | int |
-- | order_date | date |
-- | customer_id | int |
-- | product_id | int |
-- +---------------+---------+
-- order_id 是该表具有唯一值的列
-- 该表包含顾客 customer_id 的订单信息
-- 没有顾客会在一天内订购相同的商品 多于一次
-- 
-- 表：Products
-- 
-- +---------------+---------+
-- | Column Name | Type |
-- +---------------+---------+
-- | product_id | int |
-- | product_name | varchar |
-- | price | int |
-- +---------------+---------+
-- product_id 是该表具有唯一值的列
-- 该表包含了所有商品的信息
-- 
-- 写一个解决方案，找到每一个顾客最经常订购的商品。
-- 
-- 结果表单应该有每一位至少下过一次单的顾客 customer_id , 他最经常订购的商品的 product_id 和 product_name。
-- 
-- 返回结果 没有顺序要求。
-- 
-- 查询结果格式如下例所示。
-- 
-- 示例 1：
-- 
-- 输入：
-- Customers表：
-- +-------------+-------+
-- | customer_id | name |
-- +-------------+-------+
-- | 1 | Alice |
-- | 2 | Bob |
-- | 3 | Tom |
-- | 4 | Jerry |
-- | 5 | John |
-- +-------------+-------+
-- Orders表：
-- +----------+------------+-------------+------------+
-- | order_id | order_date | customer_id | product_id |
-- +----------+------------+-------------+------------+
-- | 1 | 2020-07-31 | 1 | 1 |
-- | 2 | 2020-07-30 | 2 | 2 |
-- | 3 | 2020-08-29 | 3 | 3 |
-- | 4 | 2020-07-29 | 4 | 1 |
-- | 5 | 2020-06-10 | 1 | 2 |
-- | 6 | 2020-08-01 | 2 | 1 |
-- | 7 | 2020-08-01 | 3 | 3 |
-- | 8 | 2020-08-03 | 1 | 2 |
-- | 9 | 2020-08-07 | 2 | 3 |
-- | 10 | 2020-07-15 | 1 | 2 |
-- +----------+------------+-------------+------------+
-- Products表：
-- +------------+--------------+-------+
-- | product_id | product_name | price |
-- +------------+--------------+-------+
-- | 1 | keyboard | 120 |
-- | 2 | mouse | 80 |
-- | 3 | screen | 600 |
-- | 4 | hard disk | 450 |
-- +------------+--------------+-------+
-- 输出：
-- +-------------+------------+--------------+
-- | customer_id | product_id | product_name |
-- +-------------+------------+--------------+
-- | 1 | 2 | mouse |
-- | 2 | 1 | keyboard |
-- | 2 | 2 | mouse |
-- | 2 | 3 | screen |
-- | 3 | 3 | screen |
-- | 4 | 1 | keyboard |
-- +-------------+------------+--------------+
-- 解释：
-- Alice (customer 1) 三次订购鼠标, 一次订购键盘, 所以鼠标是 Alice 最经常订购的商品.
-- Bob (customer 2) 一次订购键盘, 一次订购鼠标, 一次订购显示器, 所以这些都是 Bob 最经常订购的商品.
-- Tom (customer 3) 只两次订购显示器, 所以显示器是 Tom 最经常订购的商品.
-- Jerry (customer 4) 只一次订购键盘, 所以键盘是 Jerry 最经常订购的商品.
-- John (customer 5) 没有订购过商品, 所以我们并没有把 John 包含在结果表中.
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
