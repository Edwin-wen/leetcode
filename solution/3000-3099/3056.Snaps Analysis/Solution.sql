-- ============================================================================
-- 3056. 快照分析 - 方法一：等值连接 + 分组求和
-- 
-- 【算法思路】
-- 活动记录表 Activities 与用户年龄段表 Age 通过 user_id 关联。
-- 先按 user_id 将两表等值连接，再按 age_bucket 分组汇总各年龄段在 send 与 open 上的总耗时，
-- 分别除以该年龄段总耗时并乘以 100，使用 ROUND 四舍五入保留两位小数。
-- 
-- 【图示推演】
-- 连接后按 age_bucket 分组：
--   21-25 组：send 耗时 4.50，open 耗时 3.50，总计 8.00
--     send_perc = round(100 * 4.50 / 8.00, 2) = 56.25
--     open_perc = round(100 * 3.50 / 8.00, 2) = 43.75
-- 缺失某一活动类型时按 0 处理，确保两列均有数值。
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n + m)，其中 n、m 分别为两表行数，哈希连接与分组聚合均为线性。
-- 空间复杂度：O(n + m)，存储连接及分组中间结果。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    age_bucket,
    -- 条件聚合分别统计 send 与 open 耗时并计算百分比
    ROUND(100 * SUM(IF(activity_type = 'send', time_spent, 0)) / SUM(time_spent), 2) AS send_perc,
    ROUND(100 * SUM(IF(activity_type = 'open', time_spent, 0)) / SUM(time_spent), 2) AS open_perc
FROM Activities
-- 按 user_id 关联活动表与年龄段表并按年龄段分组
JOIN Age USING (user_id)
GROUP BY 1;
