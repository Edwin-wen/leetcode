-- ============================================================================
-- 1355. 活动参与者 - 方法一：分组统计 + 最值过滤
-- 【算法思路】
-- 利用 CTE 按 activity 分组统计每项活动的参与人数 cnt。
-- 在外层查询中通过子查询求出最小人数与最大人数，筛选出严格介于两者之间的活动名。
-- 【图示推演】
-- Friends 按 activity 分组:
-- Eating: 3, Singing: 2, Horse Riding: 1
-- MIN(cnt)=1, MAX(cnt)=3 -> 仅 Singing (2) 严格介于 1 和 3 之间
-- 【复杂度分析】
-- 时间复杂度：O(n)，空间复杂度：O(k)，其中 n 为 Friends 表行数，k 为活动数。
-- ============================================================================

# Write your MySQL query statement below
WITH
    t AS (
        -- 按活动分组统计各自参与人数
        SELECT activity, COUNT(1) AS cnt
        FROM Friends
        GROUP BY activity
    )
SELECT activity
FROM t
-- 过滤掉参与人数最多和最少的活动
WHERE cnt > (SELECT MIN(cnt) FROM t) AND cnt < (SELECT MAX(cnt) FROM t);
