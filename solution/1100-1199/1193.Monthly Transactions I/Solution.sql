-- ============================================================================
-- 1193. 每月交易 I - 方法一：分组聚合
-- 【算法思路】
-- 1. 使用 DATE_FORMAT(trans_date, '%Y-%m') 提取交易的年-月，与 country 一起作为 GROUP BY 分组键。
-- 2. 在每个分组内，用 COUNT(1) 与 SUM(amount) 统计总交易笔数与总金额，用条件聚合 SUM(state = 'approved') 与 SUM(IF(state = 'approved', amount, 0)) 统计已批准交易的笔数与金额。
-- 【图示推演】
-- Transactions: (2018-12, US, approved, 1000), (2018-12, US, declined, 2000)
-- 按 (month, country) 分组 -> (2018-12, US) 组内共 2 行
-- 聚合结果: trans_count=2, approved_count=1, trans_total_amount=3000, approved_total_amount=1000
-- 【复杂度分析】
-- 时间复杂度：O(n log n) 或 O(n)（取决于分组实现）；空间复杂度：O(k)，k 为月份与国家的组合数。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    -- 将交易日期格式化为 YYYY-MM 作为月份维度
    DATE_FORMAT(trans_date, '%Y-%m') AS month,
    country,
    COUNT(1) AS trans_count,
    -- 利用布尔表达式求和统计已批准交易笔数
    SUM(state = 'approved') AS approved_count,
    SUM(amount) AS trans_total_amount,
    -- 条件求和统计已批准交易的总金额
    SUM(IF(state = 'approved', amount, 0)) AS approved_total_amount
FROM Transactions
GROUP BY 1, 2;
