-- ============================================================================
-- 3052. 最大化商品 - 方法一：连接查询 + 合并
-- 
-- 【题目描述】
-- 表：Inventory
-- 
-- +----------------+---------+
-- | Column Name | Type |
-- +----------------+---------+
-- | item_id | int |
-- | item_type | varchar |
-- | item_category | varchar |
-- | square_footage | decimal |
-- +----------------+---------+
-- item_id 是这张表中有不同值的列。
-- 每一行包含 item id，item type，item category 和 sqaure footage。
-- 
-- Leetcode 仓库想要最大化它能够在 500,000 平方英尺的仓库中储存的商品数。他想要尽可能多地存储 主要 商品，然后用 剩下 的空间存储最大数量的 非主要 商品。
-- 
-- 编写一个解决方案来找到能够在 500,000 平方英尺的仓库中存储 主要 和 非主要 商品的数量。输出商品类型 prime_eligible 和 not_prime，以及能储存商品的最大数量。
-- 
-- 注意：
-- 
--  - 商品 数 必须是一个整数。
-- 
--  - 如果 not_prime 分类的数量是 0，你应当对这部分分类 输出 0 。
-- 
-- 返回结果表，以商品数 降序 排序。
-- 
-- 结果格式如下所示。
-- 
-- 示例 1：
-- 
-- 输入：
-- Inventory 表：
-- +---------+----------------+---------------+----------------+
-- | item_id | item_type | item_category | square_footage |
-- +---------+----------------+---------------+----------------+
-- | 1374 | prime_eligible | Watches | 68.00 |
-- | 4245 | not_prime | Art | 26.40 |
-- | 5743 | prime_eligible | Software | 325.00 |
-- | 8543 | not_prime | Clothing | 64.50 |
-- | 2556 | not_prime | Shoes | 15.00 |
-- | 2452 | prime_eligible | Scientific | 85.00 |
-- | 3255 | not_prime | Furniture | 22.60 |
-- | 1672 | prime_eligible | Beauty | 8.50 |
-- | 4256 | prime_eligible | Furniture | 55.50 |
-- | 6325 | prime_eligible | Food | 13.20 |
-- +---------+----------------+---------------+----------------+
-- 输出：
-- +----------------+-------------+
-- | item_type | item_count |
-- +----------------+-------------+
-- | prime_eligible | 5400 |
-- | not_prime | 8 |
-- +----------------+-------------+
-- 解释：
--  - prime-eligible 分类包括总计 6 件商品，总面积为 555.20 (68 + 325 + 85 + 8.50 + 55.50 + 13.20) 平方英尺。可以存放这 6 种物品的 900 件组合，总计 5400 件，占地 499,680 平方英尺。
--  - 对于 not_prime 分类，共有 4 件商品，总面积为 128.50 平方英尺。在减去 prime-eligible 商品使用的空间之后 (500,000 - 499,680 = 320)，还有放 2 件 non-prime 商品的空间，在320平方英尺的面积内，共容纳 8 个 non-prime 商品。
-- 输出表以商品数量降序排序。
-- 
-- 【算法思路】
-- 仓库总面积为 500000，需先尽可能多地存放整套 prime_eligible 商品，再用剩余空间存放整套 not_prime 商品。
-- 在 CTE 表 T 中统计 prime_eligible 的单套总面积 s（无记录时用 IFNULL 置 0）与件数 cnt。
-- 若 s > 0，prime 可放 FLOOR(500000 / s) 套，剩余空间为 500000 % s；若 s == 0，prime 为 0 件且剩余空间为 500000。
-- 用剩余空间整除 not_prime 的单套总面积再乘其件数，通过 UNION ALL 合并两类结果并按件数降序输出。
-- 
-- 【图示推演】
-- 设 prime 单套面积 s = 555.2（6 件），not_prime 单套面积 s1 = 128.5（4 件）：
--   prime 套数 = floor(500000 / 555.2) = 900 -> 件数 = 900 * 6 = 5400
--   剩余面积   = 500000 % 555.2 = 320.0
--   not_prime 套数 = floor(320.0 / 128.5) = 2 -> 件数 = 2 * 4 = 8
-- UNION ALL 合并两行并按 item_count 降序返回。
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n)，其中 n 为 Inventory 表行数，两次线性聚合即可完成。
-- 空间复杂度：O(1)，CTE T 仅包含单行汇总结果。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            -- 统计 prime_eligible 单套总面积与件数，空集时面积置 0
            IFNULL(SUM(square_footage), 0) AS s,
            COUNT(1) AS cnt
        FROM Inventory
        WHERE item_type = 'prime_eligible'
    )
SELECT
    'prime_eligible' AS item_type,
    -- 计算 prime_eligible 最大可存放件数（单套件数 * 最大整套数）
    IF(s = 0, 0, cnt * FLOOR(500000 / s)) AS item_count
FROM T
UNION ALL
SELECT
    'not_prime',
    -- 用剩余面积计算 not_prime 最大可存放件数，无记录时置 0
    IFNULL(COUNT(1) * FLOOR(IF(s = 0, 500000, 500000 % s) / SUM(square_footage)), 0)
FROM Inventory
JOIN T
WHERE item_type = 'not_prime'
ORDER BY item_count DESC, item_type DESC;
