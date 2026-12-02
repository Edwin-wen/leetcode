-- ============================================================================
-- 1322. 广告效果 - 方法一：分组聚合与条件统计
-- 【算法思路】
-- 按 ad_id 分组，利用 MySQL 布尔表达式求值特性，用 SUM(action = 'Clicked') 统计点击次数，用 SUM(action IN ('Clicked', 'Viewed')) 统计点击与浏览总次数（忽略 Ignored）。
-- 计算点击率百分比并使用 IFNULL 处理分母为 0 的情况（返回 0），保留两位小数，最后按 ctr 降序、ad_id 升序排序。
-- 【图示推演】
-- ad_id=1: Clicked=2, Viewed=1, Ignored=1 -> 2 / (2+1) * 100 = 66.67
-- ad_id=5: Clicked=0, Viewed=0, Ignored=1 -> 0 / 0 = NULL -> IFNULL 得 0.00
-- 按 ctr DESC, ad_id ASC 排序输出
-- 【复杂度分析】
-- 时间复杂度：O(n log k)，其中 n 为表行数，k 为不同广告数。
-- 空间复杂度：O(k)，用于分组聚合与排序。
-- ============================================================================

SELECT
    ad_id,
    -- 条件求和计算点击率百分比，IFNULL 处理无点击无浏览时的除零情况
    ROUND(IFNULL(SUM(action = 'Clicked') / SUM(action IN ('Clicked', 'Viewed')) * 100, 0), 2) AS ctr
FROM Ads
GROUP BY 1
-- 按点击率降序、广告 ID 升序排列
ORDER BY 2 DESC, 1;
