-- ============================================================================
-- 1393. 股票的资本损益 - 方法一：GROUP BY + SUM(IF())
-- 【算法思路】
-- 由于题目保证每支股票的买入与卖出操作成对出现，总资本损益等于所有卖出价格之和减去所有买入价格之和。
-- 按 stock_name 分组后，利用 IF(operation = 'Buy', -price, price) 将买入映射为负值、卖出映射为正值，再通过 SUM 一次聚合即可得到每支股票的净损益。
-- 【图示推演】
-- 以股票 Leetcode 的操作序列为例：
-- Day 1: Buy  1000 -> -1000
-- Day 5: Sell 9000 -> +9000
-- GROUP BY stock_name 后 SUM = -1000 + 9000 = +8000
-- 【复杂度分析】
-- 时间复杂度：O(n)，单次扫描表并分组聚合；空间复杂度：O(k)，k 为不同股票数量。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    stock_name,
    -- 买入记为负价格、卖出记为正价格，求和即得资本损益
    SUM(IF(operation = 'Buy', -price, price)) AS capital_gain_loss
FROM Stocks
-- 按第 1 列 stock_name 分组聚合
GROUP BY 1;
