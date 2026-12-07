-- ============================================================================
-- 2994. 发生在周五的交易 II - 方法一：递归 CTE + 左连接 + 日期函数
-- 【算法思路】
-- 由于没有消费记录的周五也需要输出总花费 0，先用递归公用表表达式生成 2023 年 11 月 1 日至 30 日的完整日期表 T。
-- 将 T 左连接 Purchases 表并筛选 DAYOFWEEK = 6 的周五，按日期分组后用 IFNULL(SUM(amount_spend), 0) 将空周五的花费补零。
-- 【图示推演】
-- 1. 递归 CTE 生成完整日期轴：2023-11-01, 2023-11-02, ..., 2023-11-30
-- 2. 过滤周五并左连接 Purchases：
--    2023-11-03 (第 1 周) -> 无匹配 -> IFNULL(NULL, 0) = 0
--    2023-11-24 (第 4 周) -> 匹配 9692 -> SUM = 9692
-- 【复杂度分析】
-- 时间复杂度 O(n + D)，D = 30 为当月天数、n 为消费记录数；空间复杂度 O(D)。
-- ============================================================================

-- 使用递归 CTE 生成 2023 年 11 月的完整日期序列
WITH RECURSIVE
    T AS (
        SELECT '2023-11-01' AS purchase_date
        UNION
        SELECT purchase_date + INTERVAL 1 DAY
        FROM T
        WHERE purchase_date < '2023-11-30'
    )
SELECT
    CEIL(DAYOFMONTH(purchase_date) / 7) AS week_of_month,
    -- 对无消费记录的周五使用 IFNULL 补零
    purchase_date,
    IFNULL(SUM(amount_spend), 0) AS total_amount
FROM T
-- 左连接消费表以确保没有交易的周五不会丢失
LEFT JOIN Purchases USING (purchase_date)
WHERE DAYOFWEEK(purchase_date) = 6
GROUP BY 2
ORDER BY 1;
