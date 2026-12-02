-- ============================================================================
-- 1205. 每月交易 II - 方法一：UNION 合并事件表 + 条件聚合
-- 【算法思路】
-- 1. 退单需按退单日期（Chargebacks.trans_date）而非原交易日期统计，先将 Chargebacks 关联 Transactions 构造成状态为 'chargeback' 的同构行，与 Transactions 用 UNION 合并为统一事件表 T。
-- 2. 按 (month, country) 分组，分别用条件 SUM 统计 approved 与 chargeback 的笔数和金额，并用 HAVING 过滤掉金额全为 0 的分组。
-- 【图示推演】
-- Transactions: (101, US, approved, 1000, 2019-05-18)
-- Chargebacks JOIN: (101, US, chargeback, 1000, 2019-06-30)
-- UNION 后按 (YYYY-MM, country) 分组聚合 -> 2019-05 计入批准，2019-06 计入退单
-- 【复杂度分析】
-- 时间复杂度：O((n + m) log(n + m))；空间复杂度：O(n + m)。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT * FROM Transactions
        UNION
        -- 将退单记录转为与交易同构的事件行，日期取退单发生日
        SELECT id, country, 'chargeback', amount, c.trans_date
        FROM Transactions AS t
        JOIN Chargebacks AS c ON t.id = c.trans_id
    )
SELECT
    DATE_FORMAT(trans_date, '%Y-%m') AS month,
    country,
    -- 按月和国家条件聚合已批准交易与退单的笔数和金额
    SUM(state = 'approved') AS approved_count,
    SUM(IF(state = 'approved', amount, 0)) AS approved_amount,
    SUM(state = 'chargeback') AS chargeback_count,
    SUM(IF(state = 'chargeback', amount, 0)) AS chargeback_amount
FROM T
GROUP BY 1, 2
-- 过滤掉已批准金额和退单金额均为 0 的分组
HAVING approved_amount OR chargeback_amount;
