-- ============================================================================
-- 3230. 客户购买行为分析 - 方法一：分组 + 窗口函数 + 连接
-- 【题目描述】
-- 表：Transactions
-- 
-- +------------------+---------+
-- | Column Name | Type |
-- +------------------+---------+
-- | transaction_id | int |
-- | customer_id | int |
-- | product_id | int |
-- | transaction_date | date |
-- | amount | decimal |
-- +------------------+---------+
-- transaction_id 是这张表的唯一标识符。
-- 这张表的每一行包含一次交易的信息，包括客户 ID，产品 ID，日期和总花费。
-- 
-- 表：Products
-- 
-- +-------------+---------+
-- | Column Name | Type |
-- +-------------+---------+
-- | product_id | int |
-- | category | varchar |
-- | price | decimal |
-- +-------------+---------+
-- product_id 是这张表的唯一标识符。
-- 这张表的每一行包含一个产品的信息，包括它的分类和价格。
-- 
-- 编写一个解决方案来分析用户购买行为。对于 每个消费者，计算：
-- 
--  - 总消费额
-- 
--  - 交易数量
-- 
--  - 购买的 不同 产品类别的数量。
-- 
--  - 平均消费金额。
-- 
--  - 最常购买 的产品类别（如果相同，选择最近交易的那个）
-- 
--  - 忠诚度分数 定义为：(交易数量 * 10) + (总消费 / 100)。
-- 
-- 将 total_amount， avg_transaction_amount 和 loyalty_score 舍入到 2 位小数。
-- 
-- 返回结果表以 loyalty_score 降序 排序，然后以 customer_id 升序 排序。
-- 
-- 查询结果格式如下所示。
-- 
-- 示例：
-- 
-- 输入：
-- 
-- Transactions 表：
-- 
-- +----------------+-------------+------------+------------------+--------+
-- | transaction_id | customer_id | product_id | transaction_date | amount |
-- +----------------+-------------+------------+------------------+--------+
-- | 1 | 101 | 1 | 2023-01-01 | 100.00 |
-- | 2 | 101 | 2 | 2023-01-15 | 150.00 |
-- | 3 | 102 | 1 | 2023-01-01 | 100.00 |
-- | 4 | 102 | 3 | 2023-01-22 | 200.00 |
-- | 5 | 101 | 3 | 2023-02-10 | 200.00 |
-- +----------------+-------------+------------+------------------+--------+
-- 
-- Products 表：
-- 
-- +------------+----------+--------+
-- | product_id | category | price |
-- +------------+----------+--------+
-- | 1 | A | 100.00 |
-- | 2 | B | 150.00 |
-- | 3 | C | 200.00 |
-- +------------+----------+--------+
-- 
-- 输出：
-- 
-- +-------------+--------------+-------------------+-------------------+------------------------+--------------+---------------+
-- | customer_id | total_amount | transaction_count | unique_categories | avg_transaction_amount | top_category | loyalty_score |
-- +-------------+--------------+-------------------+-------------------+------------------------+--------------+---------------+
-- | 101 | 450.00 | 3 | 3 | 150.00 | C | 34.50 |
-- | 102 | 300.00 | 2 | 2 | 150.00 | C | 23.00 |
-- +-------------+--------------+-------------------+-------------------+------------------------+--------------+---------------+
-- 
-- 解释：
-- 
--  - 对于消费者 101：
-- 
--  - 总消费额：100.00 + 150.00 + 200.00 = 450.00
-- 
--  - 交易次数：3
-- 
--  - 不同分类：A, B, C （3 个分类）
-- 
--  - 平均交易金额：450.00 / 3 = 150.00
-- 
--  - 最高分类：C （消费者 101 在分类 A，B，C 分别进行了一次交易。因为所有分类的数量都一样，我们选择最近的那次交易，即在 2023-02-10 的分类 C）
-- 
--  - 忠诚度分数：(3 * 10) + (450.00 / 100) = 34.50
-- 
--  - 对于消费者 102：
-- 
--  - 总消费额：100.00 + 200.00 = 300.00
-- 
--  - 交易次数：2
-- 
--  - 不同分类：A, C（2 个分类）
-- 
--  - 平均交易金额：300.00 / 2 = 150.00
-- 
--  - 最高分类：C （消费者 102 在分类 A 和 C 分别进行了一次交易。因为所有分类的数量都一样，我们选择最近的那次交易，即在 2023-01-22 的分类 C）
-- 
--  - 忠诚度分数：(2 * 10) + (300.00 / 100) = 23.00
-- 
-- 注意：输出表以 loyalty_score 降序排序，然后以 customer_id 升序排序。
-- 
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
