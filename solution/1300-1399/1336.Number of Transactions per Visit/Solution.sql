-- ============================================================================
-- 1336. 每次访问的交易次数 - 方法一：递归 CTE + 左连接
-- 【题目描述】
-- 表: Visits
-- 
-- +---------------+---------+
-- | Column Name | Type |
-- +---------------+---------+
-- | user_id | int |
-- | visit_date | date |
-- +---------------+---------+
-- (user_id, visit_date) 是该表的主键(具有唯一值的列的组合)
-- 该表的每行表示 user_id 在 visit_date 访问了银行
-- 
-- 表: Transactions
-- 
-- +------------------+---------+
-- | Column Name | Type |
-- +------------------+---------+
-- | user_id | int |
-- | transaction_date | date |
-- | amount | int |
-- +------------------+---------+
-- 该表可能有重复行
-- 该表的每一行表示 user_id 在 transaction_date 完成了一笔 amount 数额的交易
-- 可以保证用户 (user) 在 transaction_date 访问了银行 (也就是说 Visits 表包含 (user_id, transaction_date) 行)
-- 
-- 银行想要得到银行客户在一次访问时的交易次数和相应的在一次访问时该交易次数的客户数量的图表
-- 
-- 编写解决方案找出多少客户访问了银行但没有进行任何交易，多少客户访问了银行进行了一次交易等等
-- 
-- 结果包含两列：
-- 
--  - transactions_count： 客户在一次访问中的交易次数
-- 
--  - visits_count： 在 transactions_count 交易次数下相应的一次访问时的客户数量
-- 
-- transactions_count 的值从 0 到所有用户一次访问中的 max(transactions_count)
-- 
-- 结果按 transactions_count 排序
-- 
-- 下面是返回结果格式的例子：
-- 
-- 示例 1：
-- 
-- [图示见题面]
-- 
-- 输入：
-- Visits 表:
-- +---------+------------+
-- | user_id | visit_date |
-- +---------+------------+
-- | 1 | 2020-01-01 |
-- | 2 | 2020-01-02 |
-- | 12 | 2020-01-01 |
-- | 19 | 2020-01-03 |
-- | 1 | 2020-01-02 |
-- | 2 | 2020-01-03 |
-- | 1 | 2020-01-04 |
-- | 7 | 2020-01-11 |
-- | 9 | 2020-01-25 |
-- | 8 | 2020-01-28 |
-- +---------+------------+
-- Transactions 表:
-- +---------+------------------+--------+
-- | user_id | transaction_date | amount |
-- +---------+------------------+--------+
-- | 1 | 2020-01-02 | 120 |
-- | 2 | 2020-01-03 | 22 |
-- | 7 | 2020-01-11 | 232 |
-- | 1 | 2020-01-04 | 7 |
-- | 9 | 2020-01-25 | 33 |
-- | 9 | 2020-01-25 | 66 |
-- | 8 | 2020-01-28 | 1 |
-- | 9 | 2020-01-25 | 99 |
-- +---------+------------------+--------+
-- 输出：
-- +--------------------+--------------+
-- | transactions_count | visits_count |
-- +--------------------+--------------+
-- | 0 | 4 |
-- | 1 | 5 |
-- | 2 | 0 |
-- | 3 | 1 |
-- +--------------------+--------------+
-- 解释：为这个例子绘制的图表如上所示
-- * 对于 transactions_count = 0, visits 中 (1, "2020-01-01"), (2, "2020-01-02"), (12, "2020-01-01") 和 (19, "2020-01-03") 没有进行交易，所以 visits_count = 4 。
-- * 对于 transactions_count = 1, visits 中 (2, "2020-01-03"), (7, "2020-01-11"), (8, "2020-01-28"), (1, "2020-01-02") 和 (1, "2020-01-04") 进行了一次交易，所以 visits_count = 5 。
-- * 对于 transactions_count = 2, 没有客户访问银行进行了两次交易，所以 visits_count = 0 。
-- * 对于 transactions_count = 3, visits 中 (9, "2020-01-25") 进行了三次交易，所以 visits_count = 1 。
-- * 对于 transactions_count >= 4, 没有客户访问银行进行了超过3次交易，所以我们停止在 transactions_count = 3 。
-- 
-- 【算法思路】
-- 由于结果必须包含从 0 到单次访问最大交易次数之间的每一个整数（即使对应访问次数为 0），先用递归 CTE S 生成 0..max_cnt 的连续整数序列。
-- 再用 CTE T 将 Visits 左连接按 (user_id, transaction_date) 聚合的交易次数（无交易记为 0），最后将 S 左连接 T 并按交易次数分组统计访问数。
-- 【图示推演】
-- 假设单次访问最大交易次数为 3 -> 递归 CTE S 生成: [0, 1, 2, 3]
-- CTE T 统计每次访问的交易数: (u1,d1)->0, (u2,d2)->1, (u3,d3)->3
-- S LEFT JOIN T ON s.n = t.cnt 并 GROUP BY n:
-- 0->1, 1->1, 2->0(保留缺省档), 3->1
-- 【复杂度分析】
-- 时间复杂度：O(V + E + M)，V 为访问行数，E 为交易行数，M 为最大单次交易次数。
-- 空间复杂度：O(V + M)，用于存储临时 CTE 与分组结果。
-- ============================================================================

# Write your MySQL query statement below
-- 递归 CTE 生成从 0 到单次访问最大交易次数的连续整数序列
WITH RECURSIVE
    S AS (
        SELECT 0 AS n
        UNION
        SELECT n + 1
        FROM S
        WHERE
            n < (
                SELECT MAX(cnt)
                FROM (
                    SELECT COUNT(1) AS cnt
                    FROM Transactions
                    GROUP BY user_id, transaction_date
                ) AS t
            )
    ),
    T AS (
        -- 统计每次银行访问对应的交易次数，无交易时用 0 填充
        SELECT v.user_id, visit_date, IFNULL(cnt, 0) AS cnt
        FROM Visits AS v
        LEFT JOIN (
            SELECT user_id, transaction_date, COUNT(1) AS cnt
            FROM Transactions
            GROUP BY 1, 2
        ) AS t
            ON v.user_id = t.user_id AND v.visit_date = t.transaction_date
    )
SELECT n AS transactions_count, COUNT(user_id) AS visits_count
-- 以完整次数序列为左表左连接并分组统计各档访问人数
FROM S AS s
LEFT JOIN T AS t ON s.n = t.cnt
GROUP BY n
ORDER BY n;
