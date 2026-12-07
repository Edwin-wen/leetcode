-- ============================================================================
-- 2308. 按性别排列表格 - 方法一：窗口函数 + CASE 映射
-- 【题目描述】
-- 表: Genders
-- 
-- +-------------+---------+
-- | Column Name | Type |
-- +-------------+---------+
-- | user_id | int |
-- | gender | varchar |
-- +-------------+---------+
-- user_id 是该表的主键(具有唯一值的列)。
-- gender 的值是 'female', 'male','other' 之一。
-- 该表中的每一行都包含用户的 ID 及其性别。
-- 表格中 'female', 'male','other' 数量相等。
-- 
-- 编写一个解决方案以重新排列 Genders 表，使行按顺序在 'female', 'other' 和 'male' 之间交替。同时每种性别按照 user_id 升序进行排序。
-- 
-- 按 上述顺序 返回结果表。
-- 
-- 返回结果格式如以下示例所示。
-- 
-- 示例 1:
-- 
-- 输入:
-- Genders 表:
-- +---------+--------+
-- | user_id | gender |
-- +---------+--------+
-- | 4 | male |
-- | 7 | female |
-- | 2 | other |
-- | 5 | male |
-- | 3 | female |
-- | 8 | male |
-- | 6 | other |
-- | 1 | other |
-- | 9 | female |
-- +---------+--------+
-- 输出:
-- +---------+--------+
-- | user_id | gender |
-- +---------+--------+
-- | 3 | female |
-- | 1 | other |
-- | 4 | male |
-- | 7 | female |
-- | 2 | other |
-- | 5 | male |
-- | 9 | female |
-- | 6 | other |
-- | 8 | male |
-- +---------+--------+
-- 解释:
-- 女性：ID 3、7、9。
-- 其他性别：ID 1、2、6。
-- 男性：ID 4、5、8。
-- 我们在 'female', 'other','male' 之间交替排列表。
-- 注意，每种性别都是按 user_id 升序排序的。
-- 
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
