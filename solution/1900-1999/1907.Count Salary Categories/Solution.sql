-- ============================================================================
-- 1907. 按分类统计薪水 - 方法一：临时类别表 + 分组统计 + 左连接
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
