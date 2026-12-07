-- ============================================================================
-- 2738. 统计文本中单词的出现次数 - 方法一：LIKE 模糊匹配 + UNION
-- 
-- 【算法思路】
-- 题目要求统计「bull」和「bear」作为独立单词（即两侧均为空格，不计入句首/句尾或标点紧邻情况）出现的文件总数。
-- 分别使用 WHERE content LIKE '% bull %' 与 WHERE content LIKE '% bear %' 统计满足条件的文件行数，再用 UNION 将两行结果合并输出。
-- 
-- 【图示推演】
-- 以 Files = [(f1, 「a bull market」), (f2, 「a bullet and a bear market」)] 为例：
--   LIKE '% bull %' -> 匹配 f1 (bullet 不匹配) -> count = 1
--   LIKE '% bear %' -> 匹配 f2 -> count = 1
--   UNION 合并 -> (「bull」, 1), (「bear」, 1)
-- 
-- 【复杂度分析】
-- 时间复杂度：O(N * L)，其中 N 为文件数，L 为平均文本长度。
-- 空间复杂度：O(1)，仅输出两行汇总结果。
-- ============================================================================

# Write your MySQL query statement below
SELECT 'bull' AS word, COUNT(*) AS count
FROM Files
-- 通过两侧带空格的 LIKE 匹配独立单词 bull 出现的文件数
WHERE content LIKE '% bull %'
UNION
SELECT 'bear' AS word, COUNT(*) AS count
FROM Files
-- 通过两侧带空格的 LIKE 匹配独立单词 bear 出现的文件数
WHERE content LIKE '% bear %';
