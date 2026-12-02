-- ============================================================================
-- 1843. 可疑银行账户 - 方法一：窗口函数按月标记 + 自连接判断连续月份
-- 
-- 【算法思路】
-- 1. 筛选 type = 'Creditor' 的存入记录，与 Accounts 表左连接获取 max_income。
-- 2. 使用窗口函数 SUM(amount) OVER (PARTITION BY account_id, 月份) 计算每户每月总收入，并与 max_income 比较生成超限标记 marked。
-- 3. 对 CTE 结果自连接，要求同一账户、两记录月份恰好相差 1 个月（TIMESTAMPDIFF = 1）且两月均超限（marked = 1），去重并按交易顺序输出。
-- 
-- 【图示推演】
-- 以账户 3 (max_income=21000) 为例：
--   2021-06 总收入 = 104700 > 21000 -> marked = 1
--   2021-07 总收入 = 104700 > 21000 -> marked = 1
--   自连接：s1(2021-06) 与 s2(2021-07) 相差 1 月且均 marked=1 -> 命中账户 3
-- 
-- 【复杂度分析】
--  - 时间复杂度：O(N log N)，窗口函数分区排序及自连接开销。
--  - 空间复杂度：O(N)，CTE 存储过滤后的贷方月度标记结果。
-- ============================================================================

# Write your MySQL query statement below
WITH
    S AS (
        SELECT DISTINCT
            t.account_id,
            DATE_FORMAT(day, '%Y-%m-01') AS day,
            transaction_id AS tx,
            -- 按账户和月份开窗求和，判断是否超过 max_income
            SUM(amount) OVER (
                PARTITION BY account_id, DATE_FORMAT(day, '%Y-%m-01')
            ) > max_income AS marked
        FROM Transactions AS t
        LEFT JOIN Accounts AS a ON t.account_id = a.account_id
        -- 仅统计存入资金（Creditor）的交易
        WHERE type = 'Creditor'
    )
SELECT DISTINCT s1.account_id
FROM S AS s1
-- 自连接匹配同一账户且月份恰好相差 1 个月的记录
LEFT JOIN S AS s2 ON s1.account_id = s2.account_id AND TIMESTAMPDIFF(Month, s1.day, s2.day) = 1
-- 要求连续两个月均超过最大收入上限
WHERE s1.marked = 1 AND s2.marked = 1
ORDER BY s1.tx;
