-- ============================================================================
-- 1241. 每个帖子的评论数 - 方法一：自连接 + 去重分组计数
-- 
-- 【算法思路】
-- 帖子满足 parent_id IS NULL，评论满足 parent_id 指向某条帖子的 sub_id。由于表内可能存在重复的帖子和重复的评论，需先去重再统计。
-- 在 CTE 中以 s1（仅保留 parent_id IS NULL 的帖子）左连接 s2（s1.sub_id = s2.parent_id），用 LEFT JOIN 确保 0 评论的帖子不被过滤，同时用 DISTINCT 对 (post_id, sub_id) 去重。
-- 外层按 post_id 分组并用 COUNT(sub_id) 统计非空唯一评论数（无评论时 sub_id 为 NULL，计数为 0），最后按 post_id 升序输出。
-- 
-- 【图示推演】
-- s1(帖子): 1, 2, 12 (重复帖子经 DISTINCT 合并)
-- LEFT JOIN s2(评论): (1,3), (1,4), (1,9), (2,5), (2,10), (12,NULL)
-- GROUP BY post_id + COUNT(sub_id): 1->3, 2->2, 12->0
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，主要开销来自自连接、去重与分组排序。
-- 空间复杂度：O(n)，用于存储去重后的中间连接结果。
-- ============================================================================

# Write your MySQL query statement below
WITH
    t AS (
        -- 筛选所有帖子并左连接其评论，通过 DISTINCT 去除重复帖子与重复评论
        SELECT DISTINCT s1.sub_id AS post_id, s2.sub_id AS sub_id
        FROM Submissions AS s1
        LEFT JOIN Submissions AS s2 ON s1.sub_id = s2.parent_id
        WHERE s1.parent_id IS NULL
    )
-- 按 post_id 分组统计非空唯一评论数，无评论帖子自动计为 0
SELECT post_id, COUNT(sub_id) AS number_of_comments
FROM t
GROUP BY post_id
ORDER BY post_id;
