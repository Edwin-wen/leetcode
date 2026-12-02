-- ============================================================================
-- 579. 查询员工的累计薪水 - 方法一：范围窗口 + 子查询排除最近月
-- 
-- 【算法思路】
-- 先通过子查询找出每位员工工作的最大月份 MAX(month)，用 NOT IN 将最近一个月的记录排除。
-- 对剩余月份按员工 id 分区、按 month 升序建立窗口，利用 RANGE 2 PRECEDING 按月份数值范围累加当月及前两个月的薪水。
-- 
-- 【图示推演】
--   员工 1 工资: (m=1, 20), (m=2, 30), (m=3, 40), (m=4, 60)[最近月剔除]
--   m=1: 20               (范围 [-1, 1])
--   m=2: 20+30 = 50       (范围 [0, 2])
--   m=3: 20+30+40 = 90    (范围 [1, 3])  => 按 id 升序、month 降序输出
-- 
-- 【复杂度分析】
-- 时间复杂度 O(N log N)，空间复杂度 O(N)，其中 N 为 Employee 表行数。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    id,
    month,
    -- 使用 RANGE 2 PRECEDING 按月份数值差不超过 2 累加近三个月薪水
    SUM(salary) OVER (
        PARTITION BY id
        ORDER BY month
        RANGE 2 PRECEDING
    ) AS Salary
FROM employee
WHERE
    -- 子查询过滤掉每位员工工作过的最近一个月份
    (id, month) NOT IN (
        SELECT
            id,
            MAX(month)
        FROM Employee
        GROUP BY id
    )
-- 按员工 id 升序、月份 month 降序输出结果
ORDER BY id, month DESC;
