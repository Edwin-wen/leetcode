-- ============================================================================
-- 1731. 每位经理的下属员工数量 - 方法一：自连接 + 分组统计
-- 
-- 【算法思路】
-- 将 Employees 表自连接为下属表 e1 与经理表 e2，连接条件为 e1.reports_to = e2.employee_id。
-- 使用内连接（JOIN）可自动过滤掉没有下属的员工；再按经理 e2.employee_id 分组，统计下属人数 COUNT(1) 与四舍五入后的平均年龄 ROUND(AVG(e1.age))，最后按 employee_id 升序输出。
-- 
-- 【图示推演】
-- 自连接 e1 (下属) JOIN e2 (经理) ON e1.reports_to = e2.employee_id：
--   e1(6, Alice, age=41) -> e2(9, Hercy)
--   e1(4, Bob,   age=36) -> e2(9, Hercy)
-- 按 e2.employee_id=9 分组：reports_count = 2, average_age = ROUND((41+36)/2) = 39
-- 
-- 【复杂度分析】
--  - 时间复杂度：O(N log N)，其中 N 为 Employees 表行数，连接与分组排序占主导。
--  - 空间复杂度：O(N)，用于连接与分组聚合的中间结果。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    e2.employee_id,
    e2.name,
    -- 统计直接向该经理汇报的下属人数
    COUNT(1) AS reports_count,
    -- 计算下属平均年龄并四舍五入取整
    ROUND(AVG(e1.age)) AS average_age
FROM Employees AS e1
-- 自连接匹配下属 e1 与其直属经理 e2
JOIN Employees AS e2 ON e1.reports_to = e2.employee_id
GROUP BY 1
ORDER BY 1;
