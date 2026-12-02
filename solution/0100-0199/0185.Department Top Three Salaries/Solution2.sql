-- ============================================================================
-- 185. 部门工资前三高的所有员工 - 方法二：DENSE_RANK 窗口函数
-- 
-- 【算法思路】
-- 因为并列薪资应共享同一档次且后续名次连续递增（例如 90000、85000、85000、70000 对应的档次分别为 1、2、2、3），必须使用密集排名 DENSE_RANK() 而非 RANK() 或 ROW_NUMBER()。
-- 在 CTE 中按 departmentId 分区、salary 降序计算 DENSE_RANK() AS rk，外层再连接 Department 表并筛选 rk <= 3 即可。
-- 
-- 【图示推演】
-- IT 部门按薪资降序计算 DENSE_RANK()：
--   Max (90000)->rk=1 | Randy (85000)->rk=2 | Joe (85000)->rk=2 | Will (70000)->rk=3 | Janet (69000)->rk=4
-- 外层连接 Department 并筛选 rk <= 3 -> 留下 Max, Randy, Joe, Will
-- 
-- 【复杂度分析】
--  - 时间复杂度：O(n log n)，按部门分区并按薪资排序计算窗口排名（n 为员工数）。
--  - 空间复杂度：O(n)，CTE 临时表及排序缓冲空间。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            *,
            -- 使用 DENSE_RANK 保证并列薪资占同一名次且名次连续不跳跃
            DENSE_RANK() OVER (
                PARTITION BY departmentId
                ORDER BY salary DESC
            ) AS rk
        FROM Employee
    )
SELECT d.name AS Department, t.name AS Employee, salary AS Salary
FROM T AS t
-- 与部门表关联以输出对应的部门名称
JOIN Department AS d ON t.departmentId = d.id
-- 筛选密集排名不超过 3 的所有高收入员工
WHERE rk <= 3;
