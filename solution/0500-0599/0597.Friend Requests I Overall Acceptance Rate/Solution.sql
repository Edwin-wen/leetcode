-- ============================================================================
-- 597. 好友申请 I：总体通过率 - 方法一：去重计数与空值兜底
-- 
-- 【算法思路】
-- 两张表都可能存在同一对用户的重复申请或重复通过记录，需使用 COUNT(DISTINCT col1, col2) 分别去重统计。
-- 通过率等于去重后的通过数除以去重后的申请数；若分母为 0（无申请记录）除法返回 NULL，用 IFNULL(..., 0) 兜底并用 ROUND 保留两位小数。
-- 
-- 【图示推演】
--   FriendRequest 去重数 = 5 对
--   RequestAccepted 去重数 = 4 对 (重复的 (3,4) 仅计 1 次)
--   ROUND(IFNULL(4 / 5, 0), 2) = 0.80
-- 
-- 【复杂度分析】
-- 时间复杂度 O(R + A)，空间复杂度 O(R + A)，其中 R、A 分别为申请表与通过表的行数。
-- ============================================================================

# Write your MySQL query statement below
SELECT ROUND(
    -- 当申请表为空导致除数为 0 时，IFNULL 将 NULL 结果转为 0
    IFNULL(
        (
            -- 分别对已通过和已发送的好友对去重计数后相除并保留两位小数
            SELECT COUNT(DISTINCT requester_id, accepter_id)
            FROM RequestAccepted
        ) / (SELECT COUNT(DISTINCT sender_id, send_to_id) FROM FriendRequest),
        0
    ),
    2
) AS accept_rate;
