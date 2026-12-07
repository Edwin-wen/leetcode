-- ============================================================================
-- 1783. 大满贯数量 - 方法一：合并 + 等值连接 + 分组
-- 
-- 【题目描述】
-- 表：Players
-- 
-- +----------------+---------+
-- | Column Name | Type |
-- +----------------+---------+
-- | player_id | int |
-- | player_name | varchar |
-- +----------------+---------+
-- player_id 是这个表的主键（具有唯一值的列）
-- 这个表的每一行给出一个网球运动员的 ID 和 姓名
-- 
-- 表：Championships
-- 
-- +---------------+---------+
-- | Column Name | Type |
-- +---------------+---------+
-- | year | int |
-- | Wimbledon | int |
-- | Fr_open | int |
-- | US_open | int |
-- | Au_open | int |
-- +---------------+---------+
-- year 是这个表的主键（具有唯一值的列）
-- 该表的每一行都包含在每场大满贯网球比赛中赢得比赛的球员的 ID
-- 
-- 编写解决方案，找出每一个球员赢得大满贯比赛的次数。结果不包含没有赢得比赛的球员的ID 。
-- 
-- 结果集 无顺序要求 。
-- 
-- 结果的格式，如下所示。
-- 
-- 示例 1:
-- 
-- 输入：
-- Players 表：
-- +-----------+-------------+
-- | player_id | player_name |
-- +-----------+-------------+
-- | 1 | Nadal |
-- | 2 | Federer |
-- | 3 | Novak |
-- +-----------+-------------+
-- Championships 表：
-- +------+-----------+---------+---------+---------+
-- | year | Wimbledon | Fr_open | US_open | Au_open |
-- +------+-----------+---------+---------+---------+
-- | 2018 | 1 | 1 | 1 | 1 |
-- | 2019 | 1 | 1 | 2 | 2 |
-- | 2020 | 2 | 1 | 2 | 2 |
-- +------+-----------+---------+---------+---------+
-- 输出：
-- +-----------+-------------+-------------------+
-- | player_id | player_name | grand_slams_count |
-- +-----------+-------------+-------------------+
-- | 2 | Federer | 5 |
-- | 1 | Nadal | 7 |
-- +-----------+-------------+-------------------+
-- 解释：
-- Player 1 (Nadal) 获得了 7 次大满贯：其中温网 2 次(2018, 2019), 法国公开赛 3 次 (2018, 2019, 2020), 美国公开赛 1 次 (2018)以及澳网公开赛 1 次 (2018) 。
-- Player 2 (Federer) 获得了 5 次大满贯：其中温网 1 次 (2020), 美国公开赛 2 次 (2019, 2020) 以及澳网公开赛 2 次 (2019, 2020) 。
-- Player 3 (Novak) 没有赢得，因此不包含在结果集中。
-- 
-- 【算法思路】
-- Championships 表将四项大满贯冠军存储在四列中（宽表），需先「列转行」以便统一计数。
-- 使用 UNION ALL 将四项赛事的冠军 player_id 纵向合并为临时表 T，再与 Players 表等值连接并按 player_id 分组统计 COUNT(1)。
-- 由于仅包含 T 中出现过的球员，零冠球员自然被过滤。
-- 
-- 【图示推演】
-- 以 Championships = [(2018, 1, 1, 1, 1)] 为例：
--   UNION ALL 展开 T = [1, 1, 1, 1]
--   JOIN Players 后按 player_id 分组计数 -> (1, 'Nadal', 4)
--   未夺冠的球员不在 T 中，自动排除
-- 
-- 【复杂度分析】
-- 时间复杂度：O(Y + P)，其中 Y 为年份行数，P 为球员数。
-- 空间复杂度：O(Y)，CTE 临时表存储 4Y 条夺冠记录。
-- ============================================================================

# Write your MySQL query statement below
WITH
    -- 用 UNION ALL 将四项大满贯冠军列纵向合并为一列 player_id
    T AS (
        SELECT Wimbledon AS player_id
        FROM Championships
        UNION ALL
        SELECT Fr_open AS player_id
        FROM Championships
        UNION ALL
        SELECT US_open AS player_id
        FROM Championships
        UNION ALL
        SELECT Au_open AS player_id
        FROM Championships
    )
SELECT player_id, player_name, COUNT(1) AS grand_slams_count
FROM T
-- 与 Players 表等值连接获取球员姓名并自动过滤零冠球员
JOIN Players USING (player_id)
-- 按 player_id 分组统计每位球员的大满贯总次数
GROUP BY 1;
