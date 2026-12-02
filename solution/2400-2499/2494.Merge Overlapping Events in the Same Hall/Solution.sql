-- ============================================================================
-- 2494. 合并在同一个大厅重叠的活动 - 方法一：窗口函数分段聚合
-- 【算法思路】
-- 第一步（CTE S）：按 hall_id 分区、start_day 升序，使用窗口函数 MAX(end_day) 计算截至当前行的前缀最大结束日期 cur_max_end_day。
-- 第二步（CTE T）：使用 LAG(cur_max_end_day) 获取上一行的前缀最大结束日期；若当前行的 start_day <= 上一行 cur_max_end_day，说明与前面活动重叠，标记 start = 0，否则说明开启了新区间，标记 start = 1。
-- 第三步（CTE P）：对 start 做分区前缀和 SUM(start) 得到合并后的区间组号 gid，最后按 (hall_id, gid) 分组取 MIN(start_day) 和 MAX(end_day)。
-- 【图示推演】
-- hall 1 按 start_day 排序:
--   [13, 14] -> cur_max=14, prev_max=NULL -> start=1, gid=1
--   [14, 17] -> cur_max=17, 14 <= 14      -> start=0, gid=1
--   [18, 25] -> cur_max=25, 18 >  17      -> start=1, gid=2
-- 按 (hall_id, gid) 聚合 -> (1, 13, 17) 与 (1, 18, 25)。
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，其中 n 为活动行数，窗口函数分区排序耗时 O(n log n)。
-- 空间复杂度：O(n)，中间 CTE 结果集占用 O(n) 空间。
-- ============================================================================

# Write your MySQL query statement below
WITH
    S AS (
        SELECT
            hall_id,
            start_day,
            end_day,
            -- 计算同一大厅按开始日期排序的前缀最大结束日期
            MAX(end_day) OVER (
                PARTITION BY hall_id
                ORDER BY start_day
            ) AS cur_max_end_day
        FROM HallEvents
    ),
    T AS (
        SELECT
            *,
            IF(
                -- 若当前开始日期不超过此前最大结束日期则重叠(0)，否则新开区间(1)
                start_day <= LAG(cur_max_end_day) OVER (
                    PARTITION BY hall_id
                    ORDER BY start_day
                ),
                0,
                1
            ) AS start
        FROM S
    ),
    P AS (
        SELECT
            *,
            -- 对新区间标记求前缀和，为每个合并后的连通区间分配唯一组号 gid
            SUM(start) OVER (
                PARTITION BY hall_id
                ORDER BY start_day
            ) AS gid
        FROM T
    )
SELECT hall_id, MIN(start_day) AS start_day, MAX(end_day) AS end_day
FROM P
GROUP BY hall_id, gid;
