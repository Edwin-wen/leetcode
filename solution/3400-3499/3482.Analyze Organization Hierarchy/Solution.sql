-- ============================================================================
-- 3482. 分析组织层级 - 方法一：树形层级遍历 / 递归 CTE
-- 【算法思路】
-- 员工与经理的汇报关系构成一棵以 CEO（manager_id 为空）为根的有根树，需要统计每个节点的深度（level）、子树下属数量（team_size）和子树总薪资（budget）。
-- 自上而下从 CEO（层级 1）逐层向下确定每位员工的层级；随后自下而上（或通过递归展开所有祖先-后代关系）将每个节点的团队人数与薪资累加给其所有上级经理。
-- 最后按 level 升序、budget 降序、employee_name 升序输出结果。
-- 【图示推演】
-- 假设组织树为：CEO(1, 薪资100) -> 经理A(2, 薪资80) -> 员工B(3, 薪资50)：
--   1. 层级计算：CEO level=1, 经理A level=2, 员工B level=3
--   2. 自底向上汇总：
--      - 员工B：team_size=0, budget=50 -> 回传给经理A
--      - 经理A：team_size=1, budget=80+50=130 -> 回传给CEO
--      - CEO ：team_size=2, budget=100+130=230
--   3. 按 (level ASC, budget DESC, employee_name ASC) 排序输出。
-- 【复杂度分析】
-- 时间复杂度：O(n * h + n log n)，其中 n 为员工数，h 为组织树高度，排序耗时 O(n log n)。
-- 空间复杂度：O(n * h)（SQL 递归 CTE 存储祖先-后代对）或 O(n)（Python 字典按层汇总）。
-- 
-- 【语言实现说明】
-- MySQL 版本使用 WITH RECURSIVE 自底向上沿 manager_id 链追溯每位员工的所有祖先经理，同时得到每位员工的层级与各经理的下属聚合。
-- ============================================================================

# Write your MySQL query statement below
WITH RECURSIVE
    -- 递归 CTE：每名员工沿 manager_id 向上追溯，同时累计向上跳数 level
    level_cte AS (
        SELECT employee_id, manager_id, 1 AS level, salary FROM Employees
        UNION ALL
        SELECT a.employee_id, b.manager_id, level + 1, a.salary
        FROM level_cte a
        JOIN Employees b ON b.employee_id = a.manager_id
    ),
    employee_with_level AS (
        SELECT a.employee_id, a.employee_name, a.salary, b.level
        FROM
            Employees a,
            -- 当追溯到 manager_id IS NULL（CEO）时，对应的跳数即为该员工的组织层级
            (SELECT employee_id, level FROM level_cte WHERE manager_id IS NULL) b
        WHERE a.employee_id = b.employee_id
    )
SELECT
    a.employee_id,
    a.employee_name,
    a.level,
    COALESCE(b.team_size, 0) AS team_size,
    a.salary + COALESCE(b.budget, 0) AS budget
FROM employee_with_level a
LEFT JOIN (
    -- 按 manager_id 分组统计所有直接和间接下属人数与下属薪资总和
    SELECT manager_id AS employee_id, COUNT(*) AS team_size, SUM(salary) AS budget
    FROM level_cte
    WHERE manager_id IS NOT NULL
    GROUP BY manager_id
) b
    ON a.employee_id = b.employee_id
ORDER BY level, budget DESC, employee_name;
