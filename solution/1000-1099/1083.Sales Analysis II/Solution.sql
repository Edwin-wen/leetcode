-- ============================================================================
-- 1083. 销售分析 II - 方法一：内连接 + 分组条件聚合
-- 【算法思路】
-- 将 Sales 表与 Product 表按 product_id 内连接，以获取每条销售记录对应的产品名称 product_name。
-- 按 buyer_id 分组后，利用 MySQL 布尔表达式在 SUM 中自动转为 0/1 的特性，在 HAVING 中筛选同时满足「买过 S8」且「从未买过 iPhone」的买家。
-- 【图示推演】
-- 连接后按 buyer_id 分组：
--   buyer_id=1: 买过 [S8, iPhone] -> SUM(S8)=1, SUM(iPhone)=1 (排除)
--   buyer_id=2: 买过 [G4]         -> SUM(S8)=0, SUM(iPhone)=0 (排除)
--   buyer_id=3: 买过 [S8]         -> SUM(S8)=1, SUM(iPhone)=0 (保留)
-- 【复杂度分析】
-- 时间复杂度：O(n)，连接并按买家分组扫描一次；空间复杂度：O(k)，k 为不同买家数。
-- ============================================================================

# Write your MySQL query statement below
SELECT buyer_id
FROM Sales
-- 内连接产品表以获取每条销售记录的产品名称
JOIN Product USING (product_id)
GROUP BY 1
-- 条件聚合筛选出买过 S8 且从未买过 iPhone 的买家
HAVING SUM(product_name = 'S8') > 0 AND SUM(product_name = 'iPhone') = 0;
