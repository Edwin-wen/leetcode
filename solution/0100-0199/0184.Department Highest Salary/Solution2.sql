-- ============================================================================
-- 184. 部门工资最高的员工 - 方法二：等值连接 + 窗口函数
-- 
-- 【题目描述】
-- 表： Employee
-- 
-- +--------------+---------+
-- | 列名 | 类型 |
-- +--------------+---------+
-- | id | int |
-- | name | varchar |
-- | salary | int |
-- | departmentId | int |
-- +--------------+---------+
-- 在 SQL 中，id是此表的主键。
-- departmentId 是 Department 表中 id 的外键（在 Pandas 中称为 join key）。
-- 此表的每一行都表示员工的 id、姓名和工资。它还包含他们所在部门的 id。
-- 
-- 表： Department
-- 
-- +-------------+---------+
-- | 列名 | 类型 |
-- +-------------+---------+
-- | id | int |
-- | name | varchar |
-- +-------------+---------+
-- 在 SQL 中，id 是此表的主键列。
-- 此表的每一行都表示一个部门的 id 及其名称。
-- 
-- 查找出每个部门中薪资最高的员工。
-- 
-- 按 任意顺序 返回结果表。
-- 
-- 查询结果格式如下例所示。
-- 
-- 示例 1:
-- 
-- 输入：
-- Employee 表:
-- +----+-------+--------+--------------+
-- | id | name | salary | departmentId |
-- +----+-------+--------+--------------+
-- | 1 | Joe | 70000 | 1 |
-- | 2 | Jim | 90000 | 1 |
-- | 3 | Henry | 80000 | 2 |
-- | 4 | Sam | 60000 | 2 |
-- | 5 | Max | 90000 | 1 |
-- +----+-------+--------+--------------+
-- Department 表:
-- +----+-------+
-- | id | name |
-- +----+-------+
-- | 1 | IT |
-- | 2 | Sales |
-- +----+-------+
-- 输出：
-- +------------+----------+--------+
-- | Department | Employee | Salary |
-- +------------+----------+--------+
-- | IT | Jim | 90000 |
-- | Sales | Henry | 80000 |
-- | IT | Max | 90000 |
-- +------------+----------+--------+
-- 解释：Max 和 Jim 在 IT 部门的工资都是最高的，Henry 在销售部的工资最高。
-- 
-- 【算法思路】
-- 将 Employee 与 Department 连接后，使用窗口函数 RANK() OVER (PARTITION BY d.name ORDER BY salary DESC) 按部门分区并按薪资降序排名。
-- RANK() 对相同薪资赋予相同的名次，因此同一部门内并列最高薪资的员工名次均为 1；外层查询筛选 rk = 1 即可一次性取出全部最高薪员工。
-- 
-- 【图示推演】
-- 窗口排序 (PARTITION BY dept ORDER BY salary DESC)：
--   IT 部门：   Jim (90000, rk=1), Max (90000, rk=1), Joe (70000, rk=3)
--   Sales 部门：Henry (80000, rk=1), Sam (60000, rk=2)
-- 筛选 rk = 1 -> 输出 (IT, Jim, 90000), (IT, Max, 90000), (Sales, Henry, 80000)
-- 
-- 【复杂度分析】
--  - 时间复杂度：O(n log n)，窗口函数按部门与薪资排序（n 为员工数）。
--  - 空间复杂度：O(n)，CTE 与窗口计算所需缓冲空间。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            d.name AS department,
            e.name AS employee,
            salary,
            -- 使用 RANK() 按部门分区、薪资降序生成排名，同薪者并列同一名次
            RANK() OVER (
                PARTITION BY d.name
                ORDER BY salary DESC
            ) AS rk
        FROM Employee AS e
        -- 连接部门表以便直接输出部门名称
        JOIN Department AS d ON e.departmentId = d.id
    )
SELECT department, employee, salary
FROM T
-- 仅保留各部门排名第 1 的所有员工
WHERE rk = 1;
