-- ============================================================================
-- 1517. 查找拥有有效邮箱的用户 - 方法一：REGEXP 正则匹配
-- 【算法思路】
-- 有效邮箱要求前缀以大小写字母开头，后续仅含字母、数字、下划线、点号或破折号，且域名严格为小写的 @leetcode.com。
-- 构造整串正则表达式 ^[A-Za-z][A-Za-z0-9_.-]*@leetcode.com$ 进行匹配；在 MySQL 中额外用 BINARY LIKE 确保域名严格小写。
-- 【图示推演】
-- 正则规则拆解：
--   ^[A-Za-z]          -> 前缀首字符必须为字母
--   [A-Za-z0-9_.-]*    -> 前缀其余字符允许字母、数字、_、.、-
--   @leetcode.com$     -> 严格以小写 @leetcode.com 结尾
-- 示例检查: 「winston@leetcode.com」 匹配；「.a@leetcode.com」 首字符非字母不匹配。
-- 【复杂度分析】
-- 时间复杂度：O(N * L)，N 为用户记录数，L 为邮箱平均长度。
-- 空间复杂度：O(1)（Pandas 过滤掩码需 O(N) 额外空间）。
-- ============================================================================

# Write your MySQL query statement below
SELECT *
FROM Users
-- 正则校验前缀格式，并用 BINARY LIKE 确保域名严格小写
WHERE mail REGEXP '^[a-zA-Z][a-zA-Z0-9_.-]*@leetcode\\.com$' AND BINARY mail LIKE '%@leetcode.com';
