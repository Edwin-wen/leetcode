-- ============================================================================
-- 603. 连续空余座位 - 方法三：滑动窗口求和
-- 
-- 【算法思路】
-- 利用窗口范围 ROWS BETWEEN 1 PRECEDING AND 1 FOLLOWING 统计当前座位及左右相邻共最多三个座位中的空座数量 cnt。
-- 若当前座位空闲（free = 1）且窗口内空座数 cnt > 1，则必存在至少一个相邻空座，从而筛选出所有连续空座。
-- 
-- 【图示推演】
-- id   free   窗口 [i-1..i+1] 空座数 cnt
-- 1     1     [1, 0] -> cnt=1 (不满足 cnt>1)
-- 2     0     [1, 0, 1] -> free=0
-- 3     1     [0, 1, 1] -> cnt=2 (满足)
-- 4     1     [1, 1, 1] -> cnt=3 (满足)
-- 5     1     [1, 1] -> cnt=2 (满足)
-- 
-- 【复杂度分析】
-- 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为座位总数。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            *,
            -- 使用前后各 1 行的滑动窗口统计局部三连座位中的空座数
            SUM(free = 1) OVER (
                ORDER BY seat_id
                ROWS BETWEEN 1 PRECEDING AND 1 FOLLOWING
            ) AS cnt
        FROM Cinema
    )
SELECT seat_id
FROM T
-- 当前座位空闲且局部窗口内还有其他空座时保留，并按编号升序输出
WHERE free = 1 AND cnt > 1
ORDER BY 1;
