-- ============================================================================
-- 3166. 计算停车费与时长 - 方法一：分组 + 连接
-- 
-- 【算法思路】
-- 使用三个 CTE 分步计算：T 按 (car_id, lot_id) 分组统计每辆车在每个停车场的累计停车秒数；P 用窗口函数 ROW_NUMBER() 按 car_id 分区、停车时长降序排名，标记每辆车停留最久的停车场（rn = 1）。
-- C 按 car_id 分组统计每辆车的总停车费与总停车秒数；最后将 C 与 P 中 rn = 1 的记录左连接，计算每小时平均费用 ROUND(total_fee_paid / (total_seconds / 3600), 2) 并按 car_id 升序输出。
-- 
-- 【图示推演】
-- 示例：某车 car_id=1 在 lot_id=1 停 2 小时、lot_id=2 停 5 小时，总费用 70
--   CTE T：(1, 1, 7200s), (1, 2, 18000s)
--   CTE P：按时长降序排名 -> lot_id=2 的 rn = 1（most_time_lot）
--   CTE C：total_fee_paid = 70, total_seconds = 25200s (7 小时)
--   最终连接：avg_hourly_fee = ROUND(70 / 7, 2) = 10.00, most_time_lot = 2
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，分组聚合与窗口函数排序开销，n 为记录行数。
-- 空间复杂度：O(n)，CTE 中间结果集存储空间。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            car_id,
            lot_id,
            -- 按车和停车场分组，用 TIMESTAMPDIFF 累加停留总秒数
            SUM(TIMESTAMPDIFF(SECOND, entry_time, exit_time)) AS duration
        FROM ParkingTransactions
        GROUP BY 1, 2
    ),
    P AS (
        SELECT
            *,
            -- 按 car_id 分区对停车时长降序编号，rn = 1 即停留最久的停车场
            ROW_NUMBER() OVER (
                PARTITION BY car_id
                ORDER BY duration DESC
            ) AS rn
        FROM T
    ),
    C AS (
        SELECT
            car_id,
            SUM(fee_paid) AS total_fee_paid,
            SUM(TIMESTAMPDIFF(SECOND, entry_time, exit_time)) AS total_seconds
        FROM ParkingTransactions
        GROUP BY car_id
    )
SELECT
    C.car_id,
    C.total_fee_paid,
    -- 将总秒数换算为小时计算每小时均价并保留两位小数
    ROUND(C.total_fee_paid / (C.total_seconds / 3600), 2) AS avg_hourly_fee,
    P.lot_id AS most_time_lot
FROM C
LEFT JOIN P ON C.car_id = P.car_id AND P.rn = 1
ORDER BY C.car_id;
