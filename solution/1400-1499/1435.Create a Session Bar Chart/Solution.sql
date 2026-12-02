-- ============================================================================
-- 1435. 制作会话柱状图 - 方法一：多区间条件统计 + UNION
-- 【算法思路】
-- 题目要求统计四个固定时长区间 [0-5>、[5-10>、[10-15> 和 15 or more 的会话数，且数量为 0 的区间也必须输出。
-- 若直接 GROUP BY 可能漏掉计数为 0 的空区间，因此对四个区间分别使用 WHERE + COUNT(1) 统计，再用 UNION 合并结果。
-- 【图示推演】
-- Sessions duration = [30, 199, 299, 580, 1000] (单位：秒)
--   duration < 300        -> [0-5>     : 30, 199, 299 -> total = 3
--   300 <= duration < 600 -> [5-10>    : 580          -> total = 1
--   600 <= duration < 900 -> [10-15>   : 无           -> total = 0
--   900 <= duration       -> 15 or more: 1000         -> total = 1
-- 【复杂度分析】
-- 时间复杂度 O(n)，空间复杂度 O(1)，其中 n 为 Sessions 表的记录数。
-- ============================================================================

-- 统计时长在 [0, 5) 分钟（即 < 300 秒）的会话数
SELECT '[0-5>' AS bin, COUNT(1) AS total FROM Sessions WHERE duration < 300
UNION
-- 统计时长在 [5, 10) 分钟（即 300 ~ 599 秒）的会话数
SELECT '[5-10>' AS bin, COUNT(1) AS total FROM Sessions WHERE 300 <= duration AND duration < 600
UNION
-- 统计时长在 [10, 15) 分钟（即 600 ~ 899 秒）的会话数
SELECT '[10-15>' AS bin, COUNT(1) AS total FROM Sessions WHERE 600 <= duration AND duration < 900
UNION
-- 统计时长大于等于 15 分钟（即 >= 900 秒）的会话数
SELECT '15 or more' AS bin, COUNT(1) AS total FROM Sessions WHERE 900 <= duration;
