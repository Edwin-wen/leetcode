-- ============================================================================
-- 1204. 最后一个能进入巴士的人 - 方法二：窗口函数累加和
-- 【算法思路】
-- 1. 在 CTE 中使用窗口函数 SUM(weight) OVER (ORDER BY turn) 按上车顺序一次扫描求出每位乘客上车后的累计体重 s。
-- 2. 过滤 s <= 1000 的记录，按累计体重 s 降序取第一条（体重均为正，s 最大即 turn 最大）即为答案。
-- 【图示推演】
-- 按 turn 排序计算窗口累计和 s: 250 -> 600 -> 1000 -> 1200
-- 筛选 s <= 1000: {Alice:250, Alex:600, John Cena:1000}
-- 按 s 降序 LIMIT 1 -> 输出 John Cena
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，窗口排序主导；空间复杂度：O(n)。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            person_name,
            -- 按 turn 顺序用窗口函数计算累计上车体重
            SUM(weight) OVER (ORDER BY turn) AS s
        FROM Queue
    )
SELECT person_name
FROM T
-- 过滤未超重乘客并取累计体重最大者（即最后上车）
WHERE s <= 1000
ORDER BY s DESC
LIMIT 1;
