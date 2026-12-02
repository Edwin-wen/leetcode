-- ============================================================================
-- 2308. 按性别排列表格 - 方法一：窗口函数 + CASE 映射
-- 【算法思路】
-- 利用公用表表达式 CTE，先按 gender 分区并在每个分区内按 user_id 升序计算排名 rk1。
-- 同时使用 CASE 表达式将 female、other、male 分别映射为排序权重 0、1、2（记作 rk2）。
-- 最后先按 rk1 升序、再按 rk2 升序排序，使三类性别按指定顺序交替出现且组内按 user_id 递增。
-- 【图示推演】
-- female(user_id): (3,rk1=1,rk2=0), (7,rk1=2,rk2=0), (9,rk1=3,rk2=0)
-- other (user_id): (1,rk1=1,rk2=1), (2,rk1=2,rk2=1), (6,rk1=3,rk2=1)
-- male  (user_id): (4,rk1=1,rk2=2), (5,rk1=2,rk2=2), (8,rk1=3,rk2=2)
-- 按 (rk1, rk2) 排序 -> (3,f), (1,o), (4,m), (7,f), (2,o), (5,m), ...
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，窗口函数分区排序及最终结果排序均需对数线性时间。
-- 空间复杂度：O(n)，CTE 中间结果与排序缓冲区占用线性空间。
-- ============================================================================

# Write your MySQL query statement below
WITH
    t AS (
        SELECT
            *,
            -- 按性别分区并按 user_id 升序计算组内排名 rk1
            RANK() OVER (
                PARTITION BY gender
                ORDER BY user_id
            ) AS rk1,
            -- 将 female/other/male 依次映射为 0/1/2 作为第二排序键 rk2
            CASE
                WHEN gender = 'female' THEN 0
                WHEN gender = 'other' THEN 1
                ELSE 2
            END AS rk2
        FROM Genders
    )
SELECT user_id, gender
FROM t
-- 先按组内名次交替，再按指定性别顺序排列
ORDER BY rk1, rk2;
