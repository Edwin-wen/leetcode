-- ============================================================================
-- 3626. 查找库存不平衡的店铺 - 方法一：窗口函数 + 连接
-- 【算法思路】
-- 利用窗口函数按 store_id 分组：分别按价格降序、数量降序排名得到每店最贵商品（rk1 = 1），按价格升序、数量降序排名得到每店最便宜商品（rk2 = 1），并统计每店商品总数 cnt。
-- 筛选 cnt >= 3 的店铺，将最贵商品表与最便宜商品表按 store_id 连接且满足最贵商品库存严格小于最便宜商品库存，计算四舍五入到两位小数的不平衡比，再连接 stores 表并按要求排序。
-- 【图示推演】
-- inventory 按 store_id 分区：
--   rk1 = RANK() OVER (PARTITION BY store_id ORDER BY price DESC, quantity DESC) -> 最贵商品 P1(cnt>=3)
--   rk2 = RANK() OVER (PARTITION BY store_id ORDER BY price ASC, quantity DESC)  -> 最便宜商品 P2
--   P1 JOIN P2 (p1.quantity < p2.quantity) JOIN stores -> 计算 ROUND(p2.quantity / p1.quantity, 2)
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，主要由窗口函数排序和最终结果排序决定；空间复杂度：O(n)，用于存储中间结果集。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            store_id,
            product_name,
            quantity,
            -- 按价格降序、数量降序排名，选出每店最贵商品
            RANK() OVER (
                PARTITION BY store_id
                ORDER BY price DESC, quantity DESC
            ) rk1,
            -- 按价格升序、数量降序排名，选出每店最便宜商品
            RANK() OVER (
                PARTITION BY store_id
                ORDER BY price, quantity DESC
            ) rk2,
            -- 统计每家店铺的商品总种类数
            COUNT(1) OVER (PARTITION BY store_id) cnt
        FROM inventory
    ),
    P1 AS (
        SELECT *
        FROM T
        WHERE rk1 = 1 AND cnt >= 3
    ),
    P2 AS (
        SELECT *
        FROM T
        WHERE rk2 = 1
    )
SELECT
    s.store_id store_id,
    store_name,
    location,
    p1.product_name most_exp_product,
    p2.product_name cheapest_product,
    ROUND(p2.quantity / p1.quantity, 2) imbalance_ratio
FROM P1 p1
-- 连接最贵与最便宜商品，筛选最贵库存少于最便宜库存的店铺
JOIN P2 p2 ON p1.store_id = p2.store_id AND p1.quantity < p2.quantity
JOIN stores s ON p1.store_id = s.store_id
ORDER BY imbalance_ratio DESC, store_name;
