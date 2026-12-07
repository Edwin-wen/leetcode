-- ============================================================================
-- 1193. 每月交易 I - 方法一：分组聚合
-- 【题目描述】
-- 表：Transactions
-- 
-- +---------------+---------+
-- | Column Name | Type |
-- +---------------+---------+
-- | id | int |
-- | country | varchar |
-- | state | enum |
-- | amount | int |
-- | trans_date | date |
-- +---------------+---------+
-- id 是这个表的主键。
-- 该表包含有关传入事务的信息。
-- state 列类型为 ["approved", "declined"] 之一。
-- 
-- 编写一个 sql 查询来查找每个月和每个国家/地区的事务数及其总金额、已批准的事务数及其总金额。
-- 
-- 以 任意顺序 返回结果表。
-- 
-- 查询结果格式如下所示。
-- 
-- 示例 1:
-- 
-- 输入：
-- Transactions table:
-- +------+---------+----------+--------+------------+
-- | id | country | state | amount | trans_date |
-- +------+---------+----------+--------+------------+
-- | 121 | US | approved | 1000 | 2018-12-18 |
-- | 122 | US | declined | 2000 | 2018-12-19 |
-- | 123 | US | approved | 2000 | 2019-01-01 |
-- | 124 | DE | approved | 2000 | 2019-01-07 |
-- +------+---------+----------+--------+------------+
-- 输出：
-- +----------+---------+-------------+----------------+--------------------+-----------------------+
-- | month | country | trans_count | approved_count | trans_total_amount | approved_total_amount |
-- +----------+---------+-------------+----------------+--------------------+-----------------------+
-- | 2018-12 | US | 2 | 1 | 3000 | 1000 |
-- | 2019-01 | US | 1 | 1 | 2000 | 2000 |
-- | 2019-01 | DE | 1 | 1 | 2000 | 2000 |
-- +----------+---------+-------------+----------------+--------------------+-----------------------+
-- 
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
