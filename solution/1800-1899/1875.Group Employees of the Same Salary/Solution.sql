-- ============================================================================
-- 1875. 将工资相同的雇员分组 - 方法一：分组过滤 + 窗口函数排名
-- 
-- 【算法思路】
-- 先按 salary 分组并用 HAVING COUNT(1) > 1 筛选出至少有两名雇员的工资集合 S，过滤掉工资唯一的雇员。
-- 对 S 中的不重复工资按升序使用 ROW_NUMBER() 生成连续的 team_id，再与 Employees 表按 salary 内连接并按 team_id、employee_id 排序。
-- 
-- 【图示推演】
-- Employees: (2,3000), (3,3000), (7,7400), (8,6100), (9,7400)
-- CTE S (人数>1的工资): 3000, 7400  (6100仅1人被过滤)
-- CTE T (按工资升序编号): (3000 -> team_id=1), (7400 -> team_id=2)
-- JOIN 结果: (2,3000,1), (3,3000,1), (7,7400,2), (9,7400,2)
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，空间复杂度：O(n)，其中 n 为 Employees 表记录数。
-- ============================================================================

# Write your MySQL query statement below
WITH
    S AS (
        SELECT salary
        FROM Employees
        GROUP BY salary
        -- 仅保留至少有 2 名雇员的相同工资
        HAVING COUNT(1) > 1
    ),
    T AS (
        -- 对有效工资按升序分配连续的组号 team_id
        SELECT salary, ROW_NUMBER() OVER (ORDER BY salary) AS team_id
        FROM S
    )
SELECT e.*, t.team_id
FROM Employees AS e
-- 将雇员表与有效分组表按工资内连接，自动排除无组雇员
JOIN T AS t ON e.salary = t.salary
-- 按第 4 列 team_id 和第 1 列 employee_id 升序排列
ORDER BY 4, 1;
