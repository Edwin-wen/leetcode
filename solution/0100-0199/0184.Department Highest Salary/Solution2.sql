-- ============================================================================
-- 184. 部门工资最高的员工 - 方法二：等值连接 + 窗口函数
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
