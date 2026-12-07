-- ============================================================================
-- 3642. 查找有两极分化观点的书籍 - 方法一：连接 + 分组聚合
-- 【算法思路】
-- 将 books 表与 reading_sessions 表按 book_id 内连接并按 book_id 分组，在聚合阶段一次算出每本书的评分极差（MAX - MIN）以及极端评分（<= 2 或 >= 4）占比并四舍五入到两位小数。
-- 在 HAVING 中过滤出阅读次数 >= 5、同时存在 >= 4 和 <= 2 评分、且极端评分占比 >= 0.6（用整数乘法 5 * 极端次数 >= 3 * 总次数避免浮点误差）的书籍，最后按极化分数降序、书名降序排列。
-- 【图示推演】
-- books JOIN reading_sessions ON book_id -> GROUP BY book_id：
--   rating_spread = MAX(rating) - MIN(rating)
--   polarization_score = ROUND((SUM(rating<=2) + SUM(rating>=4)) / COUNT(1), 2)
--   HAVING 次数>=5 且 MAX>=4 且 MIN<=2 且 5*极端数>=3*总数 -> ORDER BY 分数 DESC, 书名 DESC
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，主要由连接、分组聚合及结果排序决定；空间复杂度：O(n)。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    book_id,
    title,
    author,
    genre,
    pages,
    -- 计算每本书的最高分与最低分之差作为评分极差
    (MAX(session_rating) - MIN(session_rating)) AS rating_spread,
    -- 统计极端评分（<=2 或 >=4）占比并四舍五入到两位小数
    ROUND((SUM(session_rating <= 2) + SUM(session_rating >= 4)) / COUNT(1), 2) polarization_score
FROM books
JOIN reading_sessions USING (book_id)
GROUP BY book_id
HAVING
    COUNT(1) >= 5
    AND MAX(session_rating) >= 4
    AND MIN(session_rating) <= 2
    -- 用整数交叉相乘精确判断极端评分占比不低于 0.6
    AND 5 * (SUM(session_rating <= 2) + SUM(session_rating >= 4)) >= 3 * COUNT(1)
ORDER BY polarization_score DESC, title DESC;
