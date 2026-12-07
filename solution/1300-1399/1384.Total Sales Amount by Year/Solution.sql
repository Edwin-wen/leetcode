-- ============================================================================
-- 1384. 按年度列出销售总额 - 方法一：年份维表连接 + 天数拆分
-- 【题目描述】
-- Product 表：
-- 
-- +---------------+---------+
-- | Column Name | Type |
-- +---------------+---------+
-- | product_id | int |
-- | product_name | varchar |
-- +---------------+---------+
-- product_id 是这张表的主键(具有唯一值的列)。
-- product_name 是产品的名称。
-- 
-- Sales 表：
-- 
-- +---------------------+---------+
-- | Column Name | Type |
-- +---------------------+---------+
-- | product_id | int |
-- | period_start | date |
-- | period_end | date |
-- | average_daily_sales | int |
-- +---------------------+---------+
-- product_id 是这张表的主键(具有唯一值的列)。
-- period_start 和 period_end 是该产品销售期的起始日期和结束日期，且这两个日期包含在销售期内。
-- average_daily_sales 列存储销售期内该产品的日平均销售额。
-- 销售日期范围为2018年到2020年。
-- 
-- 编写解决方案，找出每个产品每年的总销售额，并包含 product_id , product_name , report_year 以及 total_amount 。
-- 
-- 返回结果并按 product_id 和 report_year 排序。
-- 
-- 返回结果格式如下例所示。
-- 
-- 示例 1：
-- 
-- 输入：
-- Product table:
-- +------------+--------------+
-- | product_id | product_name |
-- +------------+--------------+
-- | 1 | LC Phone |
-- | 2 | LC T-Shirt |
-- | 3 | LC Keychain |
-- +------------+--------------+
-- Sales table:
-- +------------+--------------+-------------+---------------------+
-- | product_id | period_start | period_end | average_daily_sales |
-- +------------+--------------+-------------+---------------------+
-- | 1 | 2019-01-25 | 2019-02-28 | 100 |
-- | 2 | 2018-12-01 | 2020-01-01 | 10 |
-- | 3 | 2019-12-01 | 2020-01-31 | 1 |
-- +------------+--------------+-------------+---------------------+
-- 输出：
-- +------------+--------------+-------------+--------------+
-- | product_id | product_name | report_year | total_amount |
-- +------------+--------------+-------------+--------------+
-- | 1 | LC Phone | 2019 | 3500 |
-- | 2 | LC T-Shirt | 2018 | 310 |
-- | 2 | LC T-Shirt | 2019 | 3650 |
-- | 2 | LC T-Shirt | 2020 | 10 |
-- | 3 | LC Keychain | 2019 | 31 |
-- | 3 | LC Keychain | 2020 | 31 |
-- +------------+--------------+-------------+--------------+
-- 解释：
-- LC Phone 在 2019-01-25 至 2019-02-28 期间销售，该产品销售时间总计35天。销售总额 35*100 = 3500。
-- LC T-shirt 在 2018-12-01 至 2020-01-01 期间销售，该产品在2018年、2019年、2020年的销售时间分别是31天、365天、1天，2018年、2019年、2020年的销售总额分别是31*10=310、365*10=3650、1*10=10。
-- LC Keychain 在 2019-12-01 至 2020-01-31 期间销售，该产品在2019年、2020年的销售时间分别是：31天、31天，2019年、2020年的销售总额分别是31*1=31、31*1=31。
-- 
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
