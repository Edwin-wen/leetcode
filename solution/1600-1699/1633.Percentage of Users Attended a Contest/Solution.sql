-- ============================================================================
-- 1633. 各赛事的用户注册率 - 方法一：分组计数 + 标量子查询
-- 【算法思路】
-- 每个赛事的注册率等于该赛事在 Register 表中的报名人数除以 Users 表的总用户数再乘以 100。
-- 对 Register 表按 contest_id 分组统计 COUNT(1)，用标量子查询 (SELECT COUNT(1) FROM Users) 获取总用户数，使用 ROUND(..., 2) 保留两位小数，最后按 percentage 降序、contest_id 升序排列。
-- 【图示推演】
-- 以 Users 共 3 人，Register 中赛事 208 有 3 人、赛事 209 有 2 人为例：
-- 赛事 208：ROUND(3 * 100 / 3, 2) = 100.00
-- 赛事 209：ROUND(2 * 100 / 3, 2) = 66.67
-- 按 percentage DESC, contest_id ASC 排序输出
-- 【复杂度分析】
-- 时间复杂度：O(U + R log R)，其中 U 为 Users 行数，R 为 Register 行数（分组与排序）。
-- 空间复杂度：O(C)，其中 C 为不同赛事的数量。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    contest_id,
    -- 用当前赛事报名人数除以标量子查询求得的总用户数，计算百分率并保留两位小数
    ROUND(COUNT(1) * 100 / (SELECT COUNT(1) FROM Users), 2) AS percentage
FROM Register
-- 按 contest_id 分组，并按注册率降序、赛事编号升序排列
GROUP BY 1
ORDER BY 2 DESC, 1;
