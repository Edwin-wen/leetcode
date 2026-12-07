-- ============================================================================
-- 2988. 最大部门的经理 - 方法一：分组统计 + 等值连接 + 标量子查询
-- 【算法思路】
-- 先在公用表表达式 T 中按 dep_id 分组统计各部门的员工总数 cnt。
-- 将 T 与 Employees 表按 dep_id 等值连接并限定职位为 Manager，再通过子查询筛选 cnt 等于最大人数的部门，最后按 dep_id 升序输出。
-- 【图示推演】
-- 1. 聚合表 T：dep_id=100(cnt=3), dep_id=107(cnt=2), dep_id=101(cnt=1)
-- 2. 最大人数子查询：MAX(cnt) = 3
-- 3. 连接 Managers 并过滤 cnt = 3：匹配 (dep_id=100, emp_name='Joseph')
-- 【复杂度分析】
-- 时间复杂度 O(n + d log d)，n 为员工数、d 为部门数；空间复杂度 O(d)。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        -- 统计每个部门的员工总数
        SELECT dep_id, COUNT(1) AS cnt
        FROM Employees
        GROUP BY 1
    )
SELECT emp_name AS manager_name, t.dep_id
FROM T AS t
-- 按部门编号连接并仅保留职位为 Manager 的员工
JOIN Employees AS e ON t.dep_id = e.dep_id AND e.position = 'Manager'
-- 筛选员工数等于全局最大部门人数的记录
WHERE cnt = (SELECT MAX(cnt) FROM T)
ORDER BY 2;
