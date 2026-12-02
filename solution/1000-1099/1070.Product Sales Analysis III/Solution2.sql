-- ============================================================================
-- 1070. 产品销售分析 III - 方法二：窗口函数 RANK()
-- 【算法思路】
-- 利用窗口函数 RANK() OVER (PARTITION BY product_id ORDER BY year) 在同一趟扫描中为每个产品的销售记录按年份排名。
-- 最早年份的排名 rk = 1，且同一年份的多条并列记录都会获得 rk = 1，外层只需筛选 rk = 1 即可完整保留首年所有记录。
-- 【图示推演】
-- 按 product_id 分区并按 year 排序打分：
--   product_id=100: (2008 -> rk=1), (2008 -> rk=1), (2009 -> rk=3)
--   product_id=200: (2011 -> rk=1)
-- 外层 WHERE rk = 1 -> 输出所有首年并列记录
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，分区内按年份排序；空间复杂度：O(n)，用于窗口排序与临时 CTE 结果。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            *,
            -- 按产品分区、按年份升序计算并列排名，最早年份排名为 1
            RANK() OVER (
                PARTITION BY product_id
                ORDER BY year
            ) AS rk
        FROM Sales
    )
SELECT product_id, year AS first_year, quantity, price
FROM T
-- 仅保留排名为 1 的首年全部销售记录
WHERE rk = 1;
