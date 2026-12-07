-- ============================================================================
-- 2984. 找到每座城市的高峰通话小时 - 方法一：分组统计 + 窗口函数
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
