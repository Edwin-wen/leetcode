-- ============================================================================
-- 1336. 每次访问的交易次数 - 方法一：递归 CTE + 左连接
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
