-- ============================================================================
-- 1661. 每台机器的进程平均运行时间 - 方法一：分组统计（CASE WHEN）
-- 
-- 【算法思路】
-- 每台机器的每个进程都成对包含一条 start 记录和一条 end 记录，单进程耗时为 end - start。
-- 按 machine_id 分组，使用 CASE WHEN 将 start 的时间戳取负、end 的时间戳取正。
-- 由于每个进程对应 2 行记录，直接求 AVG 得到的是总耗时除以 2 倍进程数，因此需乘以 2 并保留 3 位小数。
-- 
-- 【图示推演】
--   机器 0：进程 0 (start=0.712, end=1.520)，进程 1 (start=3.140, end=4.120)
--   带符号值：[-0.712, +1.520, -3.140, +4.120]，总和 = 1.788，共 4 行
--   AVG * 2 = (1.788 / 4) * 2 = 1.788 / 2 = 0.894
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n)，全表扫描并按 machine_id 分组聚合。
-- 空间复杂度：O(m)，其中 m 为不同机器数量。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    machine_id,
    ROUND(
        AVG(
            CASE
                -- start 时间戳取负、end 时间戳取正，求和即总运行时间
                WHEN activity_type = 'start' THEN -timestamp
                ELSE timestamp
            END
        -- 每个进程占 2 行记录，AVG 乘以 2 即为单进程平均耗时
        ) * 2,
        3
    ) AS processing_time
FROM Activity
GROUP BY 1;
