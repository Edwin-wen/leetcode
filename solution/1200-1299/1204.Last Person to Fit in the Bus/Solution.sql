-- ============================================================================
-- 1204. 最后一个能进入巴士的人 - 方法一：自连接 + 分组过滤
-- 【算法思路】
-- 1. 将 Queue 表自连接为 a 与 b，条件 a.turn >= b.turn 将每位乘客 a 与所有不晚于他上车的乘客 b 配对。
-- 2. 按 a.person_id 分组后用 HAVING SUM(b.weight) <= 1000 筛出未超重的乘客，按 a.turn 降序取第一条即为最后一个能上巴士的人。
-- 【图示推演】
-- turn=1 Alice(250): 前缀和 250 <= 1000
-- turn=2 Alex(350): 前缀和 600 <= 1000
-- turn=3 John Cena(400): 前缀和 1000 <= 1000 <- turn 最大且未超重
-- turn=4 Marie(200): 前缀和 1200 > 1000 (被过滤)
-- 【复杂度分析】
-- 时间复杂度：O(n^2)，自连接配对规模；空间复杂度：O(n)。
-- ============================================================================

# Write your MySQL query statement below
SELECT a.person_name
FROM
    Queue AS a,
    Queue AS b
-- 自连接匹配所有不晚于乘客 a 上车的乘客 b
WHERE a.turn >= b.turn
GROUP BY a.person_id
-- 筛出累计体重不超过 1000 千克的乘客并取 turn 最大者
HAVING SUM(b.weight) <= 1000
ORDER BY a.turn DESC
LIMIT 1;
