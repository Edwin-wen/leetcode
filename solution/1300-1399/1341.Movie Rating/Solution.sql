-- ============================================================================
-- 1341. 电影评分 - 方法一：UNION ALL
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
