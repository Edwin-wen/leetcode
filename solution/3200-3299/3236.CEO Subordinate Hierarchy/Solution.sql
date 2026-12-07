-- ============================================================================
-- 3236. 首席执行官下属层级 - 方法一：递归 CTE + 连接
-- 【算法思路】
-- 使用递归 CTE 表 T 从 manager_id IS NULL 的首席执行官（hierarchy_level = 0）出发，不断连接下属并将层级加 1，得到整棵组织树。
-- 另用 CTE 表 P 查出 CEO 的薪资，将 T 与 P 交叉连接并过滤掉 hierarchy_level = 0 的 CEO 本身，计算每位下属与 CEO 的薪资差并按层级与编号升序排序。
-- 【图示推演】
-- Employees 树: CEO(level=0, sal=S0) -> 直接下属(level=1) -> 间接下属(level=2) ...
-- WITH RECURSIVE T: 锚点查询 CEO(level=0) UNION ALL 递推连接 e.manager_id = t.employee_id
-- P: 单独提取 CEO 薪资 S0
-- 主查询: T JOIN P WHERE hierarchy_level != 0 -> 输出 t.salary - p.salary 并按 (3, 1) 排序
-- 【复杂度分析】
-- 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为员工总数。
-- ============================================================================

# Write your MySQL query statement below
WITH RECURSIVE
    T AS (
        SELECT
            employee_id,
            employee_name,
            0 AS hierarchy_level,
            manager_id,
            salary
        FROM Employees
        -- 递归锚点：定位 manager_id 为空的 CEO，层级置为 0
        WHERE manager_id IS NULL
        UNION ALL
        SELECT
            e.employee_id,
            e.employee_name,
            hierarchy_level + 1 AS hierarchy_level,
            e.manager_id,
            e.salary
        FROM T t
        -- 递推部分：向下关联直接下属并将层级加 1
        JOIN Employees e ON t.employee_id = e.manager_id
    ),
    P AS (
        SELECT salary
        FROM Employees
        WHERE manager_id IS NULL
    )
SELECT
    employee_id subordinate_id,
    employee_name subordinate_name,
    hierarchy_level,
    t.salary - p.salary salary_difference
FROM T t
JOIN P p
-- 排除 CEO 本身，仅保留所有直接与间接下属并计算薪资差
WHERE hierarchy_level != 0
ORDER BY 3, 1;
