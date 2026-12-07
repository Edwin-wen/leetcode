-- ============================================================================
-- 3368. 首字母大写 - 方法一：按空格切分与大小写转换
-- 【算法思路】
-- 题目要求将 content_text 中每个单词的首字母转为大写、其余字母转为小写，同时保留所有原有空格。
-- 使用单个空格作为分隔符切分字符串（以保留连续空格对应的空串），对每个单词执行首字母大写与其余小写转换，最后再以空格拼接并重命名列即可。
-- 【图示推演】
-- 输入: 「the QUICK brown fox」
-- 按 ' ' 切分 -> [「the」, 「QUICK」, 「brown」, 「fox」]
-- 逐词转换   -> [「The」, 「Quick」, 「Brown」, 「Fox」]
-- 按 ' ' 拼接 -> 「The Quick Brown Fox」
-- 【复杂度分析】
-- 时间复杂度：O(L)，其中 L 为所有行文本的总字符数。空间复杂度：O(L)。
-- 
-- 【语言实现说明】
-- 本 SQL 实现采用 WITH RECURSIVE 递归公用表表达式，逐次截取首单词转换大小写并拼接剩余文本，最后按分组取最长结果。
-- ============================================================================

-- 使用递归 CTE 逐词切分并转换大小写
WITH RECURSIVE
    capitalized_words AS (
        SELECT
            content_id,
            content_text,
            SUBSTRING_INDEX(content_text, ' ', 1) AS word,
            SUBSTRING(
                content_text,
                LENGTH(SUBSTRING_INDEX(content_text, ' ', 1)) + 2
            ) AS remaining_text,
            -- 提取首个单词：首字母转大写，其余字母转小写
            CONCAT(
                UPPER(LEFT(SUBSTRING_INDEX(content_text, ' ', 1), 1)),
                LOWER(SUBSTRING(SUBSTRING_INDEX(content_text, ' ', 1), 2))
            ) AS processed_word
        FROM user_content
        UNION ALL
        SELECT
            c.content_id,
            c.content_text,
            SUBSTRING_INDEX(c.remaining_text, ' ', 1),
            SUBSTRING(c.remaining_text, LENGTH(SUBSTRING_INDEX(c.remaining_text, ' ', 1)) + 2),
            -- 递归处理剩余文本并将新转换的单词以空格拼接
            CONCAT(
                c.processed_word,
                ' ',
                CONCAT(
                    UPPER(LEFT(SUBSTRING_INDEX(c.remaining_text, ' ', 1), 1)),
                    LOWER(SUBSTRING(SUBSTRING_INDEX(c.remaining_text, ' ', 1), 2))
                )
            )
        FROM capitalized_words c
        WHERE c.remaining_text != ''
    )
SELECT
    content_id,
    content_text AS original_text,
    -- 每条记录在递归最后一步拼接完成，用 MAX 取最终完整文本
    MAX(processed_word) AS converted_text
FROM capitalized_words
GROUP BY 1, 2;
