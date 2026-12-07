-- ============================================================================
-- 3052. 最大化商品 - 方法一：连接查询 + 合并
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
