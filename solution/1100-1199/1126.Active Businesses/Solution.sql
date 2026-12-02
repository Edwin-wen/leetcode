-- ============================================================================
-- 1126. 查询活跃业务 - 方法一：分组聚合 + 连接
-- 【算法思路】
-- 先在子查询 t2 中按 event_type 分组，计算每种事件类型的全局平均发生次数 AVG(occurences)。
-- 将原表 t1 与 t2 按 event_type 连接，筛选出 occurences 严格大于该类型均值的记录，再按 business_id 分组并用 HAVING COUNT(1) > 1 找出满足条件的事件类型多于 1 种的活跃业务。
-- 【图示推演】
-- 各事件均值：reviews=5, ads=8, page views=7.5
-- 超过均值的行：(business_id=1, reviews, 7), (business_id=1, ads, 11), (business_id=2, page views, 12)
-- 按 business_id 分组计数：1 -> 2 (>1 保留), 2 -> 1 (舍去) -> 结果 [1]
-- 【复杂度分析】
-- 时间复杂度：O(n)，n 为 Events 表行数（哈希分组与哈希连接）。
-- 空间复杂度：O(n)，存储分组聚合中间表。
-- ============================================================================

# Write your MySQL query statement below
SELECT business_id
FROM EVENTS AS t1
JOIN (
    SELECT
        event_type,
        -- 子查询按事件类型计算平均发生次数
        AVG(occurences) AS occurences
    FROM EVENTS
    GROUP BY event_type
) AS t2
    ON t1.event_type = t2.event_type
-- 筛选发生次数严格大于该类均值的记录
WHERE t1.occurences > t2.occurences
GROUP BY business_id
-- 保留超均值事件种类多于 1 种的活跃业务
HAVING COUNT(1) > 1;
