-- ============================================================================
-- 1949. 坚定的友谊 - 方法一：双向边 CTE + 三表自连接找三角形
-- 
-- 【算法思路】
-- Friendship 表仅存 user1_id < user2_id 的单向边，先用 CTE 通过 UNION ALL 将其展开为无向双向好友表 t。
-- 通过三次自连接 t1、t2、t3 寻找好友三角形 (u, v, w)：t1 表示 (u, v) 是好友，t2 表示 (v, w) 是好友，t3 表示 (u, w) 是好友，且限定 t1.user1_id < t1.user2_id 避免重复。
-- 按好友对 (t1.user1_id, t1.user2_id) 分组，统计共同好友数 COUNT(1)，用 HAVING COUNT(1) >= 3 筛选坚定友谊。
-- 
-- 【图示推演】
-- Friendship(u, v) ──UNION ALL──> 双向边表 t
--   t1(u, v) ⋈ t2(v, w) ⋈ t3(u, w)  [WHERE u < v]
--   ──GROUP BY u, v HAVING COUNT(1) >= 3──> 输出 (u, v, common_friend)
-- 
-- 【复杂度分析】
-- 时间复杂度：O(E * d)，其中 E 为好友边数，d 为平均好友度数。
-- 空间复杂度：O(E)，用于存储双向好友 CTE 及分组聚合中间结果。
-- ============================================================================

# Write your MySQL query statement below
WITH
    t AS (
        SELECT *
        FROM Friendship
        -- 将单向好友关系展开为双向有向边，便于统一匹配共同好友
        UNION ALL
        SELECT
            user2_id,
            user1_id
        FROM Friendship
    )
SELECT
    t1.user1_id,
    t1.user2_id,
    COUNT(1) AS common_friend
FROM t AS t1
JOIN t AS t2 ON t1.user2_id = t2.user1_id
JOIN t AS t3 ON t1.user1_id = t3.user1_id
-- 确保 t3.user2_id = t2.user2_id 构成共同好友三角形，且 u1 < u2 去重
WHERE t3.user2_id = t2.user2_id AND t1.user1_id < t1.user2_id
GROUP BY t1.user1_id, t1.user2_id
-- 筛选共同好友数不少于 3 人的坚定友谊
HAVING COUNT(1) >= 3;
