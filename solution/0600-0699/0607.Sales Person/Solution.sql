-- ============================================================================
-- 607. 销售员 - 方法一：左连接 + 分组统计
-- 
-- 【算法思路】
-- 题目要求找出没有任何来自 RED 公司订单的销售员（包括完全没有订单的销售员）。
-- 以 SalesPerson 为主表依次左连接 Orders 与 Company，按 sales_id 分组后统计每名销售员关联的 RED 公司订单数；若无订单则 SUM 返回 NULL，通过 IFNULL(..., 0) = 0 一并保留。
-- 
-- 【图示推演】
-- SalesPerson 左连接 Orders 再左连接 Company:
--   John -> 无订单 -> c.name 为 NULL -> SUM=NULL -> IFNULL=0 (保留)
--   Amy  -> RED 订单 -> c.name='RED' -> SUM=1 (过滤)
--   Bob  -> BLUE 订单 -> c.name='BLUE' -> SUM=0 (保留)
-- 最终输出: John, Bob
-- 
-- 【复杂度分析】
-- 时间复杂度 O(S + O * log C)（哈希连接下为 O(S + O + C)），空间复杂度 O(S + O)，其中 S, O, C 分别为三张表的行数。
-- ============================================================================

# Write your MySQL query statement below
SELECT s.name
-- 以 SalesPerson 左连接 Orders，保留没有任何订单的销售员
FROM SalesPerson AS s
-- 再左连接 Company 获取订单对应的公司名称
LEFT JOIN Orders USING (sales_id)
LEFT JOIN Company AS c USING (com_id)
GROUP BY sales_id
-- 统计 RED 公司订单数，利用 IFNULL 将无订单的 NULL 视为 0 并筛选
HAVING IFNULL(SUM(c.name = 'RED'), 0) = 0;
