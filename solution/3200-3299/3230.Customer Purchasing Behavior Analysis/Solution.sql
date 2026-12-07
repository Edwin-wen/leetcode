-- ============================================================================
-- 3230. 客户购买行为分析 - 方法一：分组 + 窗口函数 + 连接
-- 【算法思路】
-- 先将 Transactions 与 Products 按 product_id 连接得到明细 CTE 表 T，再按客户与商品类别分组统计购买次数与最近交易日期得到表 P。
-- 使用窗口函数 RANK() 按客户分区、按购买次数降序与最近交易日期降序排名得到表 R，筛选 rk = 1 即为每个客户的最常购买类别，最后与 T 连接聚合总金额、交易数、唯一类别数与忠诚度分数。
-- 【图示推演】
-- Transactions JOIN Products -> T(customer_id, category, amount, date)
-- GROUP BY (customer_id, category) -> P(cnt, max_date)
-- RANK() OVER (PARTITION BY customer_id ORDER BY cnt DESC, max_date DESC) -> R(rk)
-- T JOIN R(rk=1) GROUP BY customer_id -> 输出指标并按 loyalty_score 降序、customer_id 升序
-- 【复杂度分析】
-- 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为交易记录条数。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT *
        FROM Transactions
        -- 连接交易表与商品表，补全每笔交易的商品类别信息
        JOIN Products USING (product_id)
    ),
    P AS (
        SELECT
            customer_id,
            category,
            COUNT(1) cnt,
            MAX(transaction_date) max_date
        FROM T
        -- 按客户和商品类别分组，统计购买次数及最近交易日期
        GROUP BY 1, 2
    ),
    R AS (
        SELECT
            customer_id,
            category,
            -- 使用窗口函数按购买次数降序、最近日期降序对类别排名
            RANK() OVER (
                PARTITION BY customer_id
                ORDER BY cnt DESC, max_date DESC
            ) rk
        FROM P
    )
SELECT
    t.customer_id,
    ROUND(SUM(amount), 2) total_amount,
    COUNT(1) transaction_count,
    COUNT(DISTINCT t.category) unique_categories,
    ROUND(AVG(amount), 2) avg_transaction_amount,
    r.category top_category,
    ROUND(COUNT(1) * 10 + SUM(amount) / 100, 2) loyalty_score
FROM T t
-- 关联排名第一的最常购买类别，汇总每位客户的各项消费指标
JOIN R r ON t.customer_id = r.customer_id AND r.rk = 1
GROUP BY 1
ORDER BY 7 DESC, 1;
