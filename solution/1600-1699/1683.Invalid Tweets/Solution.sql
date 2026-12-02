-- ============================================================================
-- 1683. 无效的推文 - 方法一：使用 CHAR_LENGTH 函数
-- 
-- 【算法思路】
-- 题目要求筛选推文内容字符数严格大于 15 的 tweet_id。
-- 使用 MySQL 内置函数 CHAR_LENGTH(content) 统计字符个数（而非按字节统计的 LENGTH），在 WHERE 子句中过滤即可。
-- 
-- 【图示推演】
-- Tweets 表：
--   tweet_id=1: 「Vote for Biden」 -> CHAR_LENGTH = 14 <= 15 (过滤)
--   tweet_id=2: 「Let us make America great again!」 -> CHAR_LENGTH = 32 > 15 (保留)
-- 输出结果：[2]
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n)，全表扫描计算每条推文字符长度。
-- 空间复杂度：O(1)，无需额外临时表。
-- ============================================================================

# Write your MySQL query statement below
SELECT tweet_id
FROM Tweets
-- 按字符数而非字节数筛选长度严格大于 15 的无效推文
WHERE CHAR_LENGTH(content) > 15;
