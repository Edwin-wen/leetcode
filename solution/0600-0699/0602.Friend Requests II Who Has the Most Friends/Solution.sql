-- ============================================================================
-- 602. 好友申请 II ：谁有最多的好友 - 方法一：合并 + 分组
-- 
-- 【算法思路】
-- 好友关系是双向无向图中的边，但 RequestAccepted 表每条好友关系只记录了单向的 (requester_id, accepter_id)。
-- 利用 UNION ALL 将 (requester_id, accepter_id) 与反转后的 (accepter_id, requester_id) 合并，再按第一列分组计数即可得到每人的精确好友数，最后降序取第一条记录。
-- 
-- 【图示推演】
-- 输入边: (1,2), (1,3), (2,3), (3,4)
-- UNION ALL 双向展开:
--   1 -> {2, 3}       (计数 2)
--   2 -> {1, 3}       (计数 2)
--   3 -> {1, 2, 4}    (计数 3)  <-- 最大值
--   4 -> {3}          (计数 1)
-- 按计数降序取首行 => id = 3, num = 3
-- 
-- 【复杂度分析】
-- 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为 RequestAccepted 表的行数。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT requester_id, accepter_id FROM RequestAccepted
        -- 使用 UNION ALL 合并正向与反向好友关系，保留双向度统计
        UNION ALL
        SELECT accepter_id, requester_id FROM RequestAccepted
    )
-- 按用户编号分组统计每位用户的好友总数
SELECT requester_id AS id, COUNT(1) AS num
FROM T
GROUP BY 1
-- 按好友数降序排列并取最多的首位用户
ORDER BY 2 DESC
LIMIT 1;
