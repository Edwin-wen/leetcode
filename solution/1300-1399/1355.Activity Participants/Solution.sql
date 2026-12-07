-- ============================================================================
-- 1355. 活动参与者 - 方法一：分组统计 + 最值过滤
-- 【题目描述】
-- 表: Friends
-- 
-- +---------------+---------+
-- | Column Name | Type |
-- +---------------+---------+
-- | id | int |
-- | name | varchar |
-- | activity | varchar |
-- +---------------+---------+
-- id 是朋友的 id，并且在 SQL 中，是该表的主键
-- name 是朋友的名字
-- activity 是朋友参加的活动的名字
-- 
-- 表: Activities
-- 
-- +---------------+---------+
-- | Column Name | Type |
-- +---------------+---------+
-- | id | int |
-- | name | varchar |
-- +---------------+---------+
-- 在 SQL 中，id 是该表的主键
-- name 是活动的名字
-- 
-- 找出那些既没有最多，也没有最少参与者的活动的名字。
-- 
-- Activities 表中的任意活动都有在 Friends 中参与过。
-- 
-- 可以以 任何顺序 返回结果。
-- 
-- 下面是返回结果格式的例子。
-- 
-- 示例 1:
-- 
-- 输入：
-- Friends 表:
-- +------+--------------+---------------+
-- | id | name | activity |
-- +------+--------------+---------------+
-- | 1 | Jonathan D. | Eating |
-- | 2 | Jade W. | Singing |
-- | 3 | Victor J. | Singing |
-- | 4 | Elvis Q. | Eating |
-- | 5 | Daniel A. | Eating |
-- | 6 | Bob B. | Horse Riding |
-- +------+--------------+---------------+
-- Activities 表:
-- +------+--------------+
-- | id | name |
-- +------+--------------+
-- | 1 | Eating |
-- | 2 | Singing |
-- | 3 | Horse Riding |
-- +------+--------------+
-- 输出：
-- +--------------+
-- | activity |
-- +--------------+
-- | Singing |
-- +--------------+
-- 解释：
-- Eating 活动有三个人参加, 是最多人参加的活动 (Jonathan D. , Elvis Q. and Daniel A.)
-- Horse Riding 活动有一个人参加, 是最少人参加的活动 (Bob B.)
-- Singing 活动有两个人参加 (Victor J. and Jade W.)
-- 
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
