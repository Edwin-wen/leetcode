-- ============================================================================
-- 1484. 按日期分组销售产品 - 方法一：分组聚合与字符串拼接
-- 
-- 【算法思路】
-- 1. 按销售日期 sell_date 进行分组（GROUP BY sell_date）。
-- 2. 使用 COUNT(DISTINCT product) 统计每个日期售出的不同产品种数。
-- 3. 使用 GROUP_CONCAT(DISTINCT product) 将去重后的产品名称按字典序用逗号拼接，最后按 sell_date 升序输出。
-- 
-- 【图示推演】
-- Activities 分组示意：
--   2020-05-30: [Headphone, Basketball, T-Shirt] -> num_sold=3, 「Basketball,Headphone,T-Shirt」
--   2020-06-02: [Mask, Mask]                     -> num_sold=1, 「Mask」
-- 
-- 【复杂度分析】
--  - 时间复杂度：O(n log n)，分组与组内去重排序主导耗时。
--  - 空间复杂度：O(n)，用于分组哈希及字符串拼接缓冲。
-- ============================================================================

SELECT
    sell_date,
    -- 统计当日售出的去重产品种类数
    COUNT(DISTINCT product) AS num_sold,
    -- 将去重后的产品名称拼接为逗号分隔字符串
    GROUP_CONCAT(DISTINCT product) AS products
FROM Activities
-- 按销售日期分组并升序排列
GROUP BY sell_date
ORDER BY sell_date;
