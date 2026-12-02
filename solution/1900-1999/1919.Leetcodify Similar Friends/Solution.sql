-- ============================================================================
-- 1919. 兴趣相同的朋友 - 方法一：多表连接 + 分组去重计数
-- 
-- 【算法思路】
-- 题目要求筛选出已是好友且在同一天听过至少 3 首相同不同歌曲的用户对，结果保持 user1_id < user2_id。
-- 以 Friendship 为驱动表，分别连接两位好友的 Listens 记录，并在 WHERE 中限定日期相同且歌曲相同。
-- 按好友对和日期分组，用 HAVING COUNT(DISTINCT l1.song_id) >= 3 过滤，外层 SELECT DISTINCT 消除跨天重复。
-- 
-- 【图示推演】
-- Friendship(u1, u2) ⋈ Listens l1(u1) ⋈ Listens l2(u2)
--   ──WHERE l1.song_id = l2.song_id AND l1.day = l2.day
--   ──GROUP BY u1, u2, day HAVING COUNT(DISTINCT song_id) >= 3
--   ──SELECT DISTINCT u1, u2──> 输出兴趣相同的好友对
-- 
-- 【复杂度分析】
-- 时间复杂度：O(F * M)，其中 F 为好友对数，M 为收听记录数（实际受索引和连接策略优化）。
-- 空间复杂度：O(F + M)，用于分组聚合及结果去重。
-- ============================================================================

# Write your MySQL query statement below
-- DISTINCT 避免同一对好友在多个日期满足条件时重复输出
SELECT DISTINCT user1_id, user2_id
FROM Friendship AS f
LEFT JOIN Listens AS l1 ON user1_id = l1.user_id
LEFT JOIN Listens AS l2 ON user2_id = l2.user_id
-- 限定两位好友在同一天收听了同一首歌曲
WHERE l1.song_id = l2.song_id AND l1.day = l2.day
GROUP BY 1, 2, l1.day
-- 统计同一天内共同收听的不同歌曲数不少于 3 首
HAVING COUNT(DISTINCT l1.song_id) >= 3;
