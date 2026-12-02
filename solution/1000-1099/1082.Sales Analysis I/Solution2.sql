-- ============================================================================
-- 1082. 销售分析 I - 方法二：分组求和 + 窗口函数 RANK()
-- 【算法思路】
-- 在 CTE 中按 seller_id 分组计算总销售额，并使用窗口函数 RANK() OVER (ORDER BY SUM(price) DESC) 按总销售额降序排名。
-- 最高销售额的卖家（含并列）都会获得 rk = 1，外层直接过滤 WHERE rk = 1 输出即可。
-- 【图示推演】
-- CTE 分组求和并按总销售额降序 RANK()：
--   seller_id=1 (2800) -> rk=1
--   seller_id=3 (2800) -> rk=1
--   seller_id=2 (800)  -> rk=3
-- 外层 WHERE rk = 1 -> 输出 seller_id = 1, 3
-- 【复杂度分析】
-- 时间复杂度：O(n + k log k)，分组求和后对 k 个卖家排序；空间复杂度：O(k)。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            seller_id,
            SUM(price) AS tot,
            -- 按总销售额降序计算并列排名，最高销售额排名为 1
            RANK() OVER (ORDER BY SUM(price) DESC) AS rk
        FROM Sales
        GROUP BY seller_id
    )
SELECT seller_id
FROM T
-- 筛出排名为 1 的全部销售者
WHERE rk = 1;
