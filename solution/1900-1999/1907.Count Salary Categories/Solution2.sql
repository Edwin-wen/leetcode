-- ============================================================================
-- 1907. 按分类统计薪水 - 方法二：条件求和 + UNION 合并
-- 
-- 【题目描述】
-- 表: Accounts
-- 
-- +-------------+------+
-- | 列名 | 类型 |
-- +-------------+------+
-- | account_id | int |
-- | income | int |
-- +-------------+------+
-- 在 SQL 中，account_id 是这个表的主键。
-- 每一行都包含一个银行帐户的月收入的信息。
-- 
-- 查询每个工资类别的银行账户数量。 工资类别如下：
-- 
--  - "Low Salary"：所有工资 严格低于 20000 美元。
-- 
--  - "Average Salary"： 包含 范围内的所有工资 [$20000, $50000] 。
-- 
--  -
-- 
-- "High Salary"：所有工资 严格大于 50000 美元。
-- 
-- 结果表 必须 包含所有三个类别。 如果某个类别中没有帐户，则报告 0 。
-- 
-- 按 任意顺序 返回结果表。
-- 
-- 查询结果格式如下示例。
-- 
-- 示例 1：
-- 
-- 输入：
-- Accounts 表:
-- +------------+--------+
-- | account_id | income |
-- +------------+--------+
-- | 3 | 108939 |
-- | 2 | 12747 |
-- | 8 | 87709 |
-- | 6 | 91796 |
-- +------------+--------+
-- 输出：
-- +----------------+----------------+
-- | category | accounts_count |
-- +----------------+----------------+
-- | Low Salary | 1 |
-- | Average Salary | 0 |
-- | High Salary | 3 |
-- +----------------+----------------+
-- 解释：
-- 低薪: 有一个账户 2.
-- 中等薪水: 没有.
-- 高薪: 有三个账户，他们是 3, 6和 8.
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
