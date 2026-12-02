-- ============================================================================
-- 1917. Leetcodify 好友推荐 - 方法一：CTE 展开双向好友 + 自连接分组
-- 
-- 【算法思路】
-- Friendship 表仅存 user1_id < user2_id 的单向记录，先用 CTE 将其通过 UNION 展开为双向好友关系表 T。
-- 将 Listens 表自连接，匹配同一天听过同一首歌的不同用户对 (l1.user_id, l2.user_id)，并用 NOT EXISTS 排除已是好友的用户对。
-- 按日期与用户对分组，筛选去重歌曲数 >= 3 的记录，最后用 DISTINCT 去除跨天重复推荐。
-- 
-- 【图示推演】
-- Friendship(1, 2) ──UNION──> T: {(1,2), (2,1)}
-- Listens l1 ⋈ Listens l2 (同天、同歌、不同用户、不在 T 中)
--   ──GROUP BY day, u1, u2──> HAVING COUNT(DISTINCT song_id) >= 3
--   ──SELECT DISTINCT u1, u2──> 输出双向无重复推荐结果
-- 
-- 【复杂度分析】
-- 时间复杂度：O(M^2 + F)，其中 M 为收听记录数，F 为好友关系数（依赖索引优化连接与分组）。
-- 空间复杂度：O(M + F)，用于存储双向好友 CTE 及分组聚合的中间结果。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        -- 将无向好友关系展开为双向有序对，便于后续 NOT EXISTS 过滤
        SELECT user1_id, user2_id FROM Friendship
        UNION
        SELECT user2_id AS user1_id, user1_id AS user2_id FROM Friendship
    )
-- 去重避免同一对用户在多个日期同时满足条件时重复推荐
SELECT DISTINCT l1.user_id, l2.user_id AS recommended_id
FROM
    Listens AS l1,
    Listens AS l2
WHERE
    l1.day = l2.day
    AND l1.song_id = l2.song_id
    AND l1.user_id != l2.user_id
    -- 排除已经是好友的用户对
    AND NOT EXISTS (
        SELECT 1
        FROM T AS t
        WHERE l1.user_id = t.user1_id AND l2.user_id = t.user2_id
    )
GROUP BY l1.day, l1.user_id, l2.user_id
-- 同一天内共同收听的不同歌曲数不少于 3 首
HAVING COUNT(DISTINCT l1.song_id) >= 3;
