-- ============================================================================
-- 2020. 无流量的帐户数 - 方法一：LEFT JOIN + 日期过滤
-- 
-- 【算法思路】
-- 将 Subscriptions 表按 account_id 左连接 Streams 表，以保留所有订阅记录（包括无任何观看记录的账户）。
-- 筛选订阅区间覆盖 2021 年（YEAR(start_date) <= 2021 且 YEAR(end_date) >= 2021）且在 2021 年无有效观看（观看年份非 2021 或观看日期晚于订阅结束日）的记录并计数。
-- 
-- 【图示推演】
--   Subscriptions (2021 有效订阅)  LEFT JOIN  Streams (观看记录)
--   条件 1：YEAR(start_date) <= 2021 AND YEAR(end_date) >= 2021
--   条件 2：YEAR(stream_date) != 2021 OR stream_date > end_date
--   聚合：COUNT(sub.account_id) ==> accounts_count
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n + m)，其中 n、m 分别为两表行数（哈希连接）。
-- 空间复杂度：O(n + m)。
-- ============================================================================

# Write your MySQL query statement below
SELECT COUNT(sub.account_id) AS accounts_count
FROM Subscriptions AS sub
-- 按 account_id 左连接观看表以关联各账户的会话日期
LEFT JOIN Streams USING (account_id)
WHERE
    YEAR(start_date) <= 2021
    -- 筛选订阅期覆盖 2021 年且同年无有效观看记录的账户
    AND YEAR(end_date) >= 2021
    AND (YEAR(stream_date) != 2021 OR stream_date > end_date);
