-- ============================================================================
-- 512. 游戏玩法分析 II - 方法二：窗口函数 RANK()
-- 
-- 【算法思路】
-- 在 CTE 临时表 T 中使用窗口函数 RANK() OVER (PARTITION BY player_id ORDER BY event_date)，为每位玩家的登录记录按日期升序编号。
-- 由于 (player_id, event_date) 为主键无重复日期，首次登录行的排名 rk 恒为 1，外层筛选 rk = 1 即可直接获取 player_id 与 device_id。
-- 
-- 【图示推演】
-- 按 player_id 分区并按 event_date 排序打标 rk：
-- player=1: (2016-03-01, dev=2, rk=1), (2016-05-02, dev=2, rk=2)
-- player=3: (2016-03-02, dev=1, rk=1), (2018-07-03, dev=4, rk=2)
-- 外层过滤 WHERE rk = 1 -> 输出每位玩家首次登录设备
-- 
-- 【复杂度分析】
-- 时间复杂度 O(n log n)，空间复杂度 O(n)。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            *,
            -- 按 player_id 分区并依登录日期升序计算排名 rk
            RANK() OVER (
                PARTITION BY player_id
                ORDER BY event_date
            ) AS rk
        FROM Activity
    )
SELECT player_id, device_id
FROM T
-- 筛选每名玩家排名第 1 的首次登录记录
WHERE rk = 1;
