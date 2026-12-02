-- ============================================================================
-- 1907. 按分类统计薪水 - 方法二：条件求和 + UNION 合并
-- 
-- 【算法思路】
-- 三个薪水分类互斥且固定为 3 行，无需构造维表和左连接，直接分别用条件表达式 SUM(condition) 统计每个分类的账户数。
-- 使用 IFNULL(..., 0) 防止表为空时 SUM 返回 NULL，最后通过 UNION 将三条分类统计结果合并输出。
-- 
-- 【图示推演】
-- 查询 1: SUM(income < 20000) -> ('Low Salary', 1)
-- 查询 2: SUM(income BETWEEN 20000 AND 50000) -> ('Average Salary', 0)
-- 查询 3: SUM(income > 50000) -> ('High Salary', 3)
-- UNION 合并输出三行结果
-- 
-- 【复杂度分析】
--  - 时间复杂度：O(n)，对 Accounts 表执行三次条件聚合扫描。
--  - 空间复杂度：O(1)，仅输出 3 行结果。
-- ============================================================================

# Write your MySQL query statement below
-- 条件求和统计低薪账户数，并用 UNION 合并其余两档
SELECT 'Low Salary' AS category, IFNULL(SUM(income < 20000), 0) AS accounts_count FROM Accounts
UNION
SELECT
    'Average Salary' AS category,
    -- 统计中等薪水 [20000, 50000] 区间账户数，空表时补 0
    IFNULL(SUM(income BETWEEN 20000 AND 50000), 0) AS accounts_count
FROM Accounts
UNION
SELECT 'High Salary' AS category, IFNULL(SUM(income > 50000), 0) AS accounts_count FROM Accounts;
