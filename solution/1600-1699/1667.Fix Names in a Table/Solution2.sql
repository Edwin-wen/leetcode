-- ============================================================================
-- 1667. 修复表中的名字 - 方法二：显式长度截取拼接
-- 
-- 【算法思路】
-- 与方法一等价，使用三参数形式 SUBSTRING(name, 2, CHAR_LENGTH(name)) 显式指定截取长度，
-- 将首字符大写与剩余部分小写拼接后，按 user_id 升序输出。
-- 
-- 【图示推演】
--   name = 「aLice」(长 5) -> UPPER('a')='A' + LOWER('Lice')='lice' -> 「Alice」
--   name = 「bOB」(长 3)   -> UPPER('b')='B' + LOWER('OB')='ob'     -> 「Bob」
--   按 user_id 升序返回
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，按 user_id 排序（主键索引下为 O(n)）。
-- 空间复杂度：O(n)，结果集空间。
-- ============================================================================

SELECT
    user_id,
    -- 首字母大写，显式用 CHAR_LENGTH 截取剩余部分转小写后拼接
    CONCAT(UPPER(LEFT(name, 1)), LOWER(SUBSTRING(name, 2, CHAR_LENGTH(name)))) AS name
FROM users
ORDER BY user_id;
