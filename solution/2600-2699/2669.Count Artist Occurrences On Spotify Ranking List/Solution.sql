-- ============================================================================
-- 2669. 统计 Spotify 排行榜上艺术家出现次数 - 方法一：分组统计与多键排序
-- 
-- 【题目描述】
-- 表： Spotify
-- 
-- +-------------+---------+
-- | 列名 | 类型 |
-- +-------------+---------+
-- | id | int |
-- | track_name | varchar |
-- | artist | varchar |
-- +-------------+---------+
-- id 是该表的主键(具有唯一值的列)。
-- 每行包含 id、track_name 和 artist。
-- 
-- 编写解决方案来查找每个艺术家在Spotify排行榜上出现的次数。
-- 
-- 返回结果表，其中包含艺术家的名称以及相应的出现次数，按出现次数 降序 排列。如果出现次数相等，则按艺术家名称 升序 排列。
-- 
-- 返回结果格式如下所示：
-- 
-- 示例 1：
-- 
-- 输入：
-- Spotify 表:
-- +---------+--------------------+------------+
-- | id | track_name | artist |
-- +---------+--------------------+------------+
-- | 303651 | Heart Won't Forget | Sia |
-- | 1046089 | Shape of you | Ed Sheeran |
-- | 33445 | I'm the one | DJ Khalid |
-- | 811266 | Young Dumb & Broke | DJ Khalid |
-- | 505727 | Happier | Ed Sheeran |
-- +---------+--------------------+------------+
-- 输出：
-- +------------+-------------+
-- | artist | occurrences |
-- +------------+-------------+
-- | DJ Khalid | 2 |
-- | Ed Sheeran | 2 |
-- | Sia | 1 |
-- +------------+-------------+
-- 
-- 解释："occurrences" 列下按降序列出了出现次数的计数。如果出现次数相同，则艺术家名称按升序排序。
-- 
-- 【算法思路】
-- 按艺术家名称 artist 进行分组，使用 COUNT(1) 统计每位艺术家在排行榜中出现的曲目次数。
-- 按出现次数 occurrences 降序排列，次数相同时按艺术家名称 artist 字典序升序排列。
-- 
-- 【图示推演】
-- 示例：Sia(1次), Ed Sheeran(2次), DJ Khalid(2次)
-- 1. GROUP BY artist 统计各艺术家记录数：Sia->1, Ed Sheeran->2, DJ Khalid->2
-- 2. ORDER BY occurrences DESC, artist 排序：
--    DJ Khalid(2) 排在 Ed Sheeran(2) 前（字典序 D < E），Sia(1) 排最后
-- 
-- 【复杂度分析】
--  - 时间复杂度：O(n log n)，分组统计及对结果集排序，其中 n 为 Spotify 表行数。
--  - 空间复杂度：O(n)，用于存储分组计数结果。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    artist,
    -- 统计每位艺术家在排行榜中出现的总次数
    COUNT(1) AS occurrences
FROM Spotify
-- 按艺术家名称分组
GROUP BY artist
-- 先按出现次数降序，次数相同再按艺术家名称升序
ORDER BY occurrences DESC, artist;
