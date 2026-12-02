-- ============================================================================
-- 180. 连续出现的数字 - 方法二：窗口函数
-- 
-- 【算法思路】
-- 使用窗口函数 LAG(num) 与 LEAD(num) 一次性取出每一行的上一行值 a 与下一行值 b。
-- 当且仅当某行同时满足 a = num 且 b = num 时，该行与前后两行共同构成长度为 3 的连续相同值段；最后用 DISTINCT 去重。
-- 
-- 【图示推演】
-- Logs: [(1,1), (2,1), (3,1), (4,2)]
--   id=1: a=NULL, num=1, b=1  -> 不满足
--   id=2: a=1,    num=1, b=1  -> a==num && b==num 命中 -> 输出 1
--   id=3: a=1,    num=1, b=2  -> 不满足
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n)，单趟窗口扫描加外层去重。
-- 空间复杂度：O(n)，CTE 临时结果表存储前后邻值。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            *,
            -- 借助窗口函数同时获取当前行上一行与下一行的 num 值
            LAG(num) OVER () AS a,
            LEAD(num) OVER () AS b
        FROM Logs
    )
SELECT DISTINCT num AS ConsecutiveNums
FROM T
-- 当且仅当当前行同时等于前后行时，该数字至少连续出现了三次
WHERE a = num AND b = num;
