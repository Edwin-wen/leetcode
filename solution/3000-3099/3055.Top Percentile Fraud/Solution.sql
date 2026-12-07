-- ============================================================================
-- 3055. 最高欺诈百分位数 - 方法一：使用窗口函数
-- 
-- 【题目描述】
-- 表：Fraud
-- 
-- +-------------+---------+
-- | Column Name | Type |
-- +-------------+---------+
-- | policy_id | int |
-- | state | varchar |
-- | fraud_score | int |
-- +-------------+---------+
-- policy_id 是这张表中具有不同值的列。
-- 这张表包含 policy id，state 和 fraud score。
-- 
-- Leetcode 保险公司开发了一个 ML 驱动的 预测模型 来检测欺诈索赔的 可能性。因此，他们分配了经验最丰富的理赔员来处理前 5% 被标记 的索赔。
-- 
-- 编写一个解决方案来找出 每个州 索赔的前 5 百分位数。
-- 
-- 返回结果表，以 state 升序 排序，fraud_score 降序 排序，policy_id 升序 排序。
-- 
-- 结果格式如下所示。
-- 
-- 示例 1：
-- 
-- 输入：
-- Fraud 表：
-- +-----------+------------+-------------+
-- | policy_id | state | fraud_score |
-- +-----------+------------+-------------+
-- | 1 | California | 0.92 |
-- | 2 | California | 0.68 |
-- | 3 | California | 0.17 |
-- | 4 | New York | 0.94 |
-- | 5 | New York | 0.81 |
-- | 6 | New York | 0.77 |
-- | 7 | Texas | 0.98 |
-- | 8 | Texas | 0.97 |
-- | 9 | Texas | 0.96 |
-- | 10 | Florida | 0.97 |
-- | 11 | Florida | 0.98 |
-- | 12 | Florida | 0.78 |
-- | 13 | Florida | 0.88 |
-- | 14 | Florida | 0.66 |
-- +-----------+------------+-------------+
-- 输出：
-- +-----------+------------+-------------+
-- | policy_id | state | fraud_score |
-- +-----------+------------+-------------+
-- | 1 | California | 0.92 |
-- | 11 | Florida | 0.98 |
-- | 4 | New York | 0.94 |
-- | 7 | Texas | 0.98 |
-- +-----------+------------+-------------+
-- 解释：
--  - 对于 California 州，只有 ID 为 1 的保单的欺诈分数为 0.92，属于该州的前 5%。
--  - 对于 Florida 州，只有 ID 为 11 的保单的欺诈分数为 0.98，属于该州的前 5%。
--  - 对于 New York 州，只有 ID 为 4 的保单的欺诈分数为 0.94，属于该州的前 5%。
--  - 对于 Texas 州，只有 ID 为 7 的保单的欺诈分数为 0.98，属于该州的前 5%。
-- 输出表以 state 升序排序，fraud_score 降序排序，policy_id 升序排序。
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
