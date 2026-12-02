-- ============================================================================
-- 1939. 主动请求确认消息的用户 - 方法一：自连接 + 时间差过滤
-- 
-- 【算法思路】
-- 题目要求找出在 24 小时（86400 秒）内连续两次请求确认消息的用户。
-- 将 Confirmations 表按 user_id 自连接为 c1 和 c2，限定 c1.time_stamp < c2.time_stamp 避免同一条记录匹配自身，并用 TIMESTAMPDIFF(SECOND, ...) <= 24 * 60 * 60 过滤时间差，最后 DISTINCT 去重。
-- 
-- 【图示推演】
-- Confirmations c1 ⋈ Confirmations c2 (同 user_id)
--   ──WHERE c1.time_stamp < c2.time_stamp
--   ──AND TIMESTAMPDIFF(SECOND, c1, c2) <= 86400
--   ──SELECT DISTINCT user_id──> 活跃用户列表
-- 
-- 【复杂度分析】
-- 时间复杂度：O(C^2)（最坏情况，实际按 user_id 索引连接远小于此）。
-- 空间复杂度：O(U)，用于对满足条件的 user_id 去重。
-- ============================================================================

SELECT DISTINCT user_id
FROM Confirmations AS c1
JOIN Confirmations AS c2 USING (user_id)
WHERE
    c1.time_stamp < c2.time_stamp
    -- 计算同一用户两次请求的时间差（秒），不超过 24 小时即满足条件
    AND TIMESTAMPDIFF(SECOND, c1.time_stamp, c2.time_stamp) <= 24 * 60 * 60;
