-- ============================================================================
-- 196. 删除重复的电子邮箱 - 方法一：分组保留最小 id 后删除
-- 
-- 【算法思路】
-- 题目要求原地删除 Person 表中的重复邮箱，同一邮箱仅保留 id 最小的一行。
-- 先按 email 分组求出每组应保留的 MIN(id)，再删除 id NOT IN 该集合的所有行。
-- 注意在 MySQL 中不能直接在 DELETE 的子查询里查询目标表本身，因此需通过 (SELECT * FROM Person) AS p 派生表绕过同表更新限制。
-- 
-- 【图示推演】
-- Person：[(1, john@example.com), (2, bob@example.com), (3, john@example.com)]
-- 按 email 分组求 MIN(id)：
--   john@example.com -> min_id = 1
--   bob@example.com  -> min_id = 2
-- 删除 id NOT IN {1, 2} -> 删掉 (3, john@example.com)
-- 
-- 【复杂度分析】
--  - 时间复杂度：O(n) 或 O(n log n)，取决于分组聚合及排序╱哈希实现（n 为表行数）。
--  - 空间复杂度：O(n)，派生表或分组去重缓存占用线性空间。
-- ============================================================================

# Write your MySQL query statement below
-- 从 Person 表中删除不在保留集合中的重复行
DELETE FROM Person
-- MySQL 禁止在 DELETE 子查询中直接引用目标表，用派生表 p 包装后再按 email 取最小 id
WHERE id NOT IN (SELECT MIN(id) FROM (SELECT * FROM Person) AS p GROUP BY email);
