-- ============================================================================
-- 2988. 最大部门的经理 - 方法一：分组统计 + 等值连接 + 标量子查询
-- 【题目描述】
-- 表： Employees
-- 
-- +-------------+---------+
-- | Column Name | Type |
-- +-------------+---------+
-- | emp_id | int |
-- | emp_name | varchar |
-- | dep_id | int |
-- | position | varchar |
-- +-------------+---------+
-- emp_id 是这张表具有唯一值的列。
-- 这张表包括 emp_id, emp_name, dep_id,和 position。
-- 
-- 查询 最大部门 的 经理 的 名字。当拥有相同数量的员工时，可能会有多个最大部门。
-- 
-- 返回 按照 dep_id 升序 排列的结果表格。
-- 
-- 结果表格的格式如下例所示。
-- 
-- 示例 1:
-- 
-- 输入：
-- Employees table:
-- +--------+----------+--------+---------------+
-- | emp_id | emp_name | dep_id | position |
-- +--------+----------+--------+---------------+
-- | 156 | Michael | 107 | Manager |
-- | 112 | Lucas | 107 | Consultant |
-- | 8 | Isabella | 101 | Manager |
-- | 160 | Joseph | 100 | Manager |
-- | 80 | Aiden | 100 | Engineer |
-- | 190 | Skylar | 100 | Freelancer |
-- | 196 | Stella | 101 | Coordinator |
-- | 167 | Audrey | 100 | Consultant |
-- | 97 | Nathan | 101 | Supervisor |
-- | 128 | Ian | 101 | Administrator |
-- | 81 | Ethan | 107 | Administrator |
-- +--------+----------+--------+---------------+
-- 输出
-- +--------------+--------+
-- | manager_name | dep_id |
-- +--------------+--------+
-- | Joseph | 100 |
-- | Isabella | 101 |
-- +--------------+--------+
-- 解释
--  - 部门 ID 为 100 和 101 的每个部门都有 4 名员工，而部门 107 有 3 名员工。由于部门 100 和 101 都拥有相同数量的员工，它们各自的经理将被包括在内。
-- 输出表格按 dep_id 升序排列。
-- 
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
