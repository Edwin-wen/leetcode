-- ============================================================================
-- 2324. 产品销售分析 IV - 方法一：分组聚合 + 窗口函数 RANK
-- 【算法思路】
-- 先将 Sales 表与 Product 表按 product_id 内连接，按 (user_id, product_id) 分组汇总每个用户在各产品上的总消费额 SUM(quantity * price)。
-- 在公用表表达式 T 中使用 RANK() 窗口函数，按 user_id 分区并按总消费额降序编号（并列最高均获排名 1）。
-- 外层查询筛选 rk = 1 的记录，即每个用户消费最多的所有产品。
-- 【图示推演】
-- user 101: product 1 花费 10*10=100, product 2 花费 5*25=125 -> rk(prod 2)=1
-- 若某用户两产品均花费 125，RANK() 均赋值为 1
-- WHERE rk = 1 -> 保留所有消费额并列最高的产品
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，分组聚合与窗口函数排序占主导。
-- 空间复杂度：O(n)，CTE 与窗口计算临时表占用线性空间。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            user_id,
            product_id,
            -- 按用户分区、按产品总消费额降序排名，并列最高均为 1
            RANK() OVER (
                PARTITION BY user_id
                ORDER BY SUM(quantity * price) DESC
            ) AS rk
        FROM Sales
        -- 关联产品表获取单价并按 (user_id, product_id) 分组
        JOIN Product USING (product_id)
        GROUP BY 1, 2
    )
SELECT user_id, product_id
FROM T
-- 筛选每个用户消费额排名第一的所有产品
WHERE rk = 1;
