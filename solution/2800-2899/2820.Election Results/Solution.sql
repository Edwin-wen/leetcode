-- ============================================================================
-- 2820. 选举结果 - 方法一：窗口函数 + 分组统计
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
