-- ============================================================================
-- 614. 二级关注者 - 方法一：自连接去重统计
-- 
-- 【算法思路】
-- 二级关注者需同时满足两个条件：自己至少关注了别人（出现在 follower 列），且自己至少被别人关注（出现在 followee 列）。
-- 将 Follow 表自连接，令 f1.follower = f2.followee，得到的每条记录代表「f1.follower 既关注了 f1.followee，又被 f2.follower 关注」。最后按 f1.follower 分组对 f2.follower 去重计数并按字典序排序。
-- 
-- 【图示推演】
-- Follow: (Alice<-Bob), (Bob<-Cena), (Bob<-Donald), (Donald<-Edward)
-- f1.follower = f2.followee 连接结果:
--   Bob    <- {Cena, Donald}  (f1 证明 Bob 关注了 Alice, 去重计数 2)
--   Donald <- {Edward}        (f1 证明 Donald 关注了 Bob, 去重计数 1)
-- 按 follower 排序 => (Bob, 2), (Donald, 1)
-- 
-- 【复杂度分析】
-- 时间复杂度 O(n^2)（索引连接或哈希连接下约 O(n log n)），空间复杂度 O(n)，其中 n 为关注关系数。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT f1.follower AS follower, f2.follower AS followee
        FROM Follow AS f1
        -- 自连接匹配既作为关注者（f1.follower）又作为被关注者（f2.followee）的用户
        JOIN Follow AS f2 ON f1.follower = f2.followee
    )
-- 因同一用户可能关注多人而导致连接行翻倍，需对关注他的人去重计数
SELECT follower, COUNT(DISTINCT followee) AS num
FROM T
-- 按二级关注者名称分组并依字典序升序输出
GROUP BY 1
ORDER BY 1;
