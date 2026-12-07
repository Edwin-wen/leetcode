-- ============================================================================
-- 2720. 受欢迎度百分比 - 方法一：无向边展开 + 窗口函数
-- 
-- 【算法思路】
-- Friends 表中的好友关系是双向的，但每条记录只存了一个方向，因此先通过 UNION 将 (user1, user2) 与 (user2, user1) 合并去重，得到完整的无向好友关系表 F。
-- 统计 F 中不同 user1 的总数作为平台总用户数 T；再用窗口函数 COUNT(1) OVER (PARTITION BY user1) 计算每个用户的好友数，除以总用户数乘 100 并四舍五入保留两位小数。
-- 
-- 【图示推演】
-- 以 Friends = [(2,1), (1,3)] 为例：
--   展开无向表 F: (2,1), (1,2), (1,3), (3,1)
--   总用户数 T = COUNT(DISTINCT user1) = 3 (用户 1, 2, 3)
--   用户 1 好友数=2 -> 2*100/3 = 66.67
--   用户 2,3 好友数=1 -> 1*100/3 = 33.33
-- 
-- 【复杂度分析】
-- 时间复杂度：O(E log E)，其中 E 为好友关系条数（UNION 去重与排序开销）。
-- 空间复杂度：O(E)，CTE 临时表存储展开后的无向边。
-- ============================================================================

# Write your MySQL query statement below
WITH
    F AS (
        SELECT * FROM Friends
        -- 将单向好友关系双向展开并去重，得到完整无向好友表 F
        UNION
        SELECT user2, user1 FROM Friends
    ),
    -- 统计平台上的去重总用户数
    T AS (SELECT COUNT(DISTINCT user1) AS cnt FROM F)
SELECT DISTINCT
    user1,
    ROUND(
        -- 用窗口函数计算每个用户的好友数并换算为百分比
        (COUNT(1) OVER (PARTITION BY user1)) * 100 / (SELECT cnt FROM T),
        2
    ) AS percentage_popularity
FROM F
ORDER BY 1;
