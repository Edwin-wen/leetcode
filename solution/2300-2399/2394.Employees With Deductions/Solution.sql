-- ============================================================================
-- 2394. 开除员工 - 方法一：CTE 分组聚合 + 左连接
-- 【算法思路】
-- 每位员工在 Logs 中的每次打卡需先计算秒数差，除以 60 后向上取整得到该工作段的分钟数，再按 employee_id 分组求和并除以 60 换算为总工时（小时）。
-- 使用 LEFT JOIN 将 Employees 表与聚合结果 T 连接，利用 IFNULL(tot, 0) 处理完全没有打卡记录的员工，筛选总工时小于 needed_hours 的员工。
-- 【图示推演】
-- 工作段时长换算示例：
--   in_time = 09:00:00, out_time = 09:51:02 -> 3062 秒 -> CEILING(3062/60) = 52 分钟
--   按 employee_id 汇总所有分钟后除以 60 得到总小时数 tot
--   LEFT JOIN Employees 后若无日志则 IFNULL(tot, 0) = 0 < needed_hours，保留该员工
-- 【复杂度分析】
-- 时间复杂度：O(n + m)，其中 n、m 分别为 Employees 和 Logs 表的行数。
-- 空间复杂度：O(n)，用于存储按员工分组聚合的临时 CTE 表。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            employee_id,
            -- 每段打卡秒数除以 60 向上取整得分钟数，汇总后再除以 60 转为小时
            SUM(ceiling(TIMESTAMPDIFF(second, in_time, out_time) / 60)) / 60 AS tot
        FROM Logs
        GROUP BY employee_id
    )
SELECT employee_id
FROM Employees
LEFT JOIN T USING (employee_id)
-- 左连接后将无打卡记录视为 0 小时，筛选未达标员工
WHERE IFNULL(tot, 0) < needed_hours;
