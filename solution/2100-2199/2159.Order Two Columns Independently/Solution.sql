-- ============================================================================
-- 2159. 分别排序两列 - 方法一：窗口函数独立编号后连接
-- 
-- 【算法思路】
-- 两列需要彼此独立地排序后再按行重新对齐，不能直接对整表做联合 ORDER BY。
-- 使用两个 CTE 分别通过 ROW_NUMBER() 对 first_col 升序编号、对 second_col 降序编号，最后按行号 rk 做等值内连接即可将两列独立排序的结果拼回同一张表。
-- 
-- 【图示推演】
-- 以 Data = [(4,2), (2,3), (3,1), (1,4)] 为例：
--   CTE S (first_col 升序)： (1, rk=1), (2, rk=2), (3, rk=3), (4, rk=4)
--   CTE T (second_col 降序)：(4, rk=1), (3, rk=2), (2, rk=3), (1, rk=4)
--   按 rk 连接 -> [(1,4), (2,3), (3,2), (4,1)]
-- 
-- 【复杂度分析】
--  - 时间复杂度：O(n log n)，其中 n 为表 Data 的行数，两列各自排序均需 O(n log n)。
--  - 空间复杂度：O(n)，用于存储两个带行号的临时结果集。
-- ============================================================================

# Write your MySQL query statement below
WITH
    S AS (
        SELECT
            first_col,
            -- 对 first_col 升序排列并生成行号 rk
            ROW_NUMBER() OVER (ORDER BY first_col) AS rk
        FROM Data
    ),
    T AS (
        SELECT
            second_col,
            -- 对 second_col 降序排列并生成行号 rk
            ROW_NUMBER() OVER (ORDER BY second_col DESC) AS rk
        FROM Data
    )
SELECT first_col, second_col
FROM S
-- 按独立排序后的行号 rk 等值连接两列
JOIN T USING (rk);
