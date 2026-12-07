-- ============================================================================
-- 3055. 最高欺诈百分位数 - 方法一：使用窗口函数
-- 
-- 【算法思路】
-- 需要找出每个州欺诈分数处于前 5 百分位数（即最高分，含并列）的保单记录。
-- 使用窗口函数 RANK() OVER (PARTITION BY state ORDER BY fraud_score DESC) 按州分组并对分数降序排名，
-- 再在外层筛选出 rk = 1 的记录，并按 state 升序、fraud_score 降序、policy_id 升序排列输出。
-- 
-- 【图示推演】
-- 以 California 为例：分数 0.92(rk=1), 0.68(rk=2), 0.17(rk=3) -> 保留 rk=1 (policy_id=1)
-- 以 New York 为例  ：分数 0.94(rk=1), 0.81(rk=2), 0.77(rk=3) -> 保留 rk=1 (policy_id=4)
-- 若同一州存在并列最高分，RANK() 均赋值为 1，全部保留。
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，其中 n 为保单记录数，窗口分区排序耗时 O(n log n)。
-- 空间复杂度：O(n)，窗口函数计算与排序所需的临时空间。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            *,
            -- 按州分区、按欺诈分数降序计算排名（并列最高分同为 1）
            RANK() OVER (
                PARTITION BY state
                ORDER BY fraud_score DESC
            ) AS rk
        FROM Fraud
    )
SELECT policy_id, state, fraud_score
FROM T
-- 仅保留各州排名第一的保单并按题目要求排序
WHERE rk = 1
ORDER BY 2, 3 DESC, 1;
