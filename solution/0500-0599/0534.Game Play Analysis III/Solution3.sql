-- ============================================================================
-- 534. 游戏玩法分析 III - 方法三：显式 JOIN 自连接 + 分组聚合
-- 
-- 【算法思路】
-- 整体语义与方法二完全一致，将 Activity 表自连接后按玩家与日期分组统计截止当日的游戏总数。
-- 区别在于使用标准 ANSI JOIN ... ON 语法替代隐式逗号连接，将关联谓词 t1.player_id = t2.player_id AND t1.event_date >= t2.event_date 放入 ON 子句，逻辑更清晰。
-- 
-- 【图示推演】
-- t1 JOIN t2 ON 同玩家且 t1.event_date >= t2.event_date：
-- (1, 2016-03-01) -> 匹配 1 行 -> SUM = 5
-- (1, 2016-05-02) -> 匹配 2 行 -> SUM = 11
-- (1, 2017-06-25) -> 匹配 3 行 -> SUM = 12
-- 
-- 【复杂度分析】
--  - 时间复杂度：O(n * k)，其中 k 为单名玩家平均记录条数。
--  - 空间复杂度：O(n * k)，取决于自连接产生的中间配对行数。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    t1.player_id,
    t1.event_date,
    -- 对匹配到的历史与当日游戏数求和
    SUM(t2.games_played) AS games_played_so_far
FROM Activity AS t1
-- 使用显式 JOIN ... ON 连接同玩家且不晚于当前日期的记录
JOIN Activity AS t2 ON t1.player_id = t2.player_id AND t1.event_date >= t2.event_date
-- 按第 1、2 列 (t1.player_id, t1.event_date) 分组聚合
GROUP BY 1, 2;
