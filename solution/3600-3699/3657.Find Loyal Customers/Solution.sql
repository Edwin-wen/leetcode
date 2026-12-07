-- ============================================================================
-- 3657. 寻找忠实客户 - 方法一：分组聚合
-- 【算法思路】
-- 按 customer_id 分组聚合，一次统计每位客户的总交易笔数、退款交易笔数以及最早和最晚交易日期。
-- 在 HAVING 中筛选满足总交易笔数 >= 3、退款率（退款数 / 总笔数）< 0.2 且活跃跨度（最晚日期减最早日期）>= 30 天的客户，最后按 customer_id 升序输出。
-- 【图示推演】
-- customer_transactions 按 customer_id 分组：
--   统计：COUNT(1) 总笔数、SUM(type='refund') 退款数、DATEDIFF(MAX, MIN) 活跃天数
--   过滤：总笔数>=3 且 退款数/总笔数<0.2 且 活跃天数>=30 -> ORDER BY customer_id
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，主要由分组聚合与排序决定；空间复杂度：O(n)。
-- ============================================================================

# Write your MySQL query statement below
SELECT customer_id
FROM customer_transactions
GROUP BY 1
HAVING
    COUNT(1) >= 3
    -- 筛选退款交易占比严格小于 20% 的客户
    AND SUM(transaction_type = 'refund') / COUNT(1) < 0.2
    -- 筛选最早与最晚交易日期跨度不少于 30 天的客户
    AND DATEDIFF(MAX(transaction_date), MIN(transaction_date)) >= 30
ORDER BY 1;
