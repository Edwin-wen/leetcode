-- ============================================================================
-- 1264. 页面推荐 - 方法一：CTE 合并 + 等值连接 + 子查询
-- 
-- 【算法思路】
-- 好友关系是无向的，user_id = 1 的好友既可能出现在 user1_id 列（当 user2_id = 1），也可能出现在 user2_id 列（当 user1_id = 1）。
-- 先在 CTE 表 T 中用 UNION 合并两类查询得到用户 1 的全部好友集合；再将 T 与 Likes 表按 user_id 连接，获取好友喜欢的所有页面。
-- 最后用 WHERE page_id NOT IN 子查询排除用户 1 已经喜欢的页面，并用 DISTINCT 去重输出。
-- 
-- 【图示推演】
-- Friendship 中与 1 相连 -> T = {2, 3, 4, 6}
-- T JOIN Likes -> 好友喜欢的页面集合 {23, 24, 56, 33, 77, 88}
-- 排除用户 1 已喜欢的 {88} -> 推荐 {23, 24, 56, 33, 77}
-- 
-- 【复杂度分析】
-- 时间复杂度：O(F + L)，主要开销为扫描 Friendship、Likes 表及去重连接。
-- 空间复杂度：O(F + L)，用于存储中间好友表与去重结果。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        -- 合并两个方向的好友关系，构建用户 1 的全部好友表 T
        SELECT user1_id AS user_id FROM Friendship WHERE user2_id = 1
        UNION
        SELECT user2_id AS user_id FROM Friendship WHERE user1_id = 1
    )
SELECT DISTINCT page_id AS recommended_page
FROM T
JOIN Likes USING (user_id)
-- 排除用户 1 自己已经喜欢的页面并去重输出
WHERE page_id NOT IN (SELECT page_id FROM Likes WHERE user_id = 1);
