-- ============================================================================
-- 619. 只出现一次的最大数字 - 方法二：分组 + CASE 表达式
-- 
-- 【算法思路】
-- 按 num 分组后，在 SELECT 中通过 CASE WHEN COUNT(1) = 1 THEN num ELSE NULL END 将出现多次的数字映射为 NULL。
-- 随后按该表达式降序排列并取第一行（MySQL 降序时 NULL 排在最后），若所有数字都出现多次则仅剩 NULL，从而自然输出 NULL。
-- 
-- 【图示推演】
-- MyNumbers: [8, 8, 1, 6]
--   GROUP BY num:
--     8 (cnt=2) -> NULL
--     1 (cnt=1) -> 1
--     6 (cnt=1) -> 6
--   ORDER BY 1 DESC LIMIT 1 => 6（全 NULL 时返回 NULL）
-- 
-- 【复杂度分析】
-- 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为表行数。
-- ============================================================================

# Write your MySQL query statement below
-- 出现次数为 1 时保留原数字，否则置为 NULL
SELECT CASE
    WHEN COUNT(1) = 1 THEN num
    ELSE NULL
END AS num
FROM MyNumbers
-- 按数字分组统计频次
GROUP BY num
-- 按单一数字降序排列（NULL 排在末尾）并取第一行
ORDER BY 1 DESC
LIMIT 1;
