-- ============================================================================
-- 1082. 销售分析 I - 方法一：分组求和 + ALL 子查询
-- 【算法思路】
-- 按 seller_id 分组并对 price 求和得到每位销售者的总销售额。
-- 由于总销售额最高者可能并列，在 HAVING 子句中使用 SUM(price) >= ALL (各卖家总销售额子查询) 选出所有达到最大值的卖家。
-- 【图示推演】
-- Sales 按 seller_id 分组求和：
--   seller_id=1 -> 2800, seller_id=2 -> 800, seller_id=3 -> 2800
-- 子查询返回总销售额集合 {2800, 800, 2800}
-- 外层 HAVING SUM(price) >= ALL -> 保留 seller_id = 1, 3
-- 【复杂度分析】
-- 时间复杂度：O(n)，分组聚合与比较；空间复杂度：O(k)，k 为不同卖家数。
-- ============================================================================

# Write your MySQL query statement below
SELECT seller_id
FROM Sales
-- 按销售者分组统计各自的总销售额
GROUP BY seller_id
HAVING
    -- 筛选总销售额大于等于所有卖家总销售额的分组，保留并列第一
    SUM(price) >= ALL (
        SELECT SUM(price)
        FROM Sales
        GROUP BY seller_id
    );
