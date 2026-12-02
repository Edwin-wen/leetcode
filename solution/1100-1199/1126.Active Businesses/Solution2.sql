-- ============================================================================
-- 1126. 查询活跃业务 - 方法二：窗口函数
-- 【算法思路】
-- 使用窗口函数 AVG(occurences) OVER (PARTITION BY event_type) 在同一查询层直接计算每行对应事件类型的平均值，并用布尔表达式标记 occurences 是否严格大于均值。
-- 外层筛选 mark = 1 的记录，按 business_id 分组并保留记录数大于 1 的业务，避免显式自连接。
-- 【图示推演】
-- 窗口函数按 event_type 分区求均值：reviews=5, ads=8, page views=7.5
-- 逐行打标 T：(1, reviews, 7>5 -> 1), (1, ads, 11>8 -> 1), (2, page views, 12>7.5 -> 1)
-- 过滤 mark = 1 后按 business_id 分组计数：business_id=1 计数为 2 > 1 -> 返回 1
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，窗口分区计算开销，n 为表行数。
-- 空间复杂度：O(n)，存储窗口计算结果。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            business_id,
            -- 窗口函数求同类事件均值并标记当前行是否严格大于均值
            occurences > AVG(occurences) OVER (PARTITION BY event_type) AS mark
        FROM Events
    )
SELECT business_id
FROM T
-- 仅保留超过均值的事件记录，再按商家分组筛出计数 > 1 者
WHERE mark = 1
GROUP BY 1
HAVING COUNT(1) > 1;
