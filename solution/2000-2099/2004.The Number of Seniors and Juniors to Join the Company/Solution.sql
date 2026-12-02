-- ============================================================================
-- 2004. 职员招聘人数 - 方法一：窗口函数 + CTE
-- 【算法思路】
-- 总预算为 70000 且优先招聘高级员工（Senior）；在同类内部按薪资升序贪心录取，才能使录用人数最大化。
-- 用第一个 CTE s 筛选高级员工，并通过窗口函数 SUM(salary) OVER (ORDER BY salary) 计算按薪资升序的累计支出 cur。
-- 用第二个 CTE j 筛选初级员工，在累计薪资的基础上叠加高级员工实际花掉的最大预算（cur <= 70000 时的 MAX(cur)，若无则为 0），最后用 UNION ALL 分别统计两类满足 cur <= 70000 的人数。
-- 【图示推演】
-- 以 Senior 薪资 [20000, 20000, 50000]、Junior 薪资 [10000, 10000, 40000] 为例：
--   CTE s 累计：20000, 40000, 90000  ==> 录用 2 名 Senior，已用 40000
--   CTE j 累计（叠加 40000）：50000, 60000, 100000  ==> 录用 2 名 Junior
--   UNION ALL 输出：('Senior', 2), ('Junior', 2)
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，窗口函数按薪资排序。
-- 空间复杂度：O(n)。
-- ============================================================================

# Write your MySQL query statement below
WITH
    s AS (
        SELECT
            employee_id,
            -- 窗口函数按薪资升序计算高级员工的累计薪资支出
            SUM(salary) OVER (ORDER BY salary) AS cur
        FROM Candidates
        WHERE experience = 'Senior'
    ),
    j AS (
        SELECT
            employee_id,
            IFNULL(
                -- 获取高级员工在 70000 预算内实际消耗的最大总额（无则取 0）
                SELECT MAX(cur)
                FROM s
                WHERE cur <= 70000,
                0
            -- 将高级员工已用预算叠加到初级员工的累计薪资上
            ) + SUM(salary) OVER (ORDER BY salary) AS cur
        FROM Candidates
        WHERE experience = 'Junior'
    )
SELECT
    'Senior' AS experience,
    COUNT(employee_id) AS accepted_candidates
FROM s
-- 统计累计支出不超过 70000 的高级员工录用人数
WHERE cur <= 70000
UNION ALL
SELECT
    'Junior' AS experience,
    COUNT(employee_id) AS accepted_candidates
FROM j
WHERE cur <= 70000;
