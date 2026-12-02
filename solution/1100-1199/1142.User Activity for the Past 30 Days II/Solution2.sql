-- ============================================================================
-- 1142. 查询近 30 天活跃用户数 II - 方法二：直接比值聚合
-- 【算法思路】
-- 题目保证每个会话只属于一个用户，因此所有活跃用户的有效会话总数等于 COUNT(DISTINCT session_id)，活跃用户总数等于 COUNT(DISTINCT user_id)。
-- 直接在同一层查询中计算二者比值并四舍五入保留两位小数，空表时用 IFNULL 返回 0，省去一层 CTE。
-- 【图示推演】
-- 过滤近 30 天记录后直接统计：
--   COUNT(DISTINCT session_id) = 4, COUNT(DISTINCT user_id) = 3
--   ROUND(4 / 3, 2) = 1.33（无记录时分母为 0 得 NULL，IFNULL 转为 0）
-- 【复杂度分析】
-- 时间复杂度：O(n)，n 为 Activity 表行数。
-- 空间复杂度：O(n)，用于去重哈希集合。
-- ============================================================================

SELECT IFNULL(
    -- 用去重会话总数除以去重用户总数，保留两位小数并处理空表
    ROUND(COUNT(DISTINCT session_id) / COUNT(DISTINCT user_id), 2),
    0
) AS average_sessions_per_user
FROM Activity
WHERE DATEDIFF('2019-07-27', activity_date) < 30;
