-- ============================================================================
-- 2474. 购买量严格增加的客户 - 方法一：窗口函数 RANK 差值法
-- 【算法思路】
-- 先按 customer_id 和年份 YEAR(order_date) 分组，计算每位客户每年的总购买额 SUM(price)。
-- 利用窗口函数 RANK() OVER (PARTITION BY customer_id ORDER BY SUM(price)) 对同一客户各年的消费总额升序排名。
-- 若客户从首年到末年连续每年消费额严格递增（无缺年且无持平/下降），则每年份与对应排名的差值 YEAR(order_date) - RANK() 必为同一常数，最终按 customer_id 分组筛选 COUNT(DISTINCT rk) = 1 即可。
-- 【图示推演】
-- 客户 1: (2019, 2300, rk=1) -> 2019-1=2018
--         (2020, 3000, rk=2) -> 2020-2=2018
--         (2021, 3100, rk=3) -> 2021-3=2018 -> 不同差值数=1 (保留)
-- 若某年缺失(如缺 2020)或金额下降/持平，年份与排名差值会出现多个不同值 -> 过滤。
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，其中 n 为订单表行数，分组聚合与窗口排序耗时 O(n log n)。
-- 空间复杂度：O(n)，子查询与窗口排序需要 O(n) 临时空间。
-- ============================================================================

# Write your MySQL query statement below
SELECT customer_id
FROM (
    SELECT
        customer_id,
        YEAR(order_date),
        SUM(price) AS total,
        -- 计算年份与按年消费额升序排名的差值，严格递增且无缺年时差值恒定
        YEAR(order_date) - RANK() OVER (
            PARTITION BY customer_id
            ORDER BY SUM(price)
        ) AS rk
    FROM Orders
    -- 按客户与年份聚合，统计每年总购买额
    GROUP BY customer_id, YEAR(order_date)
) AS t
GROUP BY customer_id
-- 仅当所有年份对应的差值完全相同时保留该客户
HAVING COUNT(DISTINCT rk) = 1;
