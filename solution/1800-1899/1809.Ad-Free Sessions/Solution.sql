-- ============================================================================
-- 1809. 没有广告的剧集 - 方法一：子查询 + 连接排除
-- 
-- 【算法思路】
-- 先将 Playback 与 Ads 按相同 customer_id 且广告时间落在 [start_time, end_time] 闭区间内做内连接，
-- 筛选出所有播放期间出现过广告的 session_id；
-- 外层查询再从 Playback 中选出不在该子查询结果中的 session_id 即可。
-- 
-- 【图示推演】
-- Playback: session 1 (user 1, [1, 5]), session 2 (user 1, [15, 23])
-- Ads: ad 1 (user 1, t=5) -> 命中 session 1
-- 子查询返回: {1}
-- 外层 NOT IN 过滤 -> 返回 session 2。
-- 
-- 【复杂度分析】
-- 时间复杂度：O(m * n) 最坏（依赖索引优化连接），m、n 为两表行数。
-- 空间复杂度：O(m)，存储子查询命中的会话集合。
-- ============================================================================

# Write your MySQL query statement below
SELECT session_id
FROM Playback
WHERE
    -- 排除播放期间出现过广告的剧集
    session_id NOT IN (
        SELECT session_id
        FROM Playback AS p
        JOIN Ads AS a
            -- 同一用户且广告时间戳落在播放起止闭区间内视为命中
            ON p.customer_id = a.customer_id AND a.timestamp BETWEEN p.start_time AND p.end_time
    );
