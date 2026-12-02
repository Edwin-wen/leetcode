-- ============================================================================
-- 1468. 计算税后工资 - 方法一：分组聚合 + 连接查询
-- 【算法思路】
-- 每个员工的税率取决于所在公司的最高工资，因此先按 company_id 分组求出各公司的最高工资 top。
-- 将原表 Salaries 与该临时结果表按 company_id 连接，使用 CASE WHEN 按阈值 1000 和 10000 分别乘以 1、0.76 或 0.51，最后用 ROUND 四舍五入取整。
-- 【图示推演】
-- 公司 1 最高工资 top = 21300 (> 10000) -> 税率 49%，税后系数 0.51
-- 员工 Tony(2000) -> ROUND(2000 * 0.51) = 1020
-- 员工 Pronub(21300) -> ROUND(21300 * 0.51) = 10863
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，空间复杂度：O(n)，其中 n 为员工记录数。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    s.company_id,
    employee_id,
    employee_name,
    ROUND(
        CASE
            WHEN top < 1000 THEN salary
            -- 最高工资在 [1000, 10000] 时税率 24%，税后保留 76%
            WHEN top >= 1000 AND top <= 10000 THEN salary * 0.76
            -- 最高工资超过 10000 时税率 49%，税后保留 51%
            ELSE salary * 0.51
        END
    ) AS salary
FROM Salaries AS s
JOIN (
    SELECT company_id, MAX(salary) AS top
    FROM Salaries
    -- 子查询按公司分组计算每家公司的最高工资 top
    GROUP BY company_id
) AS t
    ON s.company_id = t.company_id;
