-- ============================================================================
-- 1164. 指定日期的产品价格 - 方法二：LEFT JOIN + 窗口函数 RANK
-- 【算法思路】
-- 先将所有去重产品左连接 change_date <= 2019-08-16 的改价记录，确保未在截止日前改价的产品仍保留一行（价格为 NULL）。
-- 再按 product_id 分区、change_date 降序计算 RANK() 排名 rk，取 rk = 1 即为最新改价（或唯一的 NULL 行），最后用 IFNULL(..., 10) 输出价格。
-- 【图示推演】
-- 按 product_id 分区、change_date 降序排名：
--   product 1: (08-16, 35, rk=1), (08-15, 30, rk=2), ...
--   product 2: (08-14, 50, rk=1)
--   product 3: (NULL, NULL, rk=1) -> IFNULL 转为 10。
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，窗口函数分区排序；空间复杂度：O(n)。
-- ============================================================================

# Write your MySQL query statement below
WITH
    P AS (
        SELECT p1.product_id, new_price, change_date
        FROM (
            SELECT DISTINCT product_id
            FROM Products
        ) AS p1
        -- 左连接截止日期前的改价记录，保留未改价产品
        LEFT JOIN Products AS p2 ON p1.product_id = p2.product_id AND p2.change_date <= '2019-08-16'
    ),
    T AS (
        SELECT
            *,
            -- 按产品分区、改价日期降序排名，最新记录排名为 1
            RANK() OVER (
                PARTITION BY product_id
                ORDER BY change_date DESC
            ) AS rk
        FROM P
    )
-- 取 rk = 1 的最新价格，无改价记录则补默认价 10
SELECT product_id, IFNULL(new_price, 10) AS price
FROM T
WHERE rk = 1;
