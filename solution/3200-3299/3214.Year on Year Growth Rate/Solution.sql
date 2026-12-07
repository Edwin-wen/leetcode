-- ============================================================================
-- 3214. 同比增长率 - 方法一：分组统计 + 左连接
-- 【算法思路】
-- 先在 CTE 表 T 中按 product_id 与交易年份 YEAR(transaction_date) 分组，汇总每个产品每年的总支出 curr_year_spend。
-- 再将 T 自左连接，匹配同一产品且年份差为 1 的上一年记录以获取 prev_year_spend；最后按公式计算同比增速百分比并四舍五入保留两位小数，按 product_id、year 升序输出。
-- 【图示推演】
-- 表 T（按产品与年份汇总）：
-- (1234, 2019, 1500.60)  (1234, 2020, 1000.20)
-- 左连接 t1.year = t2.year + 1：
-- 2019 年无 2018 记录 -> prev=NULL, yoy_rate=NULL
-- 2020 年匹配 2019 -> prev=1500.60, yoy_rate=ROUND((1000.20-1500.60)/1500.60*100, 2)=-33.35
-- 【复杂度分析】
-- 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为交易记录条数。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        -- 按产品和年份分组汇总年度总支出
        SELECT product_id, YEAR(transaction_date) year, SUM(spend) curr_year_spend
        FROM user_transactions
        GROUP BY 1, 2
    ),
    S AS (
        SELECT t1.year, t1.product_id, t1.curr_year_spend, t2.curr_year_spend prev_year_spend
        FROM T t1
        -- 自左连接匹配同一产品上一年度的支出记录
        LEFT JOIN T t2 ON t1.product_id = t2.product_id AND t1.year = t2.year + 1
    )
SELECT
    *,
    -- 计算同比增长率百分比并保留两位小数
    ROUND((curr_year_spend - prev_year_spend) / prev_year_spend * 100, 2) yoy_rate
FROM S
ORDER BY 2, 1;
