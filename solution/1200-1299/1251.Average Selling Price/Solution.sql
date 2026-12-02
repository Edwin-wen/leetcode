-- ============================================================================
-- 1251. 平均售价 - 方法一：左连接 + 分组统计
-- 
-- 【算法思路】
-- 每种产品的价格按不重叠的时间段给出，需将价格表 Prices 左连接销售表 UnitsSold，连接条件为 product_id 相等且销售日期 purchase_date 落在 [start_date, end_date] 区间内。
-- 使用 LEFT JOIN 确保没有任何销售记录的产品仍会出现在结果中。
-- 按 product_id 分组计算加权平均售价 SUM(price * units) / SUM(units)，用 ROUND 保留两位小数，并用 IFNULL 将无销量产生的 NULL 转为 0。
-- 
-- 【图示推演】
-- Prices(id=1, [2-17..2-28], p=5), (id=1, [3-01..3-22], p=20)
-- LEFT JOIN UnitsSold: (2-25, u=100, p=5), (3-01, u=15, p=20)
-- 加权均价: (5*100 + 20*15) / (100 + 15) = 800 / 115 = 6.96
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n * m) 或借助索引优化后的连接与分组开销。
-- 空间复杂度：O(n + m)，用于存储连接与分组聚合结果。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    p.product_id,
    -- 计算加权平均售价并保留两位小数，无销售记录时通过 IFNULL 返回 0
    IFNULL(ROUND(SUM(price * units) / SUM(units), 2), 0) AS average_price
FROM Prices AS p
LEFT JOIN UnitsSold AS u
    -- 左连接销售表，匹配相同产品且购买日期落在对应价格有效期内
    ON p.product_id = u.product_id AND purchase_date BETWEEN start_date AND end_date
GROUP BY 1;
