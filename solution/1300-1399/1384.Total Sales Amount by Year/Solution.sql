-- ============================================================================
-- 1384. 按年度列出销售总额 - 方法一：年份维表连接 + 天数拆分
-- 【算法思路】
-- 题目中销售日期范围为 2018 年到 2020 年，单条销售记录可能跨越多个年份，需要按年份拆分成多行并分别计算销售额。
-- 构造包含 2018(365天)、2019(365天)、2020(366天，闰年) 的年份维表 y，与 Sales 表按年份区间重叠条件 YEAR(period_start) <= y.YEAR <= YEAR(period_end) 进行内连接。
-- 对于匹配到的某一年：若结束年份晚于当年，则当年结束日序取整年天数 y.days_of_year，否则取 DAYOFYEAR(period_end)；若开始年份早于当年，则当年起始日序取 1，否则取 DAYOFYEAR(period_start)；两者相减加 1 即当年有效销售天数，乘以日均销售额即得年度总额。
-- 【图示推演】
-- 例: period_start='2018-12-01', period_end='2020-01-01', daily=10
-- 连接年份表 y 拆分为 3 行:
--   2018: (365 - DAYOFYEAR('2018-12-01') + 1) * 10 = 31 * 10 = 310
--   2019: (365 - 1 + 1) * 10 = 365 * 10 = 3650
--   2020: (DAYOFYEAR('2020-01-01') - 1 + 1) * 10 = 1 * 10 = 10
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，其中 n 为 Sales 表行数（年份维表仅 3 行，排序耗时 O(n log n)）。
-- 空间复杂度：O(n)，用于存储连接和排序后的结果集。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    s.product_id,
    p.product_name,
    y.YEAR AS report_year,
    s.average_daily_sales * (
        -- 计算该产品在当前年份内的有效销售天数并乘以日均销售额
        IF(YEAR(s.period_end) > y.YEAR, y.days_of_year, DAYOFYEAR(s.period_end)) - IF(
            YEAR(s.period_start) < y.YEAR,
            1,
            DAYOFYEAR(s.period_start)
        ) + 1
    ) AS total_amount
FROM Sales AS s
INNER JOIN (
    SELECT
        '2018' AS YEAR,
        365 AS days_of_year
    UNION ALL
    SELECT
        '2019' AS YEAR,
        365 AS days_of_year
    UNION ALL
    SELECT
        '2020' AS YEAR,
        -- 构造 2018-2020 三年维表，注意 2020 年为闰年共 366 天
        366 AS days_of_year
) AS y
    -- 按销售区间与年份存在交集的条件展开记录
    ON YEAR(s.period_start) <= y.YEAR AND YEAR(s.period_end) >= y.YEAR
INNER JOIN Product AS p ON p.product_id = s.product_id
-- 按商品编号与报告年份升序输出
ORDER BY s.product_id, y.YEAR;
