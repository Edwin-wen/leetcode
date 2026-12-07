-- ============================================================================
-- 614. 二级关注者 - 方法一：自连接去重统计
-- 
-- 【题目描述】
-- 表：Follow
-- 
-- +-------------+---------+
-- | Column Name | Type |
-- +-------------+---------+
-- | followee | varchar |
-- | follower | varchar |
-- +-------------+---------+
-- (followee, follower) 是该表的主键(具有唯一值的列的组合)。
-- 该表的每一行表示关注者关注了社交网络上的被关注者。
-- 不会有用户关注他们自己。
-- 
-- 二级关注者 是指满足以下条件的用户:
-- 
--  - 关注至少一个用户，
-- 
--  - 被至少一个用户关注。
-- 
-- 编写一个解决方案来报告 二级用户 及其关注者的数量。
-- 
-- 返回按 follower 字典序排序 的结果表。
-- 
-- 结果格式如下所示。
-- 
-- 示例 1：
-- 
-- 输入：
-- Follow table:
-- +----------+----------+
-- | followee | follower |
-- +----------+----------+
-- | Alice | Bob |
-- | Bob | Cena |
-- | Bob | Donald |
-- | Donald | Edward |
-- +----------+----------+
-- 输出：
-- +----------+-----+
-- | follower | num |
-- +----------+-----+
-- | Bob | 2 |
-- | Donald | 1 |
-- +----------+-----+
-- 解释：
-- 用户 Bob 有 2 个关注者。Bob 是二级关注者，因为他关注了 Alice，所以我们把他包括在结果表中。
-- 用户 Donald 有 1 个关注者。Donald 是二级关注者，因为他关注了 Bob，所以我们把他包括在结果表中。
-- 用户 Alice 有 1 个关注者。Alice 不是二级关注者，但是她不关注任何人，所以我们不把她包括在结果表中。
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
