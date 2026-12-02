-- ============================================================================
-- 1549. 每件商品的最新订单 - 方法一：等值连接 + 窗口函数
-- 
-- 【算法思路】
-- 1. 将 Orders 表与 Products 表按 product_id 进行内连接，获取每笔订单对应的商品名称。
-- 2. 使用窗口函数 RANK() 按 product_id 分区、按 order_date 降序排名，使同一商品最新日期的并列订单均获得 rk = 1。
-- 3. 外层筛选 rk = 1 的记录，并按 product_name、product_id、order_id 升序输出。
-- 
-- 【图示推演】
-- Orders JOIN Products (以商品 keyboard 为例):
-- (keyboard, pid=1, oid=1, 2020-07-31) -> rk = 2
-- (keyboard, pid=1, oid=6, 2020-08-01) -> rk = 1
-- (keyboard, pid=1, oid=7, 2020-08-01) -> rk = 1 (并列最新均保留)
-- WHERE rk = 1 -> 输出 oid=6, 7 并按 (product_name, product_id, order_id) 升序排列
-- 
-- 【复杂度分析】
--  - 时间复杂度：O(n log n)，其中 n 为 Orders 表行数，窗口排序与最终排序占主要开销。
--  - 空间复杂度：O(n)，用于存储连接结果与窗口排序中间表。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            *,
            -- 按商品分区、订单日期降序排名，RANK 可保留同一天并列最新的多笔订单
            RANK() OVER (
                PARTITION BY product_id
                ORDER BY order_date DESC
            ) AS rk
        FROM Orders
        -- 通过 product_id 关联订单表与商品表
        JOIN Products USING (product_id)
    )
SELECT product_name, product_id, order_id, order_date
FROM T
-- 仅保留每件商品日期最新的订单，并按题目要求排序
WHERE rk = 1
ORDER BY 1, 2, 3;
