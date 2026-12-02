-- ============================================================================
-- 1148. 文章浏览 I - 方法一：DISTINCT + WHERE
-- 【算法思路】
-- 作者浏览自己文章的条件为 author_id = viewer_id。
-- 使用 WHERE 过滤出满足该条件的记录，由于表中可能存在重复浏览行，用 DISTINCT 对 author_id 去重并重命名为 id，最后按 id 升序排列。
-- 【图示推演】
-- Views 中满足 author_id = viewer_id 的行：
--   (article=2, author=7, viewer=7), (article=3, author=4, viewer=4), (article=3, author=4, viewer=4)
-- DISTINCT 去重并升序排序 -> id: [4, 7]
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，涉及过滤、去重与排序，n 为 Views 表行数。
-- 空间复杂度：O(k)，k 为符合条件的不同作者数。
-- ============================================================================

# Write your MySQL query statement below
-- 对浏览过自己文章的作者 ID 去重
SELECT DISTINCT author_id AS id
FROM Views
-- 筛选作者与浏览者为同一人的记录
WHERE author_id = viewer_id
ORDER BY 1;
