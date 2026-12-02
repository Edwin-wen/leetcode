-- ============================================================================
-- 512. 游戏玩法分析 II - 方法一：联合键子查询匹配
-- 
-- 【算法思路】
-- 由于仅分组无法直接取出与最小日期在同一行的 device_id，先通过子查询按 player_id 分组求出每位玩家的首次登录日期 MIN(event_date)。
-- 外层查询再利用元组 IN 条件 (player_id, event_date) IN (...) 精确匹配回表取出对应的首次登录设备 device_id。
-- 
-- 【图示推演】
-- 子查询结果：{(1, 2016-03-01), (2, 2017-06-25), (3, 2016-03-02)}
-- 回表过滤 Activity 中 (player_id, event_date) 命中的行：
-- (1, 2016-03-01) -> device_id = 2
-- (2, 2017-06-25) -> device_id = 3; (3, 2016-03-02) -> device_id = 1
-- 
-- 【复杂度分析】
-- 时间复杂度 O(n)，空间复杂度 O(n)（取决于 SQL 引擎哈希/索引计划）。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    player_id,
    device_id
FROM Activity
WHERE
    -- 利用联合键 (player_id, event_date) 匹配子查询求得的首登日期
    (player_id, event_date) IN (
        SELECT
            player_id,
            -- 子查询分组求每位玩家最早登录时间
            MIN(event_date) AS event_date
        FROM Activity
        GROUP BY 1
    );
