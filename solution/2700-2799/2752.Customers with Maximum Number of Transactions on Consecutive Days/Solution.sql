-- ============================================================================
-- 2752. 在连续天数上进行了最多交易次数的顾客 - 方法一：窗口函数分组（日期减行号）
-- 【算法思路】
-- 1. 在每个顾客分区内按 transaction_date 升序分配行号 ROW_NUMBER()。
-- 2. 对连续的日期而言，transaction_date 减去行号天数得到的基准日期完全相同，由此将连续交易段映射为同一分组键。
-- 3. 按 (customer_id, 基准日期) 分组统计连续天数 cnt，筛选出 cnt 等于全局最大值的顾客并按 customer_id 升序返回。
-- 【图示推演】
-- 顾客 101 交易日期: 05-01(rn=1), 05-02(rn=2), 05-03(rn=3), 05-05(rn=4)
-- 日期减行号:        04-30,       04-30,       04-30,       05-01
-- 分组计数:          (101, 04-30) -> cnt=3; (101, 05-01) -> cnt=1
-- 筛选 cnt = MAX(cnt) 的 customer_id 并升序输出
-- 【复杂度分析】
-- 时间复杂度：O(N log N)；空间复杂度：O(N)，其中 N 为交易记录总数。
-- ============================================================================

# Write your MySQL query statement below
WITH
    s AS (
        SELECT
            customer_id,
            -- 用交易日期减去分区内行号天数，连续日期会得到相同的基准日期
            DATE_SUB(
                transaction_date,
                INTERVAL ROW_NUMBER() OVER (
                    PARTITION BY customer_id
                    ORDER BY transaction_date
                ) DAY
            ) AS transaction_date
        FROM Transactions
    ),
    t AS (
        -- 按顾客与基准日期分组，统计每段连续交易的天数
        SELECT customer_id, transaction_date, COUNT(1) AS cnt
        FROM s
        GROUP BY 1, 2
    )
SELECT customer_id
FROM t
-- 筛选出连续交易天数等于全局最大值的顾客
WHERE cnt = (SELECT MAX(cnt) FROM t)
ORDER BY customer_id;
