-- ============================================================================
-- 2820. 选举结果 - 方法一：窗口函数 + 分组统计
-- 
-- 【题目描述】
-- 表：Votes
-- 
-- +-------------+---------+
-- | Column Name | Type |
-- +-------------+---------+
-- | voter | varchar |
-- | candidate | varchar |
-- +-------------+---------+
-- (voter, candidate) 是该表的主键（具有唯一值的列）。
-- 该表的每一行都包含选民及其候选人的姓名。
-- 
-- 选举在一个城市进行，每个人都可以投票给 一个或多个 候选人，也可以选择 不 投票。每个人都有 1 票，所以如果他们投票给多个候选人，他们的选票会被平均分配。例如，如果一个人投票给 2 个候选人，这些候选人每人获得 0.5 张选票。
-- 
-- 编写一个解决方案来查找获得最多选票并赢得选举的候选人 candidate 。输出 候选人 的姓名，或者如果多个候选人的票数 相等 ，则输出所有候选人的姓名。
-- 
-- 返回按 candidate 升序排序 的结果表。
-- 
-- 查询结果格式如下所示。
-- 
-- 示例 1：
-- 
-- 输入：
-- Votes table:
-- +----------+-----------+
-- | voter | candidate |
-- +----------+-----------+
-- | Kathy | null |
-- | Charles | Ryan |
-- | Charles | Christine |
-- | Charles | Kathy |
-- | Benjamin | Christine |
-- | Anthony | Ryan |
-- | Edward | Ryan |
-- | Terry | null |
-- | Evelyn | Kathy |
-- | Arthur | Christine |
-- +----------+-----------+
-- 输出：
-- +-----------+
-- | candidate |
-- +-----------+
-- | Christine |
-- | Ryan |
-- +-----------+
-- 解释：
--  - Kathy 和 Terry 选择不投票，导致他们的投票被记录为 0。 Charles 将他的选票分配给了三位候选人，相当于每位候选人得到 0.33 票。另一方面，Benjamin, Arthur, Anthony, Edward, 和 Evely 各自把票投给了一位候选人。
--  - Ryan 和 Christine 总共获得了2.33票，而 Kathy 总共获得了 1.33 票。
-- 由于 Ryan 和 Christine 获得的票数相等，我们将按升序显示他们的名字。
-- 
-- 【算法思路】
-- 先过滤掉 candidate IS NULL 的弃权记录，使用窗口函数 COUNT(candidate) OVER (PARTITION BY voter) 计算每位选民投票的候选人数，每条投票权重为 1 / cnt。
-- 在 CTE T 中按 candidate 分组并对权重求和，得到每位候选人的总得票数 tot。
-- 在 CTE P 中使用 RANK() OVER (ORDER BY tot DESC) 按总得票数降序排名，最后筛选 rk = 1 的所有候选人并按姓名升序输出。
-- 
-- 【图示推演】
-- Charles 投给 Ryan, Christine, Kathy (3人) -> 每人得 1/3 票
-- Anthony, Edward 各单独投给 Ryan -> Ryan 另得 1 + 1 票，总计 2.33 票
-- RANK() 按总票数降序排名，取 rk = 1 的候选人并按姓名升序返回
-- 
-- 【复杂度分析】
-- 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为投票记录数（窗口函数与排序开销）。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT candidate, SUM(vote) AS tot
        FROM (
            SELECT
                candidate,
                -- 按选民分区统计其有效投票数，均分 1 票得到单条投票权重
                1 / (COUNT(candidate) OVER (PARTITION BY voter)) AS vote
            FROM Votes
            WHERE candidate IS NOT NULL
        ) AS t
        -- 按候选人分组汇总总得票数
        GROUP BY 1
    ),
    P AS (
        SELECT
            candidate,
            -- 按总得票数降序计算并列排名
            RANK() OVER (ORDER BY tot DESC) AS rk
        FROM T
    )
SELECT candidate
FROM P
-- 筛选得票最多的所有并列第一名并按姓名升序输出
WHERE rk = 1
ORDER BY 1;
