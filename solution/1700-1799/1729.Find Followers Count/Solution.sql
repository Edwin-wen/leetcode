-- ============================================================================
-- 1729. 求关注者的数量 - 方法一：分组聚合统计
-- 
-- 【算法思路】
-- Followers 表中 (user_id, follower_id) 为主键，每条记录唯一对应一名关注者关注某位用户。
-- 直接按 user_id 分组（GROUP BY 1），使用 COUNT(1) 统计每组行数即为关注者数量，并按 user_id 升序排列返回。
-- 
-- 【图示推演】
-- Followers 表按 user_id 分组：
--   user_id = 0 -> {1}    -> COUNT(1) = 1
--   user_id = 1 -> {0}    -> COUNT(1) = 1
--   user_id = 2 -> {0, 1} -> COUNT(1) = 2
-- 按 user_id 升序输出：(0, 1), (1, 1), (2, 2)
-- 
-- 【复杂度分析】
--  - 时间复杂度：O(N log N)，其中 N 为 Followers 表行数，分组与排序占主导。
--  - 空间复杂度：O(N)，用于分组聚合与排序缓存。
-- ============================================================================

# Write your MySQL query statement below
-- 统计每个用户的关注者数量
SELECT user_id, COUNT(1) AS followers_count
FROM Followers
-- 按 user_id 分组统计
GROUP BY 1
-- 按 user_id 升序排列结果
ORDER BY 1;
