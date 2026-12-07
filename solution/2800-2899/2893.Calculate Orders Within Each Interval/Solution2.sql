-- ============================================================================
-- 2893. 计算每个区间内的订单 - 方法二：按区间分组（FLOOR 向下取整）
-- 
-- 【算法思路】
-- 与方法一核心思路一致，通过 FLOOR((minute + 5) / 6) 计算每条记录所属的 6 分钟区间号。
-- 按区间号分组统计订单总数 SUM(order_count)，并按区间号升序输出。
-- 
-- 【图示推演】
-- minute=1..6  -> FLOOR((minute + 5) / 6) = 1 -> total_orders = 17
-- minute=7..12 -> FLOOR((minute + 5) / 6) = 2 -> total_orders = 18
-- 按 interval_no 升序输出两行结果
-- 
-- 【复杂度分析】
--  - 时间复杂度：O(n log k)，n 为记录数，k 为区间数。
--  - 空间复杂度：O(k)，用于分组聚合。
-- ============================================================================

SELECT
    -- 用 FLOOR((minute + 5) / 6) 计算所属区间号并按此分组求和
    FLOOR((minute + 5) / 6) AS interval_no,
    SUM(order_count) AS total_orders
FROM Orders
GROUP BY 1
ORDER BY 1;
