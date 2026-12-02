-- ============================================================================
-- 175. 组合两个表 - 方法一：左连接
-- 
-- 【算法思路】
-- 题目要求保留 Person 表中的每一个人，无论其在 Address 表中是否有对应地址；若不存在地址则对应字段置为空。
-- 使用以 Person 为左表（驱动表）、Address 为右表的左外连接（LEFT JOIN / left merge），以 personId 作为连接键：
-- 匹配成功时拼出对应的 city 与 state，未匹配到任何地址行时右表字段自动填充为 NULL（或 NaN/None）。
-- 
-- 【图示推演】
-- Person: [(1, Wang, Allen), (2, Alice, Bob)]
-- Address: [(1, 2, New York City, New York)]
--   LEFT JOIN ON personId:
--   personId=1 -> 无匹配地址 -> (Allen, Wang, NULL, NULL)
--   personId=2 -> 匹配成功   -> (Bob, Alice, New York City, New York)
-- 
-- 【复杂度分析】
-- 时间复杂度：O(m + n)（哈希连接下，m、n 分别为 Person 与 Address 表行数）。
-- 空间复杂度：O(m + n)，用于存储连接输出及哈希表。
-- ============================================================================

# Write your MySQL query statement below
SELECT firstName, lastName, city, state
FROM Person
-- 使用 LEFT JOIN 按 personId 关联地址表，缺失地址时自动返回 NULL
LEFT JOIN Address USING (personId);
