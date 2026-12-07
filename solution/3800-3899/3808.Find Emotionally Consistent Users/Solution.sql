-- ============================================================================
-- 3808. 寻找情绪一致的用户 - 方法一：分组统计 + 连接查询
-- 【题目描述】
-- 表：reactions
-- 
-- +--------------+---------+
-- | Column Name | Type |
-- +--------------+---------+
-- | user_id | int |
-- | content_id | int |
-- | reaction | varchar |
-- +--------------+---------+
-- (user_id, content_id) 是这张表的主键（值互不相同）。
-- 每一行代表用户对某条内容的反应。
-- 
-- 根据以下要求编写一个解决方案，以识别 情绪一致的用户：
-- 
--  - 为每个用户统计他们发送的总反应次数。
-- 
--  - 仅包含 至少对 5 个不同内容项 作出反应的用户。
-- 
--  - 如果用户 至少 60% 的反应属于 同一种类型，则认为其 情绪一致。
-- 
-- 返回结果表按 reaction_ratio 降序 排序，然后按 user_id 升序 排序。
-- 
-- 注意：
-- 
--  - reaction_ratio 应该舍入到 2 位小数
-- 
-- 结果格式如下所示。
-- 
-- 示例：
-- 
-- 输入：
-- 
-- reactions 表：
-- 
-- +---------+------------+----------+
-- | user_id | content_id | reaction |
-- +---------+------------+----------+
-- | 1 | 101 | like |
-- | 1 | 102 | like |
-- | 1 | 103 | like |
-- | 1 | 104 | wow |
-- | 1 | 105 | like |
-- | 2 | 201 | like |
-- | 2 | 202 | wow |
-- | 2 | 203 | sad |
-- | 2 | 204 | like |
-- | 2 | 205 | wow |
-- | 3 | 301 | love |
-- | 3 | 302 | love |
-- | 3 | 303 | love |
-- | 3 | 304 | love |
-- | 3 | 305 | love |
-- +---------+------------+----------+
-- 
-- 输出：
-- 
-- +---------+-------------------+----------------+
-- | user_id | dominant_reaction | reaction_ratio |
-- +---------+-------------------+----------------+
-- | 3 | love | 1.00 |
-- | 1 | like | 0.80 |
-- +---------+-------------------+----------------+
-- 
-- 解释：
-- 
--  - 用户 1：
-- 
--  - 总反应数 = 5
-- 
--  - 'like' 出现了 4 次
-- 
--  - reaction_ratio = 4 / 5 = 0.80
-- 
--  - 满足 60% 一致的要求
-- 
--  - 用户 2：
-- 
--  - 总反应数 = 5
-- 
--  - 出现最多的反应只出现了 2 次
-- 
--  - reaction_ratio = 2 / 5 = 0.40
-- 
--  - 不满足一致的要求
-- 
--  - 用户 3：
-- 
--  - 总反应数 = 5
-- 
--  - 'love' 出现了 5 次
-- 
--  - reaction_ratio = 5 / 5 = 1.00
-- 
--  - 满足一致的要求
-- 
-- 结果表按 reaction_ratio 降序排序，然后按 user_id 升序排序。
-- 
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
