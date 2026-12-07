-- ============================================================================
-- 3293. 计算产品最终价格 - 方法一：左连接
-- 【算法思路】
-- 每个产品的最终价格为 price * (100 - discount) / 100，若产品所属分类在 Discounts 表中无记录，则折扣视为 0。
-- 以 category 为连接键对 Products 左连接（LEFT JOIN）Discounts，保留所有产品并将缺失折扣填充为 0，计算 final_price 后按 product_id 升序排列。
-- 【图示推演】
-- Products(product_id, category, price) LEFT JOIN Discounts(category, discount)
-- id=1, Electronics, 1000 + discount=10  -> final_price = 1000 * 90 / 100 = 900
-- id=2, Clothing,    50   + discount=NULL -> fillna(0) -> final_price = 50
-- 最终按 product_id 升序输出 (product_id, final_price, category)
-- 【复杂度分析】
-- 时间复杂度：O(n log n + m)，其中 n、m 分别为 Products 和 Discounts 表的行数，排序占 O(n log n)。
-- 空间复杂度：O(n + m)，用于连接结果表。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    product_id,
    -- 无折扣时 IFNULL 转为 0，计算折后最终价格
    price * (100 - IFNULL(discount, 0)) / 100 final_price,
    category
FROM Products
-- 按 category 左连接 Discounts 表，保留全部产品
LEFT JOIN Discounts USING (category)
-- 按第 1 列 product_id 升序排序
ORDER BY 1;
