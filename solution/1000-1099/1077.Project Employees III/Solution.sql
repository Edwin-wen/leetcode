-- ============================================================================
-- 1077. 项目员工 III - 方法一：内连接 + 窗口函数 RANK()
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
