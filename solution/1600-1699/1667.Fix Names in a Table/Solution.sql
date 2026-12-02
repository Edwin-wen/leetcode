-- ============================================================================
-- 1667. 修复表中的名字 - 方法一：字符串函数拼接
-- 
-- 【算法思路】
-- 使用 LEFT(name, 1) 提取首字符并用 UPPER 转为大写，
-- 使用 SUBSTRING(name, 2) 提取从第 2 个字符到末尾的子串并用 LOWER 转为小写，
-- 最后通过 CONCAT 拼接并按 user_id 升序返回。
-- 
-- 【图示推演】
--   name = 「aLice」 -> LEFT='a'->'A', SUBSTRING(2)='Lice'->'lice' -> 「Alice」
--   name = 「bOB」   -> LEFT='b'->'B', SUBSTRING(2)='OB'->'ob'     -> 「Bob」
--   按 user_id 升序输出修复结果
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，按 user_id 排序（若已有主键索引则为 O(n)）。
-- 空间复杂度：O(n)，结果集存储空间。
-- ============================================================================

SELECT
    user_id,
    -- 首字母转大写，其余字符从第 2 位起转小写后拼接
    CONCAT(UPPER(LEFT(name, 1)), LOWER(SUBSTRING(name, 2))) AS name
FROM users
ORDER BY user_id;
