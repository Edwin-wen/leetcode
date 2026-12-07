-- ============================================================================
-- 2986. 找到第三笔交易 - 方法一：窗口函数（RANK + LAG）
-- 【算法思路】
-- 对每位用户按交易时间升序排序，利用窗口函数 RANK() 计算交易次序 rk，同时用 LAG(spend, 1) 和 LAG(spend, 2) 分别获取前两笔交易的花费。
-- 构造布尔标记 st 判断当前花费是否同时严格大于前两笔交易花费，最终在外层查询中筛选 rk = 3 且 st = 1 的记录，并按 user_id 升序返回。
-- 【图示推演】
-- 用户 1 按 transaction_date 排序后的交易序列：
--   rk=1: 2023-11-02  spend=7.44   lag1=NULL  lag2=NULL  -> st=NULL
--   rk=2: 2023-11-12  spend=49.78  lag1=7.44  lag2=NULL  -> st=NULL
--   rk=3: 2023-11-18  spend=65.56  lag1=49.78 lag2=7.44  -> 65.56>49.78 且 65.56>7.44 => st=1 (命中)
--   rk=4: 2023-11-30  spend=96.00  lag1=65.56 lag2=49.78 -> rk!=3 (过滤)
-- 【复杂度分析】
-- 时间复杂度 O(n log n)，窗口函数按 user_id 分区并对 transaction_date 排序；空间复杂度 O(n)。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            *,
            -- 按用户分区、交易时间升序计算每笔交易的排名 rk
            RANK() OVER (
                PARTITION BY user_id
                ORDER BY transaction_date
            ) AS rk,
            -- 判断当前花费是否严格大于前一笔与前两笔交易的花费
            spend > (
                LAG(spend) OVER (
                    PARTITION BY user_id
                    ORDER BY transaction_date
                )
            )
            AND spend > (
                LAG(spend, 2) OVER (
                    PARTITION BY user_id
                    ORDER BY transaction_date
                )
            ) AS st
        FROM Transactions
    )
SELECT user_id, spend AS third_transaction_spend, transaction_date AS third_transaction_date
FROM T
-- 仅保留排名第 3 且花费高于前两笔的交易记录
WHERE rk = 3 AND st = 1;
