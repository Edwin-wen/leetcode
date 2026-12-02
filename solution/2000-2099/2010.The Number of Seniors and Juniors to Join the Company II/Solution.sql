-- ============================================================================
-- 2010. 职员招聘人数 II - 方法一：窗口函数 + CTE
-- 
-- 【算法思路】
-- 与 2004 题预算规则一致：总预算 70000，优先按薪资升序录用尽可能多的高级职员（Senior），再用剩余预算按薪资升序录用尽可能多的初级职员（Junior）。
-- 用 CTE s 计算高级职员按薪资升序的窗口累计支出 cur；再用 CTE j 计算初级职员的累计支出并叠加高级职员已用最大预算（若无高级职员入选则取 0）。
-- 最后分别筛选两张 CTE 中满足 cur <= 70000 的 employee_id，用 UNION 合并输出。
-- 
-- 【图示推演】
-- 以 Senior(11:16000, 2:20000, 13:50000)、Junior(1:10000, 9:15000) 为例：
--   CTE s 累计：16000(✓), 36000(✓), 86000(✗)  ==> Senior 入选 {11, 2}，已用 36000
--   CTE j 累计（叠加 36000）：46000(✓), 61000(✓)  ==> Junior 入选 {1, 9}
--   UNION 输出 employee_id：11, 2, 1, 9
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，窗口函数按薪资排序。
-- 空间复杂度：O(n)。
-- ============================================================================

# Write your MySQL query statement below
WITH
    s AS (
        SELECT
            employee_id,
            -- 窗口函数按薪资升序计算高级职员的累计薪资 cur
            SUM(salary) OVER (ORDER BY salary) AS cur
        FROM Candidates
        WHERE experience = 'Senior'
    ),
    j AS (
        SELECT
            employee_id,
            IFNULL(
                -- 查询高级职员在 70000 预算内已花掉的最大总额（无则取 0）
                SELECT MAX(cur)
                FROM s
                WHERE cur <= 70000,
                0
            -- 将高级职员已用额度叠加到初级职员的累计薪资上
            ) + SUM(salary) OVER (ORDER BY salary) AS cur
        FROM Candidates
        WHERE experience = 'Junior'
    )
SELECT employee_id
FROM s
-- 筛选累计支出不超过 70000 的高级职员 ID 并与初级职员结果合并
WHERE cur <= 70000
UNION
SELECT employee_id
FROM j
WHERE cur <= 70000;
