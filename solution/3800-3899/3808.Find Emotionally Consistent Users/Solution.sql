-- ============================================================================
-- 3808. 寻找情绪一致的用户 - 方法一：分组统计 + 连接查询
-- 【算法思路】
-- 先按 (user_id, reaction) 分组，得到每个用户在每种反应类型上的出现次数表 t。
-- 在 t 上按 user_id 聚合出最大单一反应次数 mx_cnt 与总反应次数 total_cnt，并筛选 total_cnt >= 5 且 5 * mx_cnt >= 3 * total_cnt（即占比 >= 0.60）的用户构成表 s。
-- 将 s 与 t 按 user_id 且 cnt = mx_cnt 连接，取回主导反应类型，最后按 reaction_ratio 降序、user_id 升序输出。
-- 【图示推演】
-- reactions 明细表 -> 按 (user_id, reaction) 分组得表 t：
--   user 1: (like, 4), (wow, 1)  -> 聚合得 mx_cnt=4, total_cnt=5, ratio=0.80 (>=0.60, >=5 保留)
--   user 2: (like, 2), (wow, 3)  -> 聚合得 mx_cnt=3, total_cnt=5, ratio=0.60 (>=0.60, >=5 保留)
--   user 3: (like, 3)            -> 聚合得 mx_cnt=3, total_cnt=3 (<5 过滤)
-- s 与 t 按 (user_id, mx_cnt=cnt) 连接回填 dominant_reaction，再按 (ratio DESC, user_id ASC) 排序
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，空间复杂度：O(n)，其中 n 为 reactions 表的记录数。
-- ============================================================================

# Write your MySQL query statement below
WITH
    t AS (
        SELECT
            user_id,
            reaction,
            COUNT(1) cnt
        FROM reactions
        -- 按 user_id 与 reaction 分组统计各反应次数
        GROUP BY 1, 2
    ),
    s AS (
        SELECT
            user_id,
            MAX(cnt) mx_cnt,
            -- 计算每个用户的最大反应次数及其占总反应次数的比例并保留两位小数
            ROUND(MAX(cnt) / SUM(cnt), 2) reaction_ratio
        FROM t
        GROUP BY 1
        -- 通过整数乘法筛选占比至少 60% 且总反应次数至少为 5 的用户
        HAVING 5 * MAX(cnt) >= 3 * SUM(cnt) AND SUM(cnt) >= 5
    )
SELECT user_id, reaction dominant_reaction, reaction_ratio
FROM s
JOIN t USING (user_id)
-- 连接回表 t，仅保留计数等于最大次数的那条主导反应记录
WHERE cnt = mx_cnt
-- 按 reaction_ratio 降序、user_id 升序排序输出
ORDER BY 3 DESC, 1;
