-- ============================================================================
-- 534. 游戏玩法分析 III - 方法二：隐式自连接 + 分组聚合
-- 
-- 【算法思路】
-- 若数据库版本不支持窗口函数，可将 Activity 表作为 t1 和 t2 进行自连接：将 t1 的每一条记录与同一玩家所有日期不晚于当日的历史记录 t2 配对。
-- 连接谓词写成 WHERE t1.player_id = t2.player_id AND t1.event_date >= t2.event_date，之后按 (t1.player_id, t1.event_date) 分组并对 t2.games_played 求和。
-- 
-- 【图示推演】
-- 示例玩家 1：t1=(1, 2016-05-02) 匹配到 t2=(1, 2016-03-01, 5) 与 t2=(1, 2016-05-02, 6)
-- 按 (t1.player_id, t1.event_date) 分组：SUM(t2.games_played) = 5 + 6 = 11
-- t1=(1, 2017-06-25) 匹配三条记录求和得 12
-- 
-- 【复杂度分析】
--  - 时间复杂度：O(n * k)，其中 k 为单名玩家平均登录天数，同一玩家内需配对历史记录。
--  - 空间复杂度：O(n * k)，连接及分组聚合的中间结果集规模。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    t1.player_id,
    t1.event_date,
    -- 汇总每个日期之前（含当日）的所有历史游戏数
    SUM(t2.games_played) AS games_played_so_far
FROM
    Activity AS t1,
    Activity AS t2
-- 隐式自连接条件：同一玩家且 t2 日期不晚于 t1 日期
WHERE t1.player_id = t2.player_id AND t1.event_date >= t2.event_date
-- 按 t1 的 player_id 与 event_date 分组得出各天累计值
GROUP BY 1, 2;
