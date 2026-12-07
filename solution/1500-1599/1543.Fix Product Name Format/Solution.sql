-- ============================================================================
-- 1543. 产品名称格式修复 - 方法一：CTE 规范化 + 分组聚合
-- 
-- 【题目描述】
-- 表：Sales
-- 
-- +--------------+---------+
-- | Column Name | Type |
-- +--------------+---------+
-- | sale_id | int |
-- | product_name | varchar |
-- | sale_date | date |
-- +--------------+---------+
-- sale_id 是该表具有唯一值的列
-- 该表的每一行包含了产品的名称及其销售日期
-- 
-- 因为在 2000 年该表是手工填写的，product_name 可能包含前后空格，而且包含大小写。
-- 
-- 编写一个解决方案报告每个月的销售情况：
-- 
--  - product_name 是小写字母且不包含前后空格
-- 
--  - sale_date 格式为 ('YYYY-MM')
-- 
--  - total 是产品在本月销售的次数
-- 
-- 返回结果以 product_name 升序 排列，如果有排名相同，再以 sale_date 升序 排列。
-- 
-- 查询结果格式如下所示。
-- 
-- 示例 1：
-- 
-- 输入：
-- Sales 表：
-- +---------+--------------+------------+
-- | sale_id | product_name | sale_date |
-- +---------+--------------+------------+
-- | 1 | LCPHONE | 2000-01-16 |
-- | 2 | LCPhone | 2000-01-17 |
-- | 3 | LcPhOnE | 2000-02-18 |
-- | 4 | LCKeyCHAiN | 2000-02-19 |
-- | 5 | LCKeyChain | 2000-02-28 |
-- | 6 | Matryoshka | 2000-03-31 |
-- +---------+--------------+------------+
-- 输出：
-- +--------------+-----------+-------+
-- | product_name | sale_date | total |
-- +--------------+-----------+-------+
-- | lckeychain | 2000-02 | 2 |
-- | lcphone | 2000-01 | 2 |
-- | lcphone | 2000-02 | 1 |
-- | matryoshka | 2000-03 | 1 |
-- +--------------+-----------+-------+
-- 解释：
-- 一月份售出 2 部 LcPhones。请注意，产品名称不区分大小写，且可能包含空格。
-- 二月份售出 2 个 LCKeychains 和 1 部 LCPhone。
-- 三月份售出 1 个 Matryoshka。
-- 
-- 【算法思路】
-- 1. 在公共表表达式 t 中，使用 TRIM 去除 product_name 前后空格并用 LOWER 转为小写，同时使用 DATE_FORMAT 将 sale_date 格式化为 YYYY-MM。
-- 2. 外层查询按规范化后的 product_name 与 sale_date 分组统计销售次数 COUNT(1)，并按两列升序返回结果。
-- 
-- 【图示推演】
-- Sales 原始行 : (1, 「 LCPHONE 」, 2000-01-16), (2, 「LCPhone」, 2000-01-17)
-- CTE 规范化 t : (「lcphone」, 「2000-01」), (「lcphone」, 「2000-01」)
-- GROUP BY 聚合: (「lcphone」, 「2000-01」, total=2)
-- ORDER BY 排序: 按 product_name 升序，再按 sale_date 升序输出
-- 
-- 【复杂度分析】
--  - 时间复杂度：O(n log n)，其中 n 为 Sales 表行数，分组与排序占主要开销。
--  - 空间复杂度：O(n)，用于存储规范化后的中间结果与分组哈希表。
-- ============================================================================

# Write your MySQL query statement below
WITH
    t AS (
        SELECT
            -- 去除商品名首尾空格并统一转为小写
            LOWER(TRIM(product_name)) AS product_name,
            -- 将销售日期格式化为 YYYY-MM 以便按月汇总
            DATE_FORMAT(sale_date, '%Y-%m') AS sale_date
        FROM Sales
    )
SELECT product_name, sale_date, COUNT(1) AS total
FROM t
-- 按规范化后的商品名与年月分组统计，并按两列升序排列
GROUP BY 1, 2
ORDER BY 1, 2;
