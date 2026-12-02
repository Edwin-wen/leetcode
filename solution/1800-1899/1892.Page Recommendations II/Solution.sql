-- ============================================================================
-- 1892. 页面推荐Ⅱ - 方法一：无向好友展开 + 连接过滤 + 分组计数
-- 
-- 【算法思路】
-- Friendship 表中好友关系是无向的，因此先通过 UNION 将 (user1_id, user2_id) 与反向边 (user2_id, user1_id) 合并为双向好友表 S。
-- 将 S 与 Likes 表连接得到每个用户的好友所喜欢的页面，再用 NOT EXISTS 排除该用户自己已经喜欢的页面，最后按 (user1_id, page_id) 分组统计好友数量。
-- 
-- 【图示推演】
-- Friendship (1,2),(1,3) -> 双向展开 S: (1,2),(2,1),(1,3),(3,1)
-- JOIN Likes 得 user 1 的好友喜欢页面: (1, page 77 via 2), (1, page 77 via 3), (1, page 88 via 2)
-- NOT EXISTS 排除 user 1 已喜欢的 page 88 -> GROUP BY 计数得 (1, 77, friends_likes=2)
-- 
-- 【复杂度分析】
--  - 时间复杂度：取决于连接与去重实现，通常为 O((F + L) log(F + L))，F 为好友边数，L 为点赞记录数。
--  - 空间复杂度：O(F + L)，用于存储双向展开 CTE 与分组聚合中间结果。
-- ============================================================================

# Write your MySQL query statement below
WITH
    S AS (
        SELECT * FROM Friendship
        -- 将无向好友关系双向展开，使每位用户都能关联其所有好友
        UNION
        SELECT user2_id, user1_id FROM Friendship
    )
SELECT user1_id AS user_id, page_id, COUNT(1) AS friends_likes
FROM S AS s
-- 关联好友在 Likes 表中喜欢的页面
LEFT JOIN Likes AS l ON s.user2_id = l.user_id
WHERE
    -- 排除目标用户自己已经喜欢过的页面
    NOT EXISTS (
        SELECT 1
        FROM Likes AS l2
        WHERE user1_id = l2.user_id AND l.page_id = l2.page_id
    )
-- 按用户和推荐页面分组，统计喜欢该页面的好友数
GROUP BY user1_id, page_id;
