-- ============================================================================
-- 1831. 每天的最大交易 - 方法一：窗口函数 RANK
-- 
-- 【算法思路】
-- 字段 day 为 datetime 类型，需使用 DATE(day) 提取日历日期作为分区键。
-- 在每个日期分区内按交易金额 amount 降序使用 RANK() 排名（允许并列第一），
-- 最后筛选出 rk = 1 的记录并按 transaction_id 升序输出。
-- 
-- 【图示推演】
-- Transactions: (1, 2021-04-29, 58), (6, 2021-04-29, 58), (5, 2021-04-28, 40), (9, 2021-04-28, 21)
-- 按 DATE(day) 分区降序 RANK:
--   2021-04-28 -> id=5 (rk=1), id=9 (rk=2)
--   2021-04-29 -> id=1 (rk=1), id=6 (rk=1)
-- 筛选 rk=1 并升序输出: 1, 5, 6。
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，窗口函数排序决定复杂度。
-- 空间复杂度：O(n)，存储中间 CTE 表。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            transaction_id,
            -- 按日历日期分区并对交易金额降序排名（并列最大均得 rk = 1）
            RANK() OVER (
                PARTITION BY DATE(day)
                ORDER BY amount DESC
            ) AS rk
        FROM Transactions
    )
SELECT transaction_id
FROM T
-- 保留每天金额最大的交易并按 transaction_id 升序排列
WHERE rk = 1
ORDER BY 1;
