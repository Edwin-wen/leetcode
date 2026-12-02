-- ============================================================================
-- 1141. 查询近 30 天活跃用户数 I - 方法一：条件过滤 + 分组去重
-- 【算法思路】
-- 截至 2019-07-27（含）的近 30 天满足 activity_date <= '2019-07-27' 且 DATEDIFF('2019-07-27', activity_date) < 30（即 2019-06-28 至 2019-07-27）。
-- 先用 WHERE 过滤出该时间窗口内的活动记录，再按 activity_date 分组，对 user_id 使用 COUNT(DISTINCT user_id) 统计每日活跃用户数。
-- 【图示推演】
-- 时间窗口：[2019-06-28, 2019-07-27]
-- 过滤后按 activity_date 分组：
--   2019-07-20 -> users {1, 2} -> active_users = 2
--   2019-07-21 -> users {2, 3} -> active_users = 2
-- 【复杂度分析】
-- 时间复杂度：O(n)，n 为 Activity 表行数。
-- 空间复杂度：O(k)，k 为窗口内不同 (日期, 用户) 组合数。
-- ============================================================================

# Write your MySQL query statement below
-- 按日期分组统计去重后的活跃用户数
SELECT activity_date AS day, COUNT(DISTINCT user_id) AS active_users
FROM Activity
-- 限定日期在 2019-07-27 及之前且相差不足 30 天
WHERE activity_date <= '2019-07-27' AND DATEDIFF('2019-07-27', activity_date) < 30
GROUP BY 1;
