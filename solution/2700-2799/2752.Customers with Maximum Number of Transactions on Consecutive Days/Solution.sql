-- ============================================================================
-- 2752. 在连续天数上进行了最多交易次数的顾客 - 方法一：窗口函数分组（日期减行号）
-- 【题目描述】
-- 表： Transactions
-- 
-- +------------------+------+
-- | 列名 | 类型 |
-- +------------------+------+
-- | transaction_id | int |
-- | customer_id | int |
-- | transaction_date | date |
-- | amount | int |
-- +------------------+------+
-- transaction_id 是这个表的具有唯一值的列。
-- 每行包含有关交易的信息，包括唯一的（customer_id，transaction_date）以及相应的 customer_id 和 amount。
-- 
-- 编写一个解决方案，找到连续天数上进行了最多交易的所有 customer_id 。
-- 
-- 返回所有具有最大连续交易次数的 customer_id 。结果表按 customer_id 的 升序 排序。
-- 
-- 结果的格式如下所示。
-- 
-- 示例 1：
-- 
-- 输入：
-- Transactions 表:
-- +----------------+-------------+------------------+--------+
-- | transaction_id | customer_id | transaction_date | amount |
-- +----------------+-------------+------------------+--------+
-- | 1 | 101 | 2023-05-01 | 100 |
-- | 2 | 101 | 2023-05-02 | 150 |
-- | 3 | 101 | 2023-05-03 | 200 |
-- | 4 | 102 | 2023-05-01 | 50 |
-- | 5 | 102 | 2023-05-03 | 100 |
-- | 6 | 102 | 2023-05-04 | 200 |
-- | 7 | 105 | 2023-05-01 | 100 |
-- | 8 | 105 | 2023-05-02 | 150 |
-- | 9 | 105 | 2023-05-03 | 200 |
-- +----------------+-------------+------------------+--------+
-- 输出：
-- +-------------+
-- | customer_id |
-- +-------------+
-- | 101 |
-- | 105 |
-- +-------------+
-- 解释：
--  - customer_id 为 101 共有 3 次交易，且全部是连续的。
--  - customer_id 为 102 共有 3 次交易，但只有其中 2 次是连续的。
--  - customer_id 为 105 共有 3 次交易，且全部是连续的。
-- 总的来说，最大连续交易次数为 3，由 customer_id 为 101 和 105 的完成。customer_id 按升序排序。
-- 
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
