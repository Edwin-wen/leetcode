-- ============================================================================
-- 615. 平均工资：部门与公司比较 - 方法一：窗口函数 + DISTINCT 去重
-- 
-- 【算法思路】
-- 将 Salary 与 Employee 连接后，在同一张结果集中同时使用两个窗口函数：
-- AVG(amount) OVER (PARTITION BY pay_date) 计算当月公司平均工资，AVG(amount) OVER (PARTITION BY pay_date, department_id) 计算当月各部门平均工资；随后用 CASE 比较两者大小并用 DISTINCT 去除同月同部门的多员工重复行。
-- 
-- 【图示推演】
-- 2017-03 薪资: 部门1(9000), 部门2(6000, 10000)
--   公司当月均薪 = (9000+6000+10000)/3 = 8333.33
--   部门1 均薪 = 9000  > 8333.33 => higher
--   部门2 均薪 = 8000  < 8333.33 => lower
-- 按 (pay_month, department_id) DISTINCT 去重输出
-- 
-- 【复杂度分析】
-- 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为 Salary 表的行数。
-- ============================================================================

# Write your MySQL query statement below
WITH
    t AS (
        SELECT
            DATE_FORMAT(pay_date, '%Y-%m') AS pay_month,
            department_id,
            -- 使用窗口函数按发薪日期分区计算当月公司平均薪资
            AVG(amount) OVER (PARTITION BY pay_date) AS company_avg_amount,
            -- 按发薪日期和部门分区计算当月该部门平均薪资
            AVG(amount) OVER (PARTITION BY pay_date, department_id) AS department_avg_amount
        FROM Salary AS s
        JOIN Employee AS e ON s.employee_id = e.employee_id
    )
-- 窗口函数保留了明细行，需使用 DISTINCT 对同月同部门结果去重
SELECT DISTINCT
    pay_month,
    department_id,
    CASE
        -- 比较公司均薪与部门均薪，输出 same、higher 或 lower
        WHEN company_avg_amount = department_avg_amount THEN 'same'
        WHEN company_avg_amount < department_avg_amount THEN 'higher'
        ELSE 'lower'
    END AS comparison
FROM t;
