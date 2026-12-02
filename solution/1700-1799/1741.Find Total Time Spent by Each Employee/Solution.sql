-- ============================================================================
-- 1741. 查找每个员工花费的总时间 - 方法一：分组求和
-- 
-- 【算法思路】
-- 同一员工在同一天可能多次进出办公室，每次停留时长为 out_time - in_time。
-- 按日期 event_day 和员工编号 emp_id 分组（GROUP BY 1, 2），对每组的停留时长求和 SUM(out_time - in_time) 即可得到每位员工每天在办公室花费的总时间。
-- 
-- 【图示推演】
-- Employees 表按 (event_day, emp_id) 分组：
--   (2020-11-28, emp_id=1)：[4..32](28) + [55..200](145) -> total_time = 173
--   (2020-11-28, emp_id=2)：[3..33](30)                   -> total_time = 30
--   (2020-12-03, emp_id=1)：[1..42](41)                   -> total_time = 41
-- 
-- 【复杂度分析】
--  - 时间复杂度：O(N log N)，其中 N 为 Employees 表行数，分组聚合占主导。
--  - 空间复杂度：O(N)，用于分组聚合的哈希或排序缓存。
-- ============================================================================

# Write your MySQL query statement below
-- 汇总每位员工每天的累计停留时长
SELECT event_day AS day, emp_id, SUM(out_time - in_time) AS total_time
FROM Employees
-- 按日期与员工编号联合分组
GROUP BY 1, 2;
