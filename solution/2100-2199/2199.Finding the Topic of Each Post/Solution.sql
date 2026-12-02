-- ============================================================================
-- 2199. 找到每篇文章的主题 - 方法一：左连接 + 整词匹配
-- 【算法思路】
-- 需要判断关键词 word 是否作为完整单词出现在帖子 content 中（不区分大小写，MySQL 默认不区分）。为避免把关键词误匹配为更长单词的子串，将 content 和 word 两端都拼接空格后用 INSTR 判断包含关系。
-- 使用 LEFT JOIN 保留没有任何关键词匹配的帖子；按 post_id 分组后，用 GROUP_CONCAT(DISTINCT topic_id) 拼接去重后的主题编号，若为 NULL 则用 IFNULL 替换为 「Ambiguous!」。
-- 【图示推演】
-- 例：content = 「We call it soccer」, word = 「soccer」
-- 补空格后：CONCAT(' ', content, ' ') = 「 We call it soccer 」
--           CONCAT(' ', word, ' ')    = 「 soccer 」
-- INSTR(...) > 0 匹配成功；若帖子无任何匹配则 LEFT JOIN 产生 NULL -> 「Ambiguous!」
-- 【复杂度分析】
-- 时间复杂度：O(P * K * L)，其中 P 为帖子数，K 为关键词数，L 为内容平均长度。
-- 空间复杂度：O(P * K)，用于连接中间结果与分组聚合。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    post_id,
    -- 对匹配到的主题 ID 去重拼接，无匹配时返回 Ambiguous!
    IFNULL(GROUP_CONCAT(DISTINCT topic_id), 'Ambiguous!') AS topic
FROM Posts
-- 两端补空格后用 INSTR 实现整词匹配，LEFT JOIN 保留无主题帖子
LEFT JOIN Keywords ON INSTR(CONCAT(' ', content, ' '), CONCAT(' ', word, ' ')) > 0
GROUP BY post_id;
