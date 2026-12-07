-- ============================================================================
-- 615. 平均工资：部门与公司比较 - 方法一：窗口函数 + DISTINCT 去重
-- 
-- 【题目描述】
-- 表：Salary
-- 
-- +-------------+------+
-- | 列名 | 类型 |
-- +-------------+------+
-- | id | int |
-- | employee_id | int |
-- | amount | int |
-- | pay_date | date |
-- +-------------+------+
-- 在 SQL 中，id 是该表的主键列。
-- 该表的每一行表示一个员工一个月的薪资。
-- employee_id 是来自 Employee 表的外键（reference 列）。
-- 
-- 表： Employee
-- 
-- +---------------+------+
-- | 列名 | 类型 |
-- +---------------+------+
-- | employee_id | int |
-- | department_id | int |
-- +---------------+------+
-- 在 SQL 中，employee_id 是该表的主键列。
-- 该表的每一行表示一个员工所属的部门。
-- 
-- 找出各个部门员工的平均薪资与公司平均薪资之间的比较结果（更高 / 更低 / 相同）。
-- 
-- 以 任意顺序 返回结果表。
-- 
-- 结果格式如下所示。
-- 
-- 示例 1：
-- 
-- 输入：
-- Salary 表:
-- +----+-------------+--------+------------+
-- | id | employee_id | amount | pay_date |
-- +----+-------------+--------+------------+
-- | 1 | 1 | 9000 | 2017/03/31 |
-- | 2 | 2 | 6000 | 2017/03/31 |
-- | 3 | 3 | 10000 | 2017/03/31 |
-- | 4 | 1 | 7000 | 2017/02/28 |
-- | 5 | 2 | 6000 | 2017/02/28 |
-- | 6 | 3 | 8000 | 2017/02/28 |
-- +----+-------------+--------+------------+
-- Employee 表:
-- +-------------+---------------+
-- | employee_id | department_id |
-- +-------------+---------------+
-- | 1 | 1 |
-- | 2 | 2 |
-- | 3 | 2 |
-- +-------------+---------------+
-- 输出：
-- +-----------+---------------+------------+
-- | pay_month | department_id | comparison |
-- +-----------+---------------+------------+
-- | 2017-02 | 1 | same |
-- | 2017-03 | 1 | higher |
-- | 2017-02 | 2 | same |
-- | 2017-03 | 2 | lower |
-- +-----------+---------------+------------+
-- 解释：
-- 在三月，公司的平均工资是 (9000+6000+10000)/3 = 8333.33...
-- 部门 '1' 的平均薪资是 9000，因为该部门只有一个员工，其员工号为 '1'。因为 9000 > 8333.33，所以比较结果为 'higher'
-- 部门 '2' 的平均薪资是（6000 + 10000）/ 2 = 8000，该平均薪资是员工号 '2' 和 '3' 的薪资的平均值。因为 8000 < 8333.33，比较结果为 'lower'。
-- 
-- 根据同样的公式，对于二月份的平均薪资比较，结果为 'same'，因为部门 '1' 和 '2' 都与公司的平均薪资相同，即为 7000。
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
