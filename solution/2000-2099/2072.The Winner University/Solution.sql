-- ============================================================================
-- 2072. 赢得比赛的大学 - 方法一：子查询计数 + CASE 判断
-- 【算法思路】
-- 分别在 NewYork 表和 California 表中使用 WHERE score >= 90 筛选优秀学生并用 COUNT(1) 统计人数。
-- 将两个单行统计结果作为派生表做笛卡尔积连接，再用 CASE WHEN 比较两校优秀学生人数输出获胜大学或平局。
-- 【图示推演】
-- 子查询 n1: SELECT COUNT(1) AS cnt FROM NewYork WHERE score >= 90  -> 例如 cnt = 2
-- 子查询 n2: SELECT COUNT(1) AS cnt FROM California WHERE score >= 90 -> 例如 cnt = 1
-- CASE 判断: n1.cnt (2) > n2.cnt (1) -> 返回 「New York University」
-- 【复杂度分析】
-- 时间复杂度：O(N + M)，其中 N、M 分别为 NewYork 和 California 表的行数。
-- 空间复杂度：O(1)，仅存储两个聚合计数值。
-- ============================================================================

# Write your MySQL query statement below
-- 使用 CASE WHEN 比较两校优秀学生人数并输出对应获胜结果
SELECT CASE
    WHEN n1.cnt > n2.cnt THEN 'New York University'
    WHEN n1.cnt < n2.cnt THEN 'California University'
    ELSE 'No Winner'
END AS winner
FROM
    -- 分别统计两张表中成绩 >= 90 的优秀学生人数
    (SELECT COUNT(1) AS cnt FROM NewYork WHERE score >= 90) AS n1,
    (SELECT COUNT(1) AS cnt FROM California WHERE score >= 90) AS n2;
