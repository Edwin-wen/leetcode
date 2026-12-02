-- ============================================================================
-- 601. 体育馆的人流量 - 方法一：等差差值分组 + 窗口计数
-- 
-- 【算法思路】
-- 先过滤出所有 people >= 100 的记录，并为这些记录按 id 升序分配行号 ROW_NUMBER()。
-- 对于一段 id 连续的记录，其 id 与行号之差 id - ROW_NUMBER() 保持恒定。
-- 因此以该差值 rk 分区并用窗口函数 COUNT(1) OVER (PARTITION BY rk) 统计连续段长度，筛选 cnt >= 3 的记录并按日期升序输出。
-- 
-- 【图示推演】
--   people >= 100 的行: id = [2, 3, 5, 6, 7, 8]
--   ROW_NUMBER()      : rn = [1, 2, 3, 4, 5, 6]
--   差值 rk = id - rn :      [1, 1, 2, 2, 2, 2] -> 组 1 长 2(<3), 组 2 长 4(>=3)
--   输出 id = 5, 6, 7, 8
-- 
-- 【复杂度分析】
-- 时间复杂度 O(N log N)，空间复杂度 O(N)，其中 N 为 Stadium 表行数。
-- ============================================================================

# Write your MySQL query statement below
WITH
    S AS (
        SELECT
            *,
            -- 用 id 减去按 id 排序的行号，连续的 id 将得到相同的分组差值 rk
            id - (ROW_NUMBER() OVER (ORDER BY id)) AS rk
        FROM Stadium
        WHERE people >= 100
    ),
    T AS (SELECT *, COUNT(1) OVER (PARTITION BY rk) AS cnt FROM S)
SELECT id, visit_date, people
FROM T
-- 保留所在连续段长度至少为 3 的所有记录
WHERE cnt >= 3
ORDER BY 1;
