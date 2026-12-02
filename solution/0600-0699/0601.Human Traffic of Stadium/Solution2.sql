-- ============================================================================
-- 601. 体育馆的人流量 - 方法二：差值分组 + HAVING 子查询过滤
-- 
-- 【算法思路】
-- 先筛选出 people >= 100 的行，并计算分组标识 id_diff = id - ROW_NUMBER() OVER ()。
-- 随后通过子查询对 id_diff 分组统计每段连续天数，用 HAVING COUNT(*) > 2 找出长度至少为 3 的连续段编号并过滤原 CTE。
-- 
-- 【图示推演】
--   Consecutive: (id=2,diff=1), (3,1), (5,2), (6,2), (7,2), (8,2)
--   子查询 GROUP BY id_diff HAVING COUNT(*) > 2 -> 保留 id_diff = 2
--   外层过滤并按 visit_date 升序返回 id = 5, 6, 7, 8
-- 
-- 【复杂度分析】
-- 时间复杂度 O(N log N)，空间复杂度 O(N)，其中 N 为 Stadium 表行数。
-- ============================================================================

# Write your MySQL query statement below
WITH
    Consecutive AS (
        SELECT
            *,
            -- 计算 id 与行号之差 id_diff 以标识不同的连续区间
            id - ROW_NUMBER() OVER () AS id_diff
        FROM Stadium
        WHERE people >= 100
    )
SELECT id, visit_date, people
FROM Consecutive
WHERE
    -- 子查询统计各连续区间行数并筛选长度大于 2 的区间
    id_diff IN (
        SELECT id_diff
        FROM Consecutive
        GROUP BY id_diff
        HAVING COUNT(*) > 2
    )
-- 按 visit_date 升序排列最终结果
ORDER BY visit_date;
