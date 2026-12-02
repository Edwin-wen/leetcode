-- ============================================================================
-- 184. 部门工资最高的员工 - 方法一：等值连接 + 子查询
-- 
-- 【算法思路】
-- 每个部门中工资最高的员工可能存在并列，因此不能只按部门分组后取单个员工，而应先求各部门的最高薪资。
-- 子查询按 departmentId 分组计算 MAX(salary)，再将 Employee 与 Department 等值连接，筛选 (d.id, salary) 命中该部门最高薪资的所有员工。
-- 
-- 【图示推演】
-- Employee 按 departmentId 分组求 MAX(salary)：
--   部门 1 (IT)：MAX = 90000；部门 2 (Sales)：MAX = 80000
-- 连接 Department 后校验 (d.id, e.salary) IN {(1, 90000), (2, 80000)}：
--   (1, Joe, 70000) -> 不匹配；(2, Jim, 90000) -> 命中 (1, 90000)；(5, Max, 90000) -> 命中 (1, 90000)
--   (3, Henry, 80000) -> 命中 (2, 80000)
-- 
-- 【复杂度分析】
--  - 时间复杂度：O(n + d)，分组聚合与等值连接均在线性时间内完成（n 为员工数，d 为部门数）。
--  - 空间复杂度：O(d + n)，用于存储部门最高薪资映射及连接结果。
-- ============================================================================

# Write your MySQL query statement below
SELECT d.name AS department, e.name AS employee, salary
FROM Employee AS e
-- 连接员工表与部门表获取部门名称
JOIN Department AS d ON e.departmentId = d.id
WHERE
    -- 用元组 (d.id, salary) 匹配各部门的最高薪资，自动兼容并列最高的情况
    (d.id, salary) IN (
        -- 子查询按部门分组统计每个部门的最高工资
        SELECT departmentId, MAX(salary)
        FROM Employee
        GROUP BY 1
    );
