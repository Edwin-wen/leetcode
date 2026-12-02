-- ============================================================================
-- 620. 有趣的电影 - 方法一：条件筛选 + 排序
-- 
-- 【算法思路】
-- 根据题意直接过滤满足两个独立条件的电影行：description 不等于 'boring'，且 id 为奇数（利用按位与 id & 1 = 1 判断）。
-- 最后按第 4 列 rating 降序排列输出全部字段。
-- 
-- 【图示推演】
-- Cinema:
--   (1, War,        great 3D,    8.9) -> 奇数且非 boring -> 保留
--   (2, Science,    fiction,     8.5) -> 偶数 -> 过滤
--   (3, irish,      boring,      6.2) -> boring -> 过滤
--   (5, House card, Interesting, 9.1) -> 奇数且非 boring -> 保留
-- 按 rating 降序 => id=5 (9.1), id=1 (8.9)
-- 
-- 【复杂度分析】
-- 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为 Cinema 表的行数。
-- ============================================================================

# Write your MySQL query statement below
SELECT *
FROM Cinema
-- 筛选描述不为 boring 且 id 最低位为 1（奇数）的电影
WHERE description != 'boring' AND id & 1 = 1
-- 按第 4 列评分 rating 降序排列
ORDER BY 4 DESC;
