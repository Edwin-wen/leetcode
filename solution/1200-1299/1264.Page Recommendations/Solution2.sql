-- ============================================================================
-- 1264. 页面推荐 - 方法二：子查询过滤
-- 
-- 【算法思路】
-- 与方法一语义相同，但省去显式 CTE 物化，直接从 Likes 表筛选满足两个条件的记录。
-- 条件一：user_id 属于用户 1 的所有好友（通过 UNION ALL 合并 Friendship 两个方向的子查询得到）；条件二：page_id 不在用户 1 已喜欢的页面集合中。
-- 外层使用 SELECT DISTINCT page_id 去重，直接返回推荐页面列表。
-- 
-- 【图示推演】
-- 子查询1 (好友集): user2_id=1 的 user1_id UNION ALL user1_id=1 的 user2_id
-- 子查询2 (已喜欢): Likes 中 user_id=1 的 page_id
-- Likes 中命中子查询1 且排除子查询2 -> DISTINCT 输出推荐页
-- 
-- 【复杂度分析】
-- 时间复杂度：O(F + L)，扫描好友表与喜欢表并做集合过滤与去重。
-- 空间复杂度：O(F + L)，用于子查询集合与去重缓冲。
-- ============================================================================

# Write your MySQL query statement below
SELECT DISTINCT page_id AS recommended_page
FROM Likes
WHERE
    -- 通过子查询筛选出用户 1 的所有好友喜欢的记录
    user_id IN (
        SELECT user1_id AS user_id FROM Friendship WHERE user2_id = 1
        UNION ALL
        SELECT user2_id AS user_id FROM Friendship WHERE user1_id = 1
    )
    -- 排除用户 1 已喜欢的页面
    AND page_id NOT IN (SELECT page_id FROM Likes WHERE user_id = 1);
