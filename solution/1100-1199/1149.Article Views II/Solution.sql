-- ============================================================================
-- 1149. 文章浏览 II - 方法一：DISTINCT + GROUP BY + HAVING
-- 【算法思路】
-- 题目要求找出在同一天阅读至少两篇不同文章的读者，且结果按 id 升序去重输出。
-- 先按 (viewer_id, view_date) 分组，使用 HAVING COUNT(DISTINCT article_id) > 1 过滤同一天阅读至少两篇不同文章的记录，外层再对 viewer_id 去重并升序排列。
-- 【图示推演】
-- Views 按 (viewer_id, view_date) 分组示例：
--   (5, 2019-08-01) -> article_id ∈ {1, 3} -> 去重计数 2 > 1 ✓
--   (6, 2019-08-02) -> article_id ∈ {1, 2} -> 去重计数 2 > 1 ✓
--   (4, 2019-07-21) -> article_id ∈ {3, 3} -> 去重计数 1 ≤ 1 ✗
-- 最终去重升序输出：id = [5, 6]。
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，分组聚合与结果排序耗时；空间复杂度：O(n)，用于分组哈希表。
-- ============================================================================

# Write your MySQL query statement below
-- 对满足条件的读者去重并重命名为 id
SELECT DISTINCT viewer_id AS id
FROM Views
-- 按读者与日期分组，统计同一天的阅读情况
GROUP BY viewer_id, view_date
-- 筛选同一天阅读不同文章数超过 1 篇的记录
HAVING COUNT(DISTINCT article_id) > 1
-- 按第一列 id 升序排列
ORDER BY 1;
