-- ============================================================================
-- 603. 连续空余座位 - 方法二：窗口函数（LAG/LEAD）
-- 
-- 【算法思路】
-- 按 seat_id 排序后，用 LAG 与 LEAD 分别获取前一个和后一个座位的空闲状态。
-- 若当前座位与前座之和为 2，或与后座之和为 2，说明该座位与相邻座位同为空闲，满足连续空座条件。
-- 
-- 【图示推演】
-- id   free   prev+free(a)   next+free(b)
-- 1     1        NULL            1
-- 2     0         1              1
-- 3     1         1              2  <-- b=2
-- 4     1         2              2  <-- a=2, b=2
-- 5     1         2             NULL <-- a=2
-- 筛选 a=2 或 b=2 => 3, 4, 5
-- 
-- 【复杂度分析】
-- 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为座位总数。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            seat_id,
            -- 计算当前座位与前一个座位的空闲状态之和
            (free + (LAG(free) OVER (ORDER BY seat_id))) AS a,
            -- 计算当前座位与后一个座位的空闲状态之和
            (free + (LEAD(free) OVER (ORDER BY seat_id))) AS b
        FROM Cinema
    )
SELECT seat_id
FROM T
-- 只要与前座或后座同时为空闲（和为 2）即属于连续空座
WHERE a = 2 OR b = 2;
