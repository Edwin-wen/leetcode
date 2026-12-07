-- ============================================================================
-- 3059. 找到所有不同的邮件域名 - 方法一：字符串截取 + 分组统计
-- 
-- 【算法思路】
-- 邮箱域名即字符 '@' 之后的子串。先筛选出以 '.com' 结尾的邮箱记录，
-- 使用 SUBSTRING_INDEX(email, '@', -1)（或在 Pandas 中按 '@' 分割取末段）提取域名，
-- 再按域名分组统计出现次数，最后按 email_domain 升序输出。
-- 
-- 【图示推演】
--   hwkiy@test.edu        -> 非 .com 结尾，过滤
--   adcmaf@outlook.com    -> 提取 outlook.com
--   vrzmwyum@yahoo.com    -> 提取 yahoo.com
--   zxcf@outlook.com      -> 提取 outlook.com
-- 分组计数并按域名升序输出：outlook.com (2), yahoo.com (1)。
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，其中 n 为邮箱记录数，分组与按域名排序耗时。
-- 空间复杂度：O(n)，存储提取后的域名及分组结果。
-- ============================================================================

# Write your MySQL query statement below
-- 截取 '@' 后的域名部分，筛选 '.com' 结尾并分组统计次数
SELECT SUBSTRING_INDEX(email, '@', -1) AS email_domain, COUNT(1) AS count
FROM Emails
WHERE email LIKE '%.com'
GROUP BY 1
ORDER BY 1;
