-- ============================================================================
-- 2228. 7 天内两次购买的用户 - 方法一：窗口函数 LAG
-- 【算法思路】
-- 若某用户存在任意两次购买间隔不超过 7 天，则按购买日期排序后，其相邻两次购买的间隔也必然不超过 7 天。
-- 使用窗口函数 LAG(purchase_date, 1) 按 user_id 分区、按 purchase_date 升序获取上一笔购买日期，并用 DATEDIFF 计算间隔天数 d。
-- 最后筛选 d <= 7 的记录，对 user_id 去重并按 user_id 升序输出。
-- 【图示推演】
-- 以用户 2 的购买记录为例（排序后）：
--   2022-03-13 -> 上一笔 NULL -> d = NULL
--   2022-03-20 -> 上一笔 2022-03-13 -> d = 7 (<= 7，满足)
--   2022-06-08 -> 上一笔 2022-03-20 -> d = 80 (> 7)
-- 筛选 d <= 7 并去重排序，输出 user_id = 2。
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，其中 n 为 Purchases 表行数，主要开销在窗口分区排序。
-- 空间复杂度：O(n)，用于存储 CTE 中间结果。
-- ============================================================================

# Write your MySQL query statement below
WITH
    t AS (
        SELECT
            user_id,
            -- 计算当前购买日期与同一用户上一笔购买日期的天数差
            DATEDIFF(
                purchase_date,
                -- 按 user_id 分区、按购买日期升序取上一笔购买日期
                LAG(purchase_date, 1) OVER (
                    PARTITION BY user_id
                    ORDER BY purchase_date
                )
            ) AS d
        FROM Purchases
    )
-- 筛选间隔不超过 7 天的用户并去重按 user_id 升序输出
SELECT DISTINCT user_id
FROM t
WHERE d <= 7
ORDER BY user_id;
