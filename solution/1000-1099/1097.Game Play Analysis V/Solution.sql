-- ============================================================================
-- 1097. 游戏玩法分析 V - 方法一：窗口函数 + 分组统计
-- 
-- 【算法思路】
-- 每名玩家的安装日期 install_dt 即其所有登录记录中最早的 event_date，次日留存率定义为安装次日（DATEDIFF = 1）仍登录的玩家数除以当日安装总人数。
-- 先用窗口函数 MIN(event_date) OVER (PARTITION BY player_id) 为每条记录标出所属玩家的安装日期，再按 install_dt 分组统计去重玩家数及次日登录比例并保留两位小数。
-- 
-- 【图示推演】
-- Activity 记录：
--   player 1: 2016-03-01, 2016-03-02 -> install_dt = 2016-03-01 (次日有登录)
--   player 2: 2017-06-25             -> install_dt = 2017-06-25 (次日未登录)
--   player 3: 2016-03-01, 2016-07-03 -> install_dt = 2016-03-01 (次日未登录)
-- 按 install_dt 分组：
--   2016-03-01: installs=2, 次日留存=1 -> day1_retention = 1/2 = 0.50
--   2017-06-25: installs=1, 次日留存=0 -> day1_retention = 0/1 = 0.00
-- 
-- 【复杂度分析】
-- 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为 Activity 表记录行数。
-- ============================================================================

# Write your MySQL query statement below
WITH
    -- CTE 中通过窗口函数为每位玩家计算最早登录日期 install_dt
    T AS (
        SELECT
            player_id,
            event_date,
            MIN(event_date) OVER (PARTITION BY player_id) AS install_dt
        FROM Activity
    )
SELECT
    install_dt,
    -- 按安装日期分组，统计当日新安装去重玩家数
    COUNT(DISTINCT player_id) AS installs,
    ROUND(
        -- 统计安装后第 1 天仍登录的人数占比并四舍五入到两位小数
        SUM(DATEDIFF(event_date, install_dt) = 1) / COUNT(DISTINCT player_id),
        2
    ) AS day1_retention
FROM T
GROUP BY 1;
