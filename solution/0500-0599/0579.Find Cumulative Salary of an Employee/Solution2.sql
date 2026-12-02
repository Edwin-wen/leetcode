-- ============================================================================
-- 579. 查询员工的累计薪水 - 方法二：范围窗口 + RANK 过滤最近月
-- 
-- 【算法思路】
-- 在 CTE 中同时使用两个窗口函数：RANGE 2 PRECEDING 计算按月份值向前推 2 个月的 3 月累计薪水，
-- 以及 RANK() OVER (PARTITION BY id ORDER BY month DESC) 标记每位员工的月份倒序排名。
-- 外层只需过滤 rk > 1 即可剔除每个员工最近一个月的记录。
-- 
-- 【图示推演】
--   员工 1 在 CTE 中: (m=4, sum=130, rk=1), (m=3, sum=90, rk=2), ...
--   过滤 WHERE rk > 1 -> 剔除 m=4
--   保留 (m=3, 90), (m=2, 50), (m=1, 20) 并按 id ASC, month DESC 排序
-- 
-- 【复杂度分析】
-- 时间复杂度 O(N log N)，空间复杂度 O(N)，其中 N 为 Employee 表行数。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            id,
            month,
            -- 按月份数值范围向前回溯 2 个月统计三个月累计工资
            SUM(salary) OVER (
                PARTITION BY id
                ORDER BY month
                RANGE 2 PRECEDING
            ) AS salary,
            -- 按月份倒序给每个员工的工作月份排名，rk=1 即为最近一个月
            RANK() OVER (
                PARTITION BY id
                ORDER BY month DESC
            ) AS rk
        FROM Employee
    )
SELECT id, month, salary
FROM T
-- 仅保留 rk > 1 的非最近月份记录并按要求排序输出
WHERE rk > 1
ORDER BY 1, 2 DESC;
