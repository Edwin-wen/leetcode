-- ============================================================================
-- 1076. 项目员工II - 方法二：分组聚合 + 窗口函数 RANK()
-- 【题目描述】
-- 表：Project
-- 
-- +-------------+---------+
-- | Column Name | Type |
-- +-------------+---------+
-- | project_id | int |
-- | employee_id | int |
-- +-------------+---------+
-- (project_id, employee_id) 是该表的主键(具有唯一值的列的组合)。
-- employee_id 是该表的外键(reference 列)。
-- 该表的每一行都表明 employee_id 的雇员正在处理 Project 表中 project_id 的项目。
-- 
-- 表：Employee
-- 
-- +------------------+---------+
-- | Column Name | Type |
-- +------------------+---------+
-- | employee_id | int |
-- | name | varchar |
-- | experience_years | int |
-- +------------------+---------+
-- employee_id 是该表的主键(具有唯一值的列)。
-- 该表的每一行都包含一名雇员的信息。
-- 
-- 编写一个解决方案来报告所有拥有最多员工的 项目。
-- 
-- 以 任意顺序 返回结果表。
-- 
-- 返回结果格式如下所示。
-- 
-- 示例 1：
-- 
-- 输入：
-- Project table:
-- +-------------+-------------+
-- | project_id | employee_id |
-- +-------------+-------------+
-- | 1 | 1 |
-- | 1 | 2 |
-- | 1 | 3 |
-- | 2 | 1 |
-- | 2 | 4 |
-- +-------------+-------------+
-- Employee table:
-- +-------------+--------+------------------+
-- | employee_id | name | experience_years |
-- +-------------+--------+------------------+
-- | 1 | Khaled | 3 |
-- | 2 | Ali | 2 |
-- | 3 | John | 1 |
-- | 4 | Doe | 2 |
-- +-------------+--------+------------------+
-- 输出：
-- +-------------+
-- | project_id |
-- +-------------+
-- | 1 |
-- +-------------+
-- 解释：
-- 第一个项目有3名员工，第二个项目有2名员工。
-- 
-- 【算法思路】
-- 在 CTE 中按 project_id 分组后，使用窗口函数 RANK() OVER (ORDER BY COUNT(employee_id) DESC) 按员工数降序排名。
-- 员工数并列最多的项目都会获得排名 rk = 1，外层查询直接过滤 WHERE rk = 1 即可。
-- 【图示推演】
-- CTE 分组并按人数降序 RANK()：
--   project_id=1 (3人) -> rk=1
--   project_id=3 (3人) -> rk=1
--   project_id=2 (2人) -> rk=3
-- 外层 WHERE rk = 1 -> 输出 project_id = 1, 3
-- 【复杂度分析】
-- 时间复杂度：O(n + k log k)，分组计数后对 k 个项目按人数排序；空间复杂度：O(k)。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            project_id,
            -- 按项目员工数降序计算并列排名，最多人数的项目排名为 1
            RANK() OVER (ORDER BY COUNT(employee_id) DESC) AS rk
        FROM Project
        GROUP BY 1
    )
SELECT project_id
FROM T
-- 仅保留排名为 1 的所有项目
WHERE rk = 1;
