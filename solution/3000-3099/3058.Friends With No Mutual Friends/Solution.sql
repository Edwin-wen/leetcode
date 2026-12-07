-- ============================================================================
-- 3058. 没有共同朋友的朋友 - 方法一：子查询
-- 
-- 【算法思路】
-- 好友关系是无向的，而 Friends 表仅单向存储每对好友，因此先通过 UNION ALL 构造双向好友表 T。
-- 若 u 与 v 存在共同好友 w，则在双向表 T 中必有 (u, w) 和 (v, w) 两条记录。
-- 将 T 按 user_id2（共同好友 w）自连接，即可得到所有「至少有一个共同好友」的用户对集合。
-- 最后在原表 Friends 中过滤掉落入该集合的用户对，按 user_id1、user_id2 升序返回。
-- 
-- 【图示推演】
-- 设原表有 (1, 2), (1, 5), (2, 5), (6, 7)：
--   构造双向表 T 含 (1,5) 与 (2,5) -> 自连接 t1.user_id2 = t2.user_id2 产生 (1, 2)
--   原表 (1, 2) 在共同好友对集合中 -> 排除
--   原表 (6, 7) 不在集合中 -> 保留
-- 最终返回 (6, 7)。
-- 
-- 【复杂度分析】
-- 时间复杂度：O(E * d)，其中 E 为好友边数，d 为平均好友度，自连接枚举所有长度为 2 的路径。
-- 空间复杂度：O(E * d)，存储双向关系表及自连接产生的共同好友对。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        -- 通过 UNION ALL 将单向好友表扩展为双向好友表 T
        SELECT user_id1, user_id2 FROM Friends
        UNION ALL
        SELECT user_id2, user_id1 FROM Friends
    )
SELECT user_id1, user_id2
FROM Friends
WHERE
    -- 排除所有在子查询中存在共同好友的用户对
    (user_id1, user_id2) NOT IN (
        SELECT t1.user_id1, t2.user_id1
        FROM T AS t1
        -- 按共同好友 user_id2 自连接，枚举所有有共同好友的 (t1.user_id1, t2.user_id1)
        JOIN T AS t2 ON t1.user_id2 = t2.user_id2
    )
ORDER BY 1, 2;
