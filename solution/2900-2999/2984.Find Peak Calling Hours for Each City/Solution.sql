-- ============================================================================
-- 2984. 找到每座城市的高峰通话小时 - 方法一：分组统计 + 窗口函数
-- 
-- 【题目描述】
-- 表： Calls
-- 
-- +--------------+----------+
-- | Column Name | Type |
-- +--------------+----------+
-- | caller_id | int |
-- | recipient_id | int |
-- | call_time | datetime |
-- | city | varchar |
-- +--------------+----------+
-- (caller_id, recipient_id, call_time) 是该表的主键(具有唯一值的列)。
-- 每一行包含 caller id, recipient id, call time,和 city。
-- 
-- 编写一个查询，找到每个 city 的 高峰 通话 小时。如果 多个小时 有 相同 数量的通话，则所有这些小时都将被视为该特定城市的 高峰小时。
-- 
-- 按照 高峰小时 和 city 按 降序 排序返回结果表。
-- 
-- 结果格式如下例所示。
-- 
-- 示例 1:
-- 
-- 输入：
-- Calls table:
-- +-----------+--------------+---------------------+----------+
-- | caller_id | recipient_id | call_time | city |
-- +-----------+--------------+---------------------+----------+
-- | 8 | 4 | 2021-08-24 22:46:07 | Houston |
-- | 4 | 8 | 2021-08-24 22:57:13 | Houston |
-- | 5 | 1 | 2021-08-11 21:28:44 | Houston |
-- | 8 | 3 | 2021-08-17 22:04:15 | Houston |
-- | 11 | 3 | 2021-08-17 13:07:00 | New York |
-- | 8 | 11 | 2021-08-17 14:22:22 | New York |
-- +-----------+--------------+---------------------+----------+
-- 输出：
-- +----------+-------------------+-----------------+
-- | city | peak_calling_hour | number_of_calls |
-- +----------+-------------------+-----------------+
-- | Houston | 22 | 3 |
-- | New York | 14 | 1 |
-- | New York | 13 | 1 |
-- +----------+-------------------+-----------------+
-- 解释：
-- 对于 Houston：
--  - 高峰小时是 22:00，总共记录了 3 次通话。
-- 对于 New York：
--  - 13:00 和 14:00 都有相同数量的通话，因此这两个小时都被视为高峰小时。
-- 输出表按照高峰小时和城市按降序排序。
-- 
-- 【算法思路】
-- 先在子查询中按 city 与 HOUR(call_time) 分组，使用 COUNT(1) 统计每座城市在每个小时的通话次数 cnt。
-- 再使用窗口函数 RANK() OVER (PARTITION BY city ORDER BY cnt DESC) 对每座城市的各小时按通话次数降序排名（并列最高均得 rk = 1）。
-- 外层筛选 rk = 1 的记录，按高峰小时降序、城市名降序输出。
-- 
-- 【图示推演】
-- 以 Houston 22 点 2 次、10 点 1 次为例：
--   分组统计：(Houston, h=22, cnt=2), (Houston, h=10, cnt=1)
--   窗口排名：rk=1 -> (Houston, 22, 2)；rk=2 -> (Houston, 10, 1)
--   过滤 rk = 1 并按 peak_calling_hour DESC, city DESC 排序输出
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，分组聚合与窗口排序耗时 O(n log n)。
-- 空间复杂度：O(n)，临时表存储城市-小时聚合结果。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            *,
            -- 按城市分区并按通话次数降序排名，RANK() 保证并列高峰小时均保留为 1
            RANK() OVER (
                PARTITION BY city
                ORDER BY cnt DESC
            ) AS rk
        FROM (
            SELECT
                city,
                -- 提取通话时间的小时部分并按 (city, hour) 分组计数
                HOUR(call_time) AS h,
                COUNT(1) AS cnt
            FROM Calls
            GROUP BY 1, 2
        ) AS t
    )
SELECT city, h AS peak_calling_hour, cnt AS number_of_calls
FROM T
-- 筛选每座城市排名第一的高峰小时并按要求降序排列
WHERE rk = 1
ORDER BY 2 DESC, 1 DESC;
