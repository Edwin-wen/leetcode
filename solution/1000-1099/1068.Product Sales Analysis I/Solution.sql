-- ============================================================================
-- 1068. 产品销售分析 I - 方法一：内连接查询
-- 
-- 【算法思路】
-- 销售记录表 Sales 包含年份 year 与价格 price，产品表 Product 包含产品名称 product_name，两张表通过外键 product_id 一一关联。
-- 使用 JOIN 按 product_id 将 Sales 与 Product 进行等值内连接，并直接选取题目要求的三列输出即可。
-- 
-- 【图示推演】
-- Sales (product_id=100, year=2008, price=5000)  JOIN  Product (product_id=100, product_name=「Nokia」)
--   匹配键 product_id = 100
--   输出行: (「Nokia」, 2008, 5000)
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n + m)（哈希连接）或 O(n log m)（索引连接），其中 n、m 分别为两表行数；空间复杂度：O(1)（流式连接）或 O(m)（哈希表）。
-- ============================================================================

# Write your MySQL query statement below
SELECT product_name, year, price
FROM Sales
-- 按公共字段 product_id 内连接 Sales 与 Product 表以获取产品名称
JOIN Product USING (product_id);
