-- ============================================================================
-- 2893. 计算每个区间内的订单 - 方法一：按区间分组（整数除法）
-- 
-- 【算法思路】
-- 每 6 分钟划分为一个区间：1..6 为区间 1，7..12 为区间 2，以此类推。
-- 使用整数除法 (minute + 5) DIV 6 可将任意分钟精确映射到对应的区间编号 interval_no。
-- 按区间编号分组并对 order_count 求和，最后按 interval_no 升序返回即可。
-- 
-- 【图示推演】
-- minute=1..6  -> (minute + 5) DIV 6 = 1 -> SUM(order_count) = 0+2+4+6+1+4 = 17
-- minute=7..12 -> (minute + 5) DIV 6 = 2 -> SUM(order_count) = 1+2+4+1+4+6 = 18
-- 输出：(1, 17), (2, 18)
-- 
-- 【复杂度分析】
--  - 时间复杂度：O(n log k)，n 为记录数，k 为区间数，分组后按区间号排序。
--  - 空间复杂度：O(k)，用于分组聚合。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    -- 用整除 (minute + 5) DIV 6 将每分钟映射到所属的 6 分钟区间号
    (minute + 5) DIV 6 AS interval_no,
    -- 统计每个区间内的订单总数
    SUM(order_count) AS total_orders
FROM Orders
GROUP BY 1
ORDER BY 1;
