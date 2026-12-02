-- ============================================================================
-- 1532. 最近的三笔订单 - 方法一：等值连接 + 窗口函数
-- 【算法思路】
-- 将 Orders 表与 Customers 表按 customer_id 等值连接，获取每笔订单对应的顾客姓名。
-- 使用窗口函数 ROW_NUMBER() 按 customer_id 分区、按 order_date 降序为每个顾客的订单编号 rk。
-- 筛选 rk <= 3 的记录，并按 customer_name 升序、customer_id 升序、order_date 降序输出。
-- 【图示推演】
-- 某顾客 Winston 订单按日期降序编号：
--   2020-07-31 -> rk = 1 (保留)
--   2020-07-10 -> rk = 2 (保留)
--   2020-06-10 -> rk = 3 (保留)
--   2020-05-01 -> rk = 4 (过滤)
-- 【复杂度分析】
-- 时间复杂度：O(N log N)，N 为订单总数，主要开销在窗口分区排序与最终排序。
-- 空间复杂度：O(N)，用于存储 CTE 中间结果与窗口排序缓冲。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            *,
            -- 按顾客分组并按订单日期降序生成排名 rk
            ROW_NUMBER() OVER (
                PARTITION BY customer_id
                ORDER BY order_date DESC
            ) AS rk
        FROM Orders
        JOIN Customers USING (customer_id)
    )
SELECT name AS customer_name, customer_id, order_id, order_date
FROM T
-- 仅保留每位顾客最近的至多 3 笔订单
WHERE rk <= 3
-- 按姓名升序、顾客编号升序、日期降序输出
ORDER BY 1, 2, 4 DESC;
