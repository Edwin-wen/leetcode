-- ============================================================================
-- 1321. 餐馆营业额变化增长 - 方法二：自连接
-- 【算法思路】
-- 提取所有互异的访问日期作为左表 a，与原表 Customer（别名 b）按 DATEDIFF(a.visited_on, b.visited_on) BETWEEN 0 AND 6 进行连接，将每个日期对应的 7 天消费记录关联起来。
-- 通过 WHERE 过滤掉早于最小日期加 6 天的记录（确保窗口满 7 天），按日期分组求和并计算均值即可。
-- 【图示推演】
-- 左表 a 取互异日期: 01-07, 01-08, ...
-- 连接条件 0 <= a.date - b.date <= 6 匹配过去 7 天全部消费记录
-- 按 a.visited_on 分组求 SUM(b.amount) 与 ROUND(SUM/7, 2)
-- 【复杂度分析】
-- 时间复杂度：O(d * n)，其中 d 为不同日期数，n 为表行数。
-- 空间复杂度：O(d)，用于分组聚合结果。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    a.visited_on,
    SUM(b.amount) AS amount,
    ROUND(SUM(b.amount) / 7, 2) AS average_amount
FROM (SELECT DISTINCT visited_on FROM customer) AS a
-- 将每个日期与过去 6 天及当日（共 7 天）的消费记录自连接
JOIN customer AS b ON DATEDIFF(a.visited_on, b.visited_on) BETWEEN 0 AND 6
-- 过滤掉不足 7 天窗口的前 6 天
WHERE a.visited_on >= (SELECT MIN(visited_on) FROM customer) + 6
GROUP BY 1
ORDER BY 1;
