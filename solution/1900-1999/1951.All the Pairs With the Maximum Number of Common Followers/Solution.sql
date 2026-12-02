-- ============================================================================
-- 1951. 查询具有最多共同关注者的所有两两结对组 - 方法一：自连接 + 窗口函数排名
-- 
-- 【算法思路】
-- 将 Relations 表按 follower_id 自连接为 r1 和 r2，并限定 r1.user_id < r2.user_id，得到所有共享同一关注者的有序用户对。
-- 按 (r1.user_id, r2.user_id) 分组后，COUNT(1) 即为该用户对的共同关注者数量。
-- 使用窗口函数 RANK() OVER (ORDER BY COUNT(1) DESC) 对共同关注者数量降序排名（允许并列第一），外层筛选 rk = 1 即可。
-- 
-- 【图示推演】
-- Relations r1 ⋈ Relations r2 (同 follower_id 且 u1 < u2)
--   ──GROUP BY u1, u2──> (1,2):2, (1,7):3, (2,7):2
--   ──RANK() DESC──> (1,7) rk=1, (1,2) rk=2, (2,7) rk=2
--   ──WHERE rk = 1──> 输出 (1, 7)。
-- 
-- 【复杂度分析】
-- 时间复杂度：O(R^2 log R)（最坏情况，取决于共同关注者对数及排序开销）。
-- 空间复杂度：O(P)，其中 P 为存在共同关注者的用户对数量。
-- ============================================================================

# Write your MySQL query statement below
WITH
    t AS (
        SELECT
            r1.user_id AS user1_id,
            r2.user_id AS user2_id,
            -- 按共同关注者数量降序使用 RANK() 排名，保留所有并列第一的用户对
            RANK() OVER (ORDER BY COUNT(1) DESC) AS rk
        FROM Relations AS r1
        -- 按 follower_id 自连接并限定 user1_id < user2_id 去重
        JOIN Relations AS r2 ON r1.follower_id = r2.follower_id AND r1.user_id < r2.user_id
        GROUP BY r1.user_id, r2.user_id
    )
SELECT
    user1_id,
    user2_id
FROM t
-- 筛选出共同关注者数量最多的所有用户对
WHERE rk = 1;
