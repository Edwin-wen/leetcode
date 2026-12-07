-- ============================================================================
-- 2993. 发生在周五的交易 I - 方法一：日期函数 + 分组聚合
-- 【算法思路】
-- 使用 DATE_FORMAT(purchase_date, '%Y%m') = '202311' 限定 2023 年 11 月，结合 DAYOFWEEK(purchase_date) = 6 筛选出星期五的消费记录。
-- 通过 CEIL(DAYOFMONTH(purchase_date) / 7) 计算每个周五属于当月第几周，按日期分组求和并按周次升序输出。
-- 【图示推演】
-- 2023 年 11 月的星期五日期与周次映射：
--   2023-11-03 -> DAYOFMONTH=3  -> CEIL(3/7)=1  (第 1 周)
--   2023-11-10 -> DAYOFMONTH=10 -> CEIL(10/7)=2 (第 2 周)
--   2023-11-17 -> DAYOFMONTH=17 -> CEIL(17/7)=3 (第 3 周)
--   2023-11-24 -> DAYOFMONTH=24 -> CEIL(24/7)=4 (第 4 周)
-- 仅保留表中有记录的周五，按 purchase_date 分组汇总 amount_spend。
-- 【复杂度分析】
-- 时间复杂度 O(n + k log k)，n 为记录数、k 为有交易的周五数量（至多 5）；空间复杂度 O(k)。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    -- 根据日期在当月中的天数向上取整计算周次
    CEIL(DAYOFMONTH(purchase_date) / 7) AS week_of_month,
    purchase_date,
    SUM(amount_spend) AS total_amount
FROM Purchases
-- 筛选 2023 年 11 月且为星期五（DAYOFWEEK=6）的消费记录
WHERE DATE_FORMAT(purchase_date, '%Y%m') = '202311' AND DAYOFWEEK(purchase_date) = 6
GROUP BY 2
ORDER BY 1;
