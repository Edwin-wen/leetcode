-- ============================================================================
-- 3089. 查找突发行为 - 方法一：自连接 + 分组统计
-- 
-- 【算法思路】
-- 1. 对 Posts 表按 user_id 自连接，筛选 p2.post_date 落在 [p1.post_date, p1.post_date + 6 天] 内的记录，再按 (user_id, post_id_1) 分组计数，得到以每条帖子日期为起点的连续 7 天发帖量（表 P）。
-- 2. 筛选 2024-02-01 至 2024-02-28 的发帖记录，按 user_id 分组统计总数并除以 4，得到 2 月每周平均发帖量 avg_weekly_posts（表 T）。
-- 3. 将 P 与 T 按 user_id 内连接，按用户聚合出最大 7 天发帖量 max_7day_posts，筛选满足 max_7day_posts >= avg_weekly_posts * 2 的用户并按 user_id 升序返回。
-- 
-- 【图示推演】
-- 以某用户 2 月共发 4 帖（2-01, 2-02, 2-03, 2-20）为例：
-- 表 T：avg_weekly_posts = 4 / 4 = 1.0
-- 表 P：以 2-01 为起点的 7 天窗口 [2-01, 2-07] 包含 3 帖，max_7day_posts = 3
-- 判断：3 >= 1.0 * 2 成立，该用户满足突发行为条件。
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n^2)，自连接在最坏情况下同用户两两配对。
-- 空间复杂度：O(n^2)，用于存放自连接后的中间结果。
-- ============================================================================

# Write your MySQL query statement below
WITH
    P AS (
        SELECT p1.user_id AS user_id, COUNT(1) AS cnt
        FROM Posts AS p1
        JOIN Posts AS p2
            ON p1.user_id = p2.user_id
            -- 自连接统计以每条帖子日期为起点的连续 7 天发帖数
            AND p2.post_date BETWEEN p1.post_date AND DATE_ADD(p1.post_date, INTERVAL 6 DAY)
        GROUP BY p1.user_id, p1.post_id
    ),
    T AS (
        -- 统计 2024 年 2 月 1 日至 28 日的周均发帖量（总发帖数 / 4）
        SELECT user_id, COUNT(1) / 4 AS avg_weekly_posts
        FROM Posts
        WHERE post_date BETWEEN '2024-02-01' AND '2024-02-28'
        GROUP BY 1
    )
SELECT user_id, MAX(cnt) AS max_7day_posts, avg_weekly_posts
FROM P
JOIN T USING (user_id)
GROUP BY 1
-- 筛选最大 7 天发帖量达到周均两倍及以上的用户
HAVING max_7day_posts >= avg_weekly_posts * 2
ORDER BY 1;
