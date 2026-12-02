-- ============================================================================
-- 1811. 寻找面试候选人 - 方法一：UNION 行转列 + 窗口函数分组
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
