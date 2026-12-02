-- ============================================================================
-- 2362. 生成发票 - 方法一：CTE 汇总排序 + 连接明细
-- 
-- 【算法思路】
-- 先通过公用表表达式 P 将 Purchases 与 Products 按 product_id 连接，得到每条购买记录的单价与数量。
-- 再在 CTE T 中按 invoice_id 分组汇总总金额 SUM(price * quantity)，按总金额降序、invoice_id 升序取第 1 条即为目标发票，最后将 P 与 T 连接输出该发票的所有商品明细。
-- 
-- 【图示推演】
-- 1. P = Purchases JOIN Products：补全每行购买记录对应的单价 price
-- 2. T = GROUP BY invoice_id -> ORDER BY amount DESC, invoice_id ASC LIMIT 1：选出最高总金额发票
-- 3. P JOIN T：筛选出该目标发票的所有 (product_id, quantity, quantity * price)
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，主要为分组聚合与按总金额排序。
-- 空间复杂度：O(n)，用于存储中间 CTE 结果。
-- ============================================================================

# Write your MySQL query statement below
WITH
    P AS (
        SELECT *
        FROM Purchases
        -- 关联购买记录与商品单价表，生成完整明细视图 P
        JOIN Products USING (product_id)
    ),
    T AS (
        SELECT invoice_id, SUM(price * quantity) AS amount
        FROM P
        GROUP BY invoice_id
        -- 按总金额降序、发票号升序取排名第一的发票
        ORDER BY 2 DESC, 1
        LIMIT 1
    )
SELECT product_id, quantity, (quantity * price) AS price
FROM P
-- 回连明细视图 P，输出目标发票中各商品的数量与小计金额
JOIN T USING (invoice_id);
