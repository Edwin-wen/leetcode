-- ============================================================================
-- 3087. 查找热门话题标签 - 方法一：提取子串 + 分组
-- 
-- 【算法思路】
-- 1. 先按发帖日期过滤出 2024 年 2 月（202402）的所有推文记录。
-- 2. 从每条推文文本中提取以 # 开头的话题标签（Pandas 用正则匹配，SQL 用 SUBSTRING_INDEX 截取）。
-- 3. 按话题标签分组统计出现次数，最后按出现次数降序、标签字典序降序排列，取前 3 条记录。
-- 
-- 【图示推演】
-- 以 2024-02 的推文为例：
-- 提取标签 -> [#HappyDay, #HappyDay, #TechLife, #TechLife, #WorkLife, ...]
-- 分组计数 -> (#HappyDay, 3), (#TechLife, 2), (#WorkLife, 1)
-- 按 (hashtag_count DESC, hashtag DESC) 排序取前 3 行输出。
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，其中 n 为推文行数，主要开销在分组计数与排序。
-- 空间复杂度：O(n)，用于存储过滤后的推文及标签计数表。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    -- 利用 SUBSTRING_INDEX 截取出推文中 # 后的第一个单词并拼回 #
    CONCAT('#', SUBSTRING_INDEX(SUBSTRING_INDEX(tweet, '#', -1), ' ', 1)) AS hashtag,
    COUNT(1) AS hashtag_count
FROM Tweets
-- 过滤 2024 年 2 月的推文，按标签分组后降序取前 3
WHERE DATE_FORMAT(tweet_date, '%Y%m') = '202402'
GROUP BY 1
ORDER BY 2 DESC, 1 DESC
LIMIT 3;
