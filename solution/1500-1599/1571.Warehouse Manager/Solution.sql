-- ============================================================================
-- 1571. 仓库经理 - 方法一：等值连接 + 分组求和
-- 【算法思路】
-- 1. 仓库存货件数在 Warehouse 表，商品长宽高在 Products 表，先按 product_id 进行等值内连接。
-- 2. 每条记录的占用体积为 width * length * height * units。
-- 3. 按仓库名称 name 分组并使用 SUM 聚合，得到每个仓库的总存货体积。
-- 【图示推演】
--   Warehouse: (LCHouse1, p1, 1), (LCHouse1, p2, 10)
--   Products:  (p1, 5x50x40=10000), (p2, 5x5x5=125)
--   连接并按仓库名求和：LCHouse1 -> 10000*1 + 125*10 = 11250
-- 【复杂度分析】
-- 时间复杂度：O(W + P)，空间复杂度：O(W + P)，其中 W、P 分别为两表行数。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    name AS warehouse_name,
    -- 累加该仓库内每种商品的单件体积乘以库存件数
    SUM(width * length * height * units) AS volume
FROM Warehouse
-- 按 product_id 关联商品尺寸信息
JOIN Products USING (product_id)
GROUP BY 1;
