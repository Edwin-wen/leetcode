-- ============================================================================
-- 3126. 服务器利用时间 - 方法一：运行深度栈式配对
-- 【算法思路】
-- 同一台服务器的 start 与 stop 记录可能嵌套（后启用的会话先停止），类似括号匹配。
-- 在 CTE T 中按 server_id 分区、按时间排序计算前缀深度 depth（start 记 +1，stop 记 -1）。
-- 每条 start 记录与其后第一条同服务器、且深度恰好为 s.depth - 1 的 stop 记录配对成一段完整运行区间，累加所有区间的秒数后整除 86400 向下取整为天数。
-- 【图示推演】
-- 示例（同台服务器嵌套启停）：
-- t1 start (depth=1) -> t2 start (depth=2) -> t3 stop (depth=1) -> t4 stop (depth=0)
-- 配对结果：t2(d=2) 配首个其后 d=1 的 t3；t1(d=1) 配首个其后 d=0 的 t4
-- 将 (t3 - t2) + (t4 - t1) 秒数求和并 FLOOR(总秒数 ╱ 86400) 得总运行整天数。
-- 【复杂度分析】
-- 时间复杂度：O(N log N)，其中 N 为日志行数，用于窗口排序与区间自连接聚合。
-- 空间复杂度：O(N)，用于存储带深度标记的中间表 T。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            server_id,
            status_time,
            session_status,
            -- 按服务器分区累计启停深度（start 为 +1，stop 为 -1）
            SUM(IF(session_status = 'start', 1, -1)) OVER (
                PARTITION BY server_id
                ORDER BY status_time, session_status
                ROWS BETWEEN UNBOUNDED PRECEDING AND CURRENT ROW
            ) AS depth
        FROM Servers
    )
-- 累加所有配对区间的运行秒数并向下取整为整天数
SELECT FLOOR(SUM(TIMESTAMPDIFF(SECOND, start_time, stop_time)) / 86400) AS total_uptime_days
FROM (
    SELECT
        s.status_time AS start_time,
        -- 取每条 start 之后最早出现的匹配 stop 时间
        MIN(t.status_time) AS stop_time
    FROM T AS s
    JOIN T AS t
        ON s.server_id = t.server_id
        AND t.session_status = 'stop'
        -- 栈式配对条件：目标 stop 的深度须恰好比当前 start 少 1
        AND t.depth = s.depth - 1
        AND t.status_time > s.status_time
    WHERE s.session_status = 'start'
    GROUP BY s.server_id, s.status_time
) AS p;
