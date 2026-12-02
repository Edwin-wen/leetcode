-- ============================================================================
-- 1677. 发票中的产品金额 - 方法一：左连接 + 分组聚合
-- 
-- 【算法思路】
-- 题目要求返回所有产品的汇总金额，包括没有任何发票记录的产品（金额显示为 0）。
-- 因此以 Product 表为主表 LEFT JOIN Invoice 表，按 product_id 分组后对四列金额分别 SUM 求和，并用 IFNULL 将空值转为 0，最后按产品名称 name 升序排列。
-- 
-- 【图示推演】
-- Product(0: ham, 1: bacon) LEFT JOIN Invoice(0: rest=2, paid=0, ...)
--   product_id=0 -> SUM 聚合得 (ham, 2, 0, ...)
--   product_id=1 -> 无发票记录，SUM 为 NULL -> IFNULL 转为 0
-- ORDER BY name -> bacon 排在 ham 之前输出
-- 
-- 【复杂度分析】
-- 时间复杂度：O((P + I) log P)，连接、分组聚合与按名称排序。
-- 空间复杂度：O(P + I)，连接与分组临时表开销。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    name,
    -- 对各金额字段求和，无发票记录时用 IFNULL 补 0
    IFNULL(SUM(rest), 0) AS rest,
    IFNULL(SUM(paid), 0) AS paid,
    IFNULL(SUM(canceled), 0) AS canceled,
    IFNULL(SUM(refunded), 0) AS refunded
FROM Product
-- 以 Product 为主表左连接 Invoice，保留无发票的产品
LEFT JOIN Invoice USING (product_id)
-- 按产品分组汇总并按产品名称升序输出
GROUP BY product_id
ORDER BY name;
