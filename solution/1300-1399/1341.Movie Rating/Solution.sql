-- ============================================================================
-- 1341. 电影评分 - 方法一：UNION ALL
-- 【题目描述】
-- 表：Movies
-- 
-- +---------------+---------+
-- | Column Name | Type |
-- +---------------+---------+
-- | movie_id | int |
-- | title | varchar |
-- +---------------+---------+
-- movie_id 是这个表的主键(具有唯一值的列)。
-- title 是电影的名字。
-- 每部电影都有一个唯一的 title。
-- 
-- 表：Users
-- 
-- +---------------+---------+
-- | Column Name | Type |
-- +---------------+---------+
-- | user_id | int |
-- | name | varchar |
-- +---------------+---------+
-- user_id 是表的主键(具有唯一值的列)。
-- 'name' 列具有唯一值。
-- 
-- 表：MovieRating
-- 
-- +---------------+---------+
-- | Column Name | Type |
-- +---------------+---------+
-- | movie_id | int |
-- | user_id | int |
-- | rating | int |
-- | created_at | date |
-- +---------------+---------+
-- (movie_id, user_id) 是这个表的主键(具有唯一值的列的组合)。
-- 这个表包含用户在其评论中对电影的评分 rating 。
-- created_at 是用户的点评日期。
-- 
-- 请你编写一个解决方案：
-- 
--  - 查找评论电影数量最多的用户名。如果出现平局，返回字典序较小的用户名。
-- 
--  - 查找在 February 2020 平均评分最高 的电影名称。如果出现平局，返回字典序较小的电影名称。
-- 
-- 字典序 ，即按字母在字典中出现顺序对字符串排序，字典序较小则意味着排序靠前。
-- 
-- 返回结果格式如下例所示。
-- 
-- 示例 1：
-- 
-- 输入：
-- Movies 表：
-- +-------------+--------------+
-- | movie_id | title |
-- +-------------+--------------+
-- | 1 | Avengers |
-- | 2 | Frozen 2 |
-- | 3 | Joker |
-- +-------------+--------------+
-- Users 表：
-- +-------------+--------------+
-- | user_id | name |
-- +-------------+--------------+
-- | 1 | Daniel |
-- | 2 | Monica |
-- | 3 | Maria |
-- | 4 | James |
-- +-------------+--------------+
-- MovieRating 表：
-- +-------------+--------------+--------------+-------------+
-- | movie_id | user_id | rating | created_at |
-- +-------------+--------------+--------------+-------------+
-- | 1 | 1 | 3 | 2020-01-12 |
-- | 1 | 2 | 4 | 2020-02-11 |
-- | 1 | 3 | 2 | 2020-02-12 |
-- | 1 | 4 | 1 | 2020-01-01 |
-- | 2 | 1 | 5 | 2020-02-17 |
-- | 2 | 2 | 2 | 2020-02-01 |
-- | 2 | 3 | 2 | 2020-03-01 |
-- | 3 | 1 | 3 | 2020-02-22 |
-- | 3 | 2 | 4 | 2020-02-25 |
-- +-------------+--------------+--------------+-------------+
-- 输出：
-- Result 表：
-- +--------------+
-- | results |
-- +--------------+
-- | Daniel |
-- | Frozen 2 |
-- +--------------+
-- 解释：
-- Daniel 和 Monica 都点评了 3 部电影（"Avengers", "Frozen 2" 和 "Joker"） 但是 Daniel 字典序比较小。
-- Frozen 2 和 Joker 在 2 月的评分都是 3.5，但是 Frozen 2 的字典序比较小。
-- 
-- 【算法思路】
-- 题目要求在同一列中先后输出两个独立查询的 Top-1 结果：评论电影数量最多的用户名，以及 2020 年 2 月平均评分最高的电影名。
-- 分别对两个子查询进行表连接、分组聚合、按指标降序与名称字典序升序排序并 LIMIT 1，再用 UNION ALL 纵向拼接（不用 UNION 以防用户名与电影名重名时被错误去重）。
-- 【图示推演】
-- 子查询 1: Users JOIN MovieRating -> GROUP BY user_id -> ORDER BY COUNT(1) DESC, name LIMIT 1 -> 「Daniel」
-- 子查询 2: MovieRating JOIN Movies (2020-02) -> GROUP BY movie_id -> ORDER BY AVG(rating) DESC, title LIMIT 1 -> 「Frozen 2」
-- UNION ALL 拼接结果: [「Daniel」, 「Frozen 2」]
-- 【复杂度分析】
-- 时间复杂度：O(R log R)，R 为 MovieRating 表行数，主要开销在分组聚合与排序。
-- 空间复杂度：O(R)，用于分组与排序的临时表空间。
-- ============================================================================

# Write your MySQL query statement below
(
    SELECT name AS results
    FROM Users
    JOIN MovieRating USING (user_id)
    GROUP BY user_id
    -- 按评分次数降序、用户名升序取第一名用户
    ORDER BY COUNT(1) DESC, name
    LIMIT 1
)
-- 使用 UNION ALL 合并两段查询，保留可能重名的结果
UNION ALL
(
    SELECT title
    FROM MovieRating
    JOIN Movies USING (movie_id)
    -- 筛选 2020 年 2 月的评分记录并按平均分降序、片名升序取第一
    WHERE DATE_FORMAT(created_at, '%Y-%m') = '2020-02'
    GROUP BY movie_id
    ORDER BY AVG(rating) DESC, title
    LIMIT 1
);
