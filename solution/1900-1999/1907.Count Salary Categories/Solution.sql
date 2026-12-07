-- ============================================================================
-- 1907. 按分类统计薪水 - 方法一：临时类别表 + 分组统计 + 左连接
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
-- 直接对 Accounts 表按薪水档位 GROUP BY 会遗漏账户数为 0 的分类。
-- 先用 CTE S 构造包含三个固定分类（Low / Average / High Salary）的维表，再用 CTE T 按 CASE 表达式将 Accounts 分组计数，最后 S LEFT JOIN T 并用 IFNULL 将空缺档位补 0。
-- 
-- 【图示推演】
-- S: {Low Salary, Average Salary, High Salary}
-- T (Accounts 分组): {Low Salary: 1, High Salary: 3}
-- S LEFT JOIN T + IFNULL -> Low: 1, Average: 0, High: 3
-- 
-- 【复杂度分析】
--  - 时间复杂度：O(n)，扫描 Accounts 表分组聚合并与 3 行维表连接。
--  - 空间复杂度：O(1)，结果仅有 3 个固定分类。
-- ============================================================================

# Write your MySQL query statement below
WITH
    S AS (
        -- 构造包含全部三个薪水分类的维表，防止空分类缺失
        SELECT 'Low Salary' AS category
        UNION
        SELECT 'Average Salary'
        UNION
        SELECT 'High Salary'
    ),
    T AS (
        SELECT
            -- 按薪水区间将账户划分为三个分类并分组计数
            CASE
                WHEN income < 20000 THEN "Low Salary"
                WHEN income > 50000 THEN 'High Salary'
                ELSE 'Average Salary'
            END AS category,
            COUNT(1) AS accounts_count
        FROM Accounts
        GROUP BY 1
    )
-- 左连接维表并用 IFNULL 将无账户分类补 0
SELECT category, IFNULL(accounts_count, 0) AS accounts_count
FROM S
LEFT JOIN T USING (category);
