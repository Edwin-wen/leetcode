-- ============================================================================
-- 1285. 找到连续区间的开始和结束数字 - 方法一：差分标记 + 前缀和分组
-- 【算法思路】
-- 相邻两行若 log_id 差值为 1，说明它们属于同一连续区间；否则开启了一个新区间。
-- 先用窗口函数 LAG(log_id) 计算与前一行的差值，连续则记 delta = 0，断开则记 delta = 1。
-- 再对 delta 求前缀和得到区间编号 pid，最后按 pid 分组分别取 MIN(log_id) 与 MAX(log_id) 即为各连续区间的起止点。
-- 【图示推演】
-- Logs = [1, 2, 3, 7, 8, 10]：
--   log_id | LAG  | delta | pid (SUM delta)
--     1    | NULL |   1   |  1
--     2    |  1   |   0   |  1   -> 分组 pid=1: [1, 3]
--     3    |  2   |   0   |  1
--     7    |  3   |   1   |  2   -> 分组 pid=2: [7, 8]
--     8    |  7   |   0   |  2
--    10    |  8   |   1   |  3   -> 分组 pid=3: [10, 10]
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，排序与窗口扫描；空间复杂度：O(n)。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            log_id,
            -- 对断开标记 delta 求前缀和，生成连续区间分组编号 pid
            SUM(delta) OVER (ORDER BY log_id) AS pid
        FROM (
            SELECT
                log_id,
                -- 与前一行差值为 1 说明连续（记 0），否则开启新区间（记 1）
                IF((log_id - LAG(log_id) OVER (ORDER BY log_id)) = 1, 0, 1) AS delta
            FROM Logs
        ) AS t
    )
SELECT MIN(log_id) AS start_id, MAX(log_id) AS end_id
FROM T
-- 按区间分组编号聚合，分别取最小值与最大值作为起止数字
GROUP BY pid;
