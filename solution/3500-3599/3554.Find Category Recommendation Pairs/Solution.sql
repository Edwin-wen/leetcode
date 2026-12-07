-- ============================================================================
-- 3554. 查找类别推荐对 - 方法一：连接 + 分组聚合
-- 【算法思路】
-- 先将 ProductPurchases 与 ProductInfo 按 product_id 内连接，并对 (user_id, category) 去重，得到每个用户购买过的所有不重复商品类别。
-- 将该表按相同 user_id 自连接，并限定 category1 < category2，枚举出每位用户同时购买的所有有序类别对。
-- 按 (category1, category2) 分组统计不同用户数 customer_count，筛选 customer_count >= 3 的记录，最后按 customer_count 降序、category1 升序、category2 升序排序输出。
-- 【图示推演】
-- 1. 连接去重：user_category = {(u1, A), (u1, B), (u2, A), (u2, B), (u3, A), (u3, B)}
-- 2. 同用户自连接 (category1 < category2)：生成 (u1, A, B), (u2, A, B), (u3, A, B)
-- 3. 分组聚合与筛选：(A, B) 对应 3 名不同用户 >= 3 -> 输出 (A, B, 3)
-- 【复杂度分析】
-- 时间复杂度：取决于表连接与分组排序，约为 O(U * C^2 + K log K)，其中 U 为用户数，C 为单用户购买类别数，K 为候选类别对数。
-- 空间复杂度：O(U * C^2)，用于存储用户类别对中间结果。
-- ============================================================================

# Write your MySQL query statement below
WITH
    -- CTE user_category：连接两表并去重得到每位用户购买的类别
    user_category AS (
        SELECT DISTINCT
            user_id,
            category
        FROM ProductPurchases
        JOIN ProductInfo USING (product_id)
    ),
    -- CTE pair_per_user：同用户自连接并限定 a.category < b.category 构造有序类别对
    pair_per_user AS (
        SELECT
            a.user_id,
            a.category AS category1,
            b.category AS category2
        FROM user_category AS a
        JOIN user_category AS b ON a.user_id = b.user_id AND a.category < b.category
    )
-- 按类别对分组统计去重用户数，筛选 >= 3 并按数量降序、类别升序排列
SELECT category1, category2, COUNT(DISTINCT user_id) AS customer_count
FROM pair_per_user
GROUP BY 1, 2
HAVING customer_count >= 3
ORDER BY 3 DESC, 1, 2;
