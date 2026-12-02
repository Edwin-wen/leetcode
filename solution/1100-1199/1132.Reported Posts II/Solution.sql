-- ============================================================================
-- 1132. 报告的记录 II - 方法一：CTE 分组统计日均移除占比
-- 
-- 【算法思路】
-- 题目要求统计「被举报为 spam 的帖子中，被移除帖子的每日平均占比」。由于 Actions 表同一天对同一帖子可能有多条记录，统计分子分母时均须按 post_id 去重。
-- 先在 CTE T 中过滤 extra = 「spam」，按 action_date 分组并左连接 Removals 表；用 COUNT(DISTINCT t2.post_id) / COUNT(DISTINCT t1.post_id) * 100 计算每天的移除百分比。
-- 外层查询对每日百分比求 AVG 并使用 ROUND(..., 2) 保留两位小数。
-- 
-- 【图示推演】
-- Actions(spam): 07-04 举报 post {2}；07-02 举报 post {4}；07-03 举报 post {2}
-- Removals: {2, 3} -> 左连接后:
--   07-04: 去重移除数=1 / 去重举报数=1 -> 100.00%
--   07-02: 去重移除数=0 / 去重举报数=1 ->   0.00%
--   07-03: 去重移除数=1 / 去重举报数=1 -> 100.00% (若有重复日会合并去重)
-- 外层 AVG 汇总后四舍五入得每日平均占比
-- 
-- 【复杂度分析】
--  - 时间复杂度：O(N + M)，其中 N、M 分别为 Actions 与 Removals 表行数，主要开销在连接与按日期分组聚合。
--  - 空间复杂度：O(N)，用于存储分组去重哈希表与 CTE 临时结果集。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        -- 分子分母均使用 DISTINCT post_id 去重，分别统计每日被移除的垃圾帖数与总垃圾举报帖数
        SELECT COUNT(DISTINCT t2.post_id) / COUNT(DISTINCT t1.post_id) * 100 AS percent
        FROM Actions AS t1
        -- 左连接 Removals 表以保留未被移除的举报日期记录（避免分母丢失）
        LEFT JOIN Removals AS t2 ON t1.post_id = t2.post_id
        WHERE extra = 'spam'
        GROUP BY action_date
    )
-- 对各日期计算出的百分比求平均值并四舍五入保留 2 位小数
SELECT ROUND(AVG(percent), 2) AS average_daily_percent
FROM T;
