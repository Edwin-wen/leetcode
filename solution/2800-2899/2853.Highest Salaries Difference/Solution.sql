-- ============================================================================
-- 2853. 最高薪水差异 - 方法一：GROUP BY 分组
-- 
-- 【算法思路】
-- 表内仅含两个部门（Engineering 和 Marketing），先按 department 分组求出各自最高薪资 MAX(salary)。
-- 外层对这两个最高薪资取 MAX(s) - MIN(s)，即自动得到两者的绝对差值，无需额外写 ABS。
-- 
-- 【图示推演】
--   子查询按 department 分组：
--     Engineering -> MAX(salary) = 102000
--     Marketing   -> MAX(salary) = 42000
--   外层：MAX(s) - MIN(s) = 102000 - 42000 = 60000
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n)，扫描一次 Salaries 表并按部门聚合。
-- 空间复杂度：O(1)，仅有两个部门的聚合结果。
-- ============================================================================

# Write your MySQL query statement below
-- 两部门最高薪资之差用 MAX - MIN 直接得到绝对差
SELECT MAX(s) - MIN(s) AS salary_difference
FROM (
    SELECT MAX(salary) AS s
    FROM Salaries
    -- 按部门分组分别求最高薪资
    GROUP BY department
) AS t;
