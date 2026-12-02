-- ============================================================================
-- 2298. 周末任务计数 - 方法一：WEEKDAY() 函数
-- 
-- 【算法思路】
-- MySQL 中 WEEKDAY(date) 将周一到周日依次映射为 0 到 6，其中周六对应 5、周日对应 6。
-- 对全表做一次条件求和：WEEKDAY(submit_date) IN (5, 6) 为真时计入周末任务数 weekend_cnt，否则计入工作日任务数 working_cnt。
-- 
-- 【图示推演】
-- 以 Tasks 中 6 条记录为例：
--   2022-06-13(周一,0), 06-14(周二,1), 06-15(周三,2) -> 均 NOT IN (5,6), working_cnt = 3
--   2022-06-18(周六,5), 06-19(周日,6), 06-19(周日,6) -> 均 IN (5,6), weekend_cnt = 3
--   输出：weekend_cnt = 3, working_cnt = 3。
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n)，扫描一次 Tasks 表并聚合，其中 n 为表行数。
-- 空间复杂度：O(1)，仅输出一行汇总结果。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    -- WEEKDAY 返回 5(周六) 或 6(周日) 时计入周末任务数，其余计入工作日任务数
    SUM(WEEKDAY(submit_date) IN (5, 6)) AS weekend_cnt,
    SUM(WEEKDAY(submit_date) NOT IN (5, 6)) AS working_cnt
FROM Tasks;
