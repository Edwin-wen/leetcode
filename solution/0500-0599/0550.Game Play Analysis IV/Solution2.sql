-- ============================================================================
-- 550. 游戏玩法分析 IV - 方法二：窗口函数 LEAD + RANK
-- 
-- 【题目描述】
-- Table: Activity
-- 
-- +--------------+---------+
-- | Column Name | Type |
-- +--------------+---------+
-- | player_id | int |
-- | device_id | int |
-- | event_date | date |
-- | games_played | int |
-- +--------------+---------+
-- （player_id，event_date）是此表的主键（具有唯一值的列的组合）。
-- 这张表显示了某些游戏的玩家的活动情况。
-- 每一行是一个玩家的记录，他在某一天使用某个设备注销之前登录并玩了很多游戏（可能是 0）。
-- 
-- 编写解决方案，报告在首次登录的第二天再次登录的玩家的 比率，四舍五入到小数点后两位。换句话说，你需要计算从首次登录后的第二天登录的玩家数量，并将其除以总玩家数。
-- 
-- 结果格式如下所示：
-- 
-- 示例 1：
-- 
-- 输入：
-- Activity table:
-- +-----------+-----------+------------+--------------+
-- | player_id | device_id | event_date | games_played |
-- +-----------+-----------+------------+--------------+
-- | 1 | 2 | 2016-03-01 | 5 |
-- | 1 | 2 | 2016-03-02 | 6 |
-- | 2 | 3 | 2017-06-25 | 1 |
-- | 3 | 1 | 2016-03-02 | 0 |
-- | 3 | 4 | 2018-07-03 | 5 |
-- +-----------+-----------+------------+--------------+
-- 输出：
-- +-----------+
-- | fraction |
-- +-----------+
-- | 0.33 |
-- +-----------+
-- 解释：
-- 只有 ID 为 1 的玩家在第一天登录后才重新登录，所以答案是 1/3 = 0.33
-- 
-- 【算法思路】
-- 借助窗口函数可在单趟扫描分组排序内同时求出每位玩家的首登记录与下一次登录日期，免去显式子查询与自连接。
-- 在 CTE T 中：用 LEAD(event_date) OVER (PARTITION BY player_id ORDER BY event_date) 获取下一次登录日期，通过 DATEDIFF(...) = 1 标记次日是否再次登录 (st)；同时用 RANK() 标出每位玩家的最早登录行 (rk = 1)。
-- 最后过滤 WHERE rk = 1，用 COUNT(IF(st = 1, player_id, NULL)) / COUNT(DISTINCT player_id) 计算比率并保留两位小数。
-- 
-- 【图示推演】
-- 示例玩家 1：(03-01, next=03-02 -> st=1, rk=1), (03-02, next=NULL -> st=NULL, rk=2)
-- 玩家 2：(06-25, next=NULL -> st=NULL, rk=1)；玩家 3：(03-02, next=NULL -> st=NULL, rk=1)
-- 过滤 rk=1 后仅剩 3 行，其中 st=1 仅 1 人 -> ROUND(1/3, 2) = 0.33
-- 
-- 【复杂度分析】
--  - 时间复杂度：O(n log n)，窗口函数按 (player_id, event_date) 分区排序。
--  - 空间复杂度：O(n)，CTE 临时结果集保存全表窗口计算列。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            player_id,
            -- 用 LEAD 取同一玩家下一次登录日期，判断与当前日期是否恰好相差 1 天
            DATEDIFF(
                LEAD(event_date) OVER (
                    PARTITION BY player_id
                    ORDER BY event_date
                ),
                event_date
            ) = 1 AS st,
            -- 按登录日期升序排名，rk = 1 即对应每位玩家的首次登录记录
            RANK() OVER (
                PARTITION BY player_id
                ORDER BY event_date
            ) AS rk
        FROM Activity
    )
-- 统计首次登录即满足次日再登的玩家比例，并过滤只保留首登行
SELECT ROUND(COUNT(IF(st = 1, player_id, NULL)) / COUNT(DISTINCT player_id), 2) AS fraction
FROM T
WHERE rk = 1;
