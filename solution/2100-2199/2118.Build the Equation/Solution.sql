-- ============================================================================
-- 2118. 建立方程 - 方法一：CASE 格式化各项 + GROUP_CONCAT 降序拼接
-- 【算法思路】
-- 使用 CTE 将 Terms 表中的每一项按幂次 power 分类格式化：正系数前显式补 '+'，负系数自带 '-'；
-- power = 0 时仅输出带符号系数；power = 1 时追加 'X'；power > 1 时追加 'X^' 与 power。
-- 最后按 power 降序使用 GROUP_CONCAT(..., SEPARATOR '') 无分隔符拼接所有项，并在末尾拼上 '=0'。
-- 【图示推演】
-- 示例 Terms: (power=2, factor=1), (power=1, factor=-4), (power=0, factor=2)
-- CTE T 格式化: power=2 -> 「+1X^2」, power=1 -> 「-4X」, power=0 -> 「+2」
-- 按 power DESC 拼接并追加 '=0' -> 「+1X^2-4X+2=0」
-- 【复杂度分析】
-- 时间复杂度：O(N log N)，其中 N 为 Terms 表行数，主要用于按 power 降序排序。
-- 空间复杂度：O(N)，用于存储临时结果集与拼接字符串。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            power,
            -- 按幂次 0、1 和其他情况分别格式化多项式的每一项文本
            CASE power
                -- 正系数前显式拼接 '+'，常数项不带 X，一次项不带 ^1
                WHEN 0 THEN IF(factor > 0, CONCAT('+', factor), factor)
                WHEN 1 THEN CONCAT(
                    IF(factor > 0, CONCAT('+', factor), factor),
                    'X'
                )
                ELSE CONCAT(
                    IF(factor > 0, CONCAT('+', factor), factor),
                    'X^',
                    power
                )
            END AS it
        FROM Terms
    )
SELECT
    -- 按 power 降序无分隔符拼接各项，并在末尾追加 '=0'
    CONCAT(GROUP_CONCAT(it ORDER BY power DESC SEPARATOR ""), '=0') AS equation
FROM T;
