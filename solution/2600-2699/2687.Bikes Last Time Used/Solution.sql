-- ============================================================================
-- 2687. 自行车的最后使用时间 - 方法一：分组取最大值
-- 
-- 【算法思路】
-- 每辆自行车可能有多条骑行记录，最近一次被使用的时间即该车所有记录中最大的 end_time。
-- 按 bike_number 分组并聚合计算 MAX(end_time)，最后按 end_time 降序排列即可。
-- 
-- 【图示推演】
-- 示例：W00576 有两条记录，end_time 分别为 12:40 与 14:10：
-- 1. GROUP BY bike_number 将同一辆车的骑行记录归组
-- 2. MAX(end_time) 选出每辆车最晚的归还时间 14:10
-- 3. ORDER BY end_time DESC 按最近使用时间降序输出
-- 
-- 【复杂度分析】
--  - 时间复杂度：O(n log n)，分组聚合与按时间降序排序，n 为 Bikes 表行数。
--  - 空间复杂度：O(n)，用于存储分组结果。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    bike_number,
    -- 取每辆自行车所有骑行记录中最晚的结束时间
    MAX(end_time) AS end_time
FROM Bikes
-- 按自行车编号分组
GROUP BY bike_number
-- 按最近一次使用时间降序排列
ORDER BY end_time DESC;
