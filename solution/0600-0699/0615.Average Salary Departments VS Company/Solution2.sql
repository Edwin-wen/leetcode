-- ============================================================================
-- 615. 平均工资：部门与公司比较 - 方法二：窗口函数 + GROUP BY 聚合
-- 
-- 【算法思路】
-- 同样先连接 Salary 与 Employee 并通过窗口函数分别求出当月部门均薪与公司均薪。
-- 与方法一使用 DISTINCT 不同，方法二按 (pay_month, department_id) 进行 GROUP BY，由于同月同部门每行的窗口均值完全相同，对其取 AVG 即可等价还原该月部门与公司的均薪并完成比较。
-- 
-- 【图示推演】
-- 2017-03 部门2 两名员工窗口值均相同:
--   行1: dept_avg=8000, comp_avg=8333.33
--   行2: dept_avg=8000, comp_avg=8333.33
-- GROUP BY (2017-03, 2) 后 AVG(dept_avg)=8000 < AVG(comp_avg)=8333.33 => lower
-- 
-- 【复杂度分析】
-- 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为 Salary 表的行数。
-- ============================================================================

# Write your MySQL query statement below
WITH
    S AS (
        SELECT *
        FROM Salary
        JOIN Employee USING (employee_id)
    ),
    T AS (
        SELECT
            DATE_FORMAT(pay_date, '%Y-%m') AS pay_month,
            department_id,
            -- 通过窗口函数计算当月各部门的平均薪资
            AVG(amount) OVER (PARTITION BY pay_date, department_id) AS department_avg,
            -- 通过窗口函数计算当月全公司的平均薪资
            AVG(amount) OVER (PARTITION BY pay_date) AS company_avg
        FROM S
    )
SELECT
    pay_month,
    department_id,
    -- 在分组内利用 AVG 还原唯一的窗口均值并比较大小
    CASE
        WHEN AVG(department_avg) > AVG(company_avg) THEN 'higher'
        WHEN AVG(department_avg) < AVG(company_avg) THEN 'lower'
        ELSE 'same'
    END AS comparison
FROM T
-- 按月份与部门编号分组，合并同一部门的多名员工记录
GROUP BY 1, 2;
