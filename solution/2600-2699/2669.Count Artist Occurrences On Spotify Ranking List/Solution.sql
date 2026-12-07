-- ============================================================================
-- 2669. 统计 Spotify 排行榜上艺术家出现次数 - 方法一：分组统计与多键排序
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
