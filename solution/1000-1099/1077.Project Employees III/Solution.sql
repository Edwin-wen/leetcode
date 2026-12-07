-- ============================================================================
-- 1077. 项目员工 III - 方法一：内连接 + 窗口函数 RANK()
-- 【题目描述】
-- 项目表 Project：
-- 
-- +-------------+---------+
-- | Column Name | Type |
-- +-------------+---------+
-- | project_id | int |
-- | employee_id | int |
-- +-------------+---------+
-- (project_id, employee_id) 是这个表的主键（具有唯一值的列的组合）
-- employee_id 是员工表 Employee 的外键（reference 列）
-- 该表的每一行都表明具有 employee_id 的雇员正在处理具有 project_id 的项目。
-- 
-- 员工表 Employee：
-- 
-- +------------------+---------+
-- | Column Name | Type |
-- +------------------+---------+
-- | employee_id | int |
-- | name | varchar |
-- | experience_years | int |
-- +------------------+---------+
-- employee_id 是这个表的主键（具有唯一值的列）
-- 该表的每一行都包含一名雇员的信息。
-- 
-- 编写解决方案，报告在每一个项目中 经验最丰富 的雇员是谁。如果出现经验年数相同的情况，请报告所有具有最大经验年数的员工。
-- 
-- 返回结果表 无顺序要求 。
-- 
-- 结果格式如下示例所示。
-- 
-- 示例 1：
-- 
-- 输入：
-- Project 表：
-- +-------------+-------------+
-- | project_id | employee_id |
-- +-------------+-------------+
-- | 1 | 1 |
-- | 1 | 2 |
-- | 1 | 3 |
-- | 2 | 1 |
-- | 2 | 4 |
-- +-------------+-------------+
-- 
-- Employee 表：
-- +-------------+--------+------------------+
-- | employee_id | name | experience_years |
-- +-------------+--------+------------------+
-- | 1 | Khaled | 3 |
-- | 2 | Ali | 2 |
-- | 3 | John | 3 |
-- | 4 | Doe | 2 |
-- +-------------+--------+------------------+
-- 输出：
-- +-------------+---------------+
-- | project_id | employee_id |
-- +-------------+---------------+
-- | 1 | 1 |
-- | 1 | 3 |
-- | 2 | 1 |
-- +-------------+---------------+
-- 解释：employee_id 为 1 和 3 的员工在 project_id 为 1 的项目中拥有最丰富的经验。在 project_id 为 2 的项目中，employee_id 为 1 的员工拥有最丰富的经验。
-- 
-- 【算法思路】
-- 先将 Project 表与 Employee 表按 employee_id 内连接，获取每个项目中每位员工的工作年限 experience_years。
-- 再利用窗口函数 RANK() OVER (PARTITION BY project_id ORDER BY experience_years DESC) 在每个项目内按工龄降序排名，外层筛选 rk = 1 即可保留所有并列最高工龄员工。
-- 【图示推演】
-- 连接后按 project_id 分区、experience_years 降序打分：
--   project_id=1: (emp=1, exp=3 -> rk=1), (emp=3, exp=3 -> rk=1), (emp=2, exp=2 -> rk=3)
--   project_id=2: (emp=1, exp=3 -> rk=1), (emp=4, exp=2 -> rk=2)
-- 外层 WHERE rk = 1 -> 输出 (1,1), (1,3), (2,1)
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，连接后按项目分区排序；空间复杂度：O(n)。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            *,
            -- 按项目分区、按工作年限降序计算并列排名，最高工龄排名为 1
            RANK() OVER (
                PARTITION BY project_id
                ORDER BY experience_years DESC
            ) AS rk
        FROM Project
        -- 通过 employee_id 内连接员工表获取工龄信息
        JOIN Employee USING (employee_id)
    )
SELECT project_id, employee_id
FROM T
-- 筛出每个项目中工龄并列最高的全部员工
WHERE rk = 1;
