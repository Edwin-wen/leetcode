-- ============================================================================
-- 1113. 报告的记录 - 方法一：分组去重统计
-- 【算法思路】
-- 题目假设今天为 2019-07-05，故昨日日期为 2019-07-04；先用 WHERE 过滤出 action_date = '2019-07-04' 且 action = 'report' 的举报记录。
-- 由于表中可能存在同一帖子被多次举报的重复行，按举报原因 extra 分组后，使用 COUNT(DISTINCT post_id) 统计每种原因对应的不同帖子数。
-- 【图示推演】
-- Actions 过滤 action_date='2019-07-04' AND action='report':
--   (post_id=4, extra='spam'), (post_id=4, extra='spam'), (post_id=2, extra='racism')
-- 按 extra 分组并 COUNT(DISTINCT post_id):
--   spam   -> 1 (去重 post_id=4)
--   racism -> 1
-- 【复杂度分析】
-- 时间复杂度：O(n)，其中 n 为 Actions 表行数（扫描并哈希分组去重）。
-- 空间复杂度：O(k)，k 为不同举报原因与帖子组合数。
-- ============================================================================

# Write your MySQL query statement below
-- 对每个举报原因统计去重后的帖子数
SELECT extra AS report_reason, COUNT(DISTINCT post_id) AS report_count
FROM Actions
-- 限定日期为昨天（2019-07-04）且动作为举报
WHERE action_date = '2019-07-04' AND action = 'report'
GROUP BY 1;
