-- ============================================================================
-- 176. 第二高的薪水 - 方法一：使用 LIMIT 语句和子查询
-- 
-- 【算法思路】
-- 「第二高」针对的是去重后的不同薪水，若不同薪水总数不足 2 个，结果必须返回包含单个 NULL 的一行而非空结果集。
-- 内层子查询先用 DISTINCT 对 salary 去重并按降序排列，再通过 LIMIT 1, 1（跳过第 1 条取第 2 条）取出第二高薪水；
-- 外层再套一层标量子查询 SELECT (...) AS SecondHighestSalary，当内层返回空集时自动转换为单行 NULL。
-- 
-- 【图示推演】
-- 例1 Employee.salary = [100, 200, 300]
--   DISTINCT DESC -> [300, 200, 100] -> LIMIT 1, 1 取偏移 1 -> 200
-- 例2 Employee.salary = [100]
--   DISTINCT DESC -> [100] -> LIMIT 1, 1 为空集 -> 外层 SELECT 转成 NULL
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，主要开销为去重及按薪水降序排序（n 为表行数）。
-- 空间复杂度：O(n)，用于去重与排序临时结果。
-- ============================================================================

# Write your MySQL query statement below
-- 外层标量子查询确保内层无结果时仍输出一行 NULL
SELECT (
    SELECT DISTINCT salary
    FROM Employee
    ORDER BY salary DESC
    -- LIMIT 1, 1 等价于 OFFSET 1 LIMIT 1，跳过最高薪水取第二高
    LIMIT 1, 1
) AS SecondHighestSalary;
