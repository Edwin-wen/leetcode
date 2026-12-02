-- ============================================================================
-- 1407. 排名靠前的旅行者 - 方法一：左连接 + 分组统计
-- 【算法思路】
-- 题目要求列出所有用户的累计旅行距离（包括没有行程记录的用户），因此以 Users 为左表左连接 Rides 表。
-- 按用户 id 分组后对 distance 求和，并用 IFNULL(..., 0) 将无行程用户的 NULL 转为 0；最后按 travelled_distance 降序、name 升序排序输出。
-- 【图示推演】
-- Users LEFT JOIN Rides ON u.id = r.user_id：
-- Alice (id=1) -> 行程 [120]      -> SUM=120
-- Donald(id=4) -> 无行程 (NULL)   -> IFNULL=0
-- 按第 2 列降序、第 1 列升序排序后输出全部用户
-- 【复杂度分析】
-- 时间复杂度：O((N + M) log N)，连接分组与排序；空间复杂度：O(N + M)。
-- ============================================================================

# Write your MySQL query statement below
-- 无行程记录时将 NULL 里程转换为 0
SELECT name, IFNULL(SUM(distance), 0) AS travelled_distance
FROM Users AS u
-- 左连接保留没有乘车记录的用户
LEFT JOIN Rides AS r ON u.id = r.user_id
GROUP BY u.id
-- 按旅行距离降序、姓名升序排列
ORDER BY 2 DESC, 1;
