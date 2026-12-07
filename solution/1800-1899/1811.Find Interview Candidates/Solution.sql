-- ============================================================================
-- 1811. 寻找面试候选人 - 方法一：UNION 行转列 + 窗口函数分组
-- 
-- 【题目描述】
-- 表: Contests
-- 
-- +--------------+------+
-- | Column Name | Type |
-- +--------------+------+
-- | contest_id | int |
-- | gold_medal | int |
-- | silver_medal | int |
-- | bronze_medal | int |
-- +--------------+------+
-- contest_id 是该表的主键.
-- 该表包含LeetCode竞赛的ID和该场比赛中金牌、银牌、铜牌的用户id。
-- 可以保证，所有连续的比赛都有连续的ID，没有ID被跳过。
-- 
-- Table: Users
-- 
-- +-------------+---------+
-- | Column Name | Type |
-- +-------------+---------+
-- | user_id | int |
-- | mail | varchar |
-- | name | varchar |
-- +-------------+---------+
-- user_id 是该表的主键.
-- 该表包含用户信息。
-- 
-- 编写 SQL 语句来返回 所有面试候选人 的姓名 name 和邮件 mail 。当用户满足以下两个要求中的 任意一条 ，其成为 面试候选人 :
-- 
--  - 该用户在 连续三场及更多 比赛中赢得 任意 奖牌。
-- 
--  - 该用户在 三场及更多不同的 比赛中赢得 金牌（这些比赛可以不是连续的）
-- 
-- 可以以 任何顺序 返回结果。
-- 
-- 查询结果格式如下例所示。
-- 
-- 示例 1：
-- 
-- 输入：
-- Contests表:
-- +------------+------------+--------------+--------------+
-- | contest_id | gold_medal | silver_medal | bronze_medal |
-- +------------+------------+--------------+--------------+
-- | 190 | 1 | 5 | 2 |
-- | 191 | 2 | 3 | 5 |
-- | 192 | 5 | 2 | 3 |
-- | 193 | 1 | 3 | 5 |
-- | 194 | 4 | 5 | 2 |
-- | 195 | 4 | 2 | 1 |
-- | 196 | 1 | 5 | 2 |
-- +------------+------------+--------------+--------------+
-- Users表:
-- +---------+--------------------+-------+
-- | user_id | mail | name |
-- +---------+--------------------+-------+
-- | 1 | sarah@leetcode.com | Sarah |
-- | 2 | bob@leetcode.com | Bob |
-- | 3 | alice@leetcode.com | Alice |
-- | 4 | hercy@leetcode.com | Hercy |
-- | 5 | quarz@leetcode.com | Quarz |
-- +---------+--------------------+-------+
-- 输出：
-- +-------+--------------------+
-- | name | mail |
-- +-------+--------------------+
-- | Sarah | sarah@leetcode.com |
-- | Bob | bob@leetcode.com |
-- | Alice | alice@leetcode.com |
-- | Quarz | quarz@leetcode.com |
-- +-------+--------------------+
-- 解释：
-- Sarah 赢得了3块金牌 (190, 193, and 196),所以我们将她列入结果表。
-- Bob在连续3场竞赛中赢得了奖牌(190, 191, and 192), 所以我们将他列入结果表。
--  - 注意他在另外的连续3场竞赛中也赢得了奖牌(194, 195, and 196).
-- Alice在连续3场竞赛中赢得了奖牌 (191, 192, and 193), 所以我们将她列入结果表。
-- Quarz在连续5场竞赛中赢得了奖牌(190, 191, 192, 193, and 194), 所以我们将他列入结果表。
-- 
-- 进阶：
-- 
--  - 如果第一个条件变成“该用户在连续 n 场及比赛中赢得任意奖牌。”呢？你如何更改你的解法，来选出面试候选人？可以把 n 想象成存储过程中的参数。
-- 
--  - 有的用户可能没有参加每一场竞赛，但是在参加的每一场竞赛中都表现得不错。你如何更改你的解法，以达到只考虑那些 用户参与了的 比赛？可假设另一张表给出了每场比赛的注册用户信息。
-- 
-- 【算法思路】
-- CTE S 将 Contests 表中的金、银、铜牌三列通过 UNION 展开为统一的 (contest_id, user_id, type) 获奖记录。
-- CTE T 对每个用户的获奖记录按 contest_id 排序并计算 contest_id - ROW_NUMBER() 作为分组键 diff，
-- 连续获奖的比赛具有相同的 diff 值。CTE P 分别筛选「金牌数 >= 3」和「同一 diff 连续获奖 >= 3」的用户并去重合并，
-- 最后关联 Users 表输出候选人的 name 和 mail。
-- 
-- 【图示推演】
-- 用户 1 获奖比赛: 190, 191, 192
--   ROW_NUMBER():  1,   2,   3
--   diff 相减:    189, 189, 189 -> 同一 diff 计数为 3 >= 3，入选
-- 再与金牌计数 >= 3 的用户 UNION 并连接 Users 表。
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，窗口函数排序决定主导复杂度。
-- 空间复杂度：O(n)，存储中间 CTE 结果集。
-- ============================================================================

# Write your MySQL query statement below
WITH
    S AS (
        -- 将金银铜牌三列纵向合并为统一的获奖明细表 S
        SELECT contest_id, gold_medal AS user_id, 1 AS type
        FROM Contests
        UNION
        SELECT contest_id, silver_medal AS user_id, 2 AS type
        FROM Contests
        UNION
        SELECT contest_id, bronze_medal AS user_id, 3 AS type
        FROM Contests
    ),
    T AS (
        SELECT
            user_id,
            (
                contest_id - ROW_NUMBER() OVER (
                    -- 利用 contest_id 减去组内行号构造连续区间标识 diff
                    PARTITION BY user_id
                    ORDER BY contest_id
                )
            ) AS diff
        FROM S
    ),
    P AS (
        SELECT user_id
        FROM S
        WHERE type = 1
        -- 筛选至少获得 3 枚金牌的用户并与连续 3 场获奖用户合并
        GROUP BY user_id
        HAVING COUNT(1) >= 3
        UNION
        SELECT DISTINCT user_id
        FROM T
        GROUP BY user_id, diff
        HAVING COUNT(1) >= 3
    )
SELECT name, mail
FROM P AS p
LEFT JOIN Users AS u ON p.user_id = u.user_id;
