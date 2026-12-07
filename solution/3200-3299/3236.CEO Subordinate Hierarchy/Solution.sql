-- ============================================================================
-- 3236. 首席执行官下属层级 - 方法一：递归 CTE + 连接
-- 【题目描述】
-- 表：Employees
-- 
-- +---------------+---------+
-- | Column Name | Type |
-- +---------------+---------+
-- | employee_id | int |
-- | employee_name | varchar |
-- | manager_id | int |
-- | salary | int |
-- +---------------+---------+
-- employee_id 是这张表的唯一标识符。
-- manager_id 是 employee_id 对应员工的经理。首席执行官的 manager_id 为 NULL。
-- 
-- 编写一个解决方案来找到首席执行官的下属（直接 和 非直接），以及他们在 等级制度中的级别 以及与首席执行官的 薪资差异。结果应该包含下面的列：
-- 
-- 查询结果格式如下所示。
-- 
--  - subordinate_id：下属的 employee_id。
-- 
--  - subordinate_name：下属的名字。
-- 
--  - hierarchy_level：下属在等级制度中的级别（1 表示直接下属，2 表示 他们的直接下属，以此类推。）
-- 
--  - salary_difference：下属与首席执行官的薪资差异。
-- 
-- 返回结果表以 hierarchy_level 升序排序，然后按 subordinate_id 升序排序。
-- 
-- 查询格式如下所示。
-- 
-- 示例：
-- 
-- 输入：
-- 
-- Employees 表：
-- 
-- +-------------+----------------+------------+---------+
-- | employee_id | employee_name | manager_id | salary |
-- +-------------+----------------+------------+---------+
-- | 1 | Alice | NULL | 150000 |
-- | 2 | Bob | 1 | 120000 |
-- | 3 | Charlie | 1 | 110000 |
-- | 4 | David | 2 | 105000 |
-- | 5 | Eve | 2 | 100000 |
-- | 6 | Frank | 3 | 95000 |
-- | 7 | Grace | 3 | 98000 |
-- | 8 | Helen | 5 | 90000 |
-- +-------------+----------------+------------+---------+
-- 
-- 输出：
-- 
-- +----------------+------------------+------------------+-------------------+
-- | subordinate_id | subordinate_name | hierarchy_level | salary_difference |
-- +----------------+------------------+------------------+-------------------+
-- | 2 | Bob | 1 | -30000 |
-- | 3 | Charlie | 1 | -40000 |
-- | 4 | David | 2 | -45000 |
-- | 5 | Eve | 2 | -50000 |
-- | 6 | Frank | 2 | -55000 |
-- | 7 | Grace | 2 | -52000 |
-- | 8 | Helen | 3 | -60000 |
-- +----------------+------------------+------------------+-------------------+
-- 
-- 解释：
-- 
--  - Bob 和 Charlie 是 Alice 的直接下属（首席执行官）因此，hierarchy_level 为 1。
-- 
--  - David 和 Eve 下属于 Bob，而 Frank 和 Grace 下属于 Charlie，因此他们是二级下属（hierarchy_level 为 2）。
-- 
--  - Helen 下属于 Eve，因此 Helen 为三级下属（hierarchy_level 为 3）。
-- 
--  - 薪资差异是相对于 Alice 的薪资 150000 计算的。
-- 
--  - 结果先以 hierarchy_level 升序排序，然后以 subordinate_id 升序排序。
-- 
-- 注意：输出表先以 hierarchy_level 升序排序，然后以 subordinate_id 升序排序。
-- 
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
