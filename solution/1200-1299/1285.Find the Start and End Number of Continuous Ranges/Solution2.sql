-- ============================================================================
-- 1285. 找到连续区间的开始和结束数字 - 方法二：编号减行号构造分组键
-- 【算法思路】
-- 对于一段连续递增的整数序列，其数值 log_id 与排序后的行号 ROW_NUMBER() 同步加 1，因此二者的差值 pid = log_id - ROW_NUMBER() 在同一连续区间内保持恒定。
-- 不同连续区间之间存在间隔，差值 pid 必然严格递增且互不相同。
-- 直接按 pid 分组并取 MIN(log_id) 和 MAX(log_id)，即可一次性求得所有连续区间的起止数字。
-- 【图示推演】
-- Logs = [1, 2, 3, 7, 8, 10]：
--   log_id | row_num | pid = log_id - row_num
--     1    |    1    |  0
--     2    |    2    |  0   -> 分组 pid=0: [1, 3]
--     3    |    3    |  0
--     7    |    4    |  3   -> 分组 pid=3: [7, 8]
--     8    |    5    |  3
--    10    |    6    |  4   -> 分组 pid=4: [10, 10]
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，排序并计算行号；空间复杂度：O(n)。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            log_id,
            -- 利用 log_id 减去行号，同一连续区间内差值恒定作为分组键 pid
            log_id - ROW_NUMBER() OVER (ORDER BY log_id) AS pid
        FROM Logs
    )
SELECT MIN(log_id) AS start_id, MAX(log_id) AS end_id
FROM T
-- 按分组键聚合求每段连续区间的起点和终点
GROUP BY pid;
