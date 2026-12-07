-- ============================================================================
-- 3061. 计算滞留雨水 - 方法一：窗口函数 + 求和
-- 
-- 【算法思路】
-- 经典接雨水问题：每个位置能够滞留的雨水量等于其左侧最高柱子与右侧最高柱子中的较小值减去当前柱子高度。
-- 在 SQL 中通过窗口函数 MAX(height) OVER (ORDER BY id) 计算前缀最大值 l，
-- 通过 MAX(height) OVER (ORDER BY id DESC) 计算后缀最大值 r（Pandas 中使用正反向 cummax）。
-- 每个位置的蓄水量为 min(l, r) - height，对所有位置求和即得总滞留雨水量。
-- 
-- 【图示推演】
-- 以 heights = [0, 1, 0, 2, 1, 0, 1, 3] 为例：
--   前缀最大 l = [0, 1, 1, 2, 2, 2, 2, 3]
--   后缀最大 r = [3, 3, 3, 3, 3, 3, 3, 3]
--   min(l,r)-h = [0, 0, 1, 0, 1, 2, 1, 0] -> 累加和 = 5。
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n log n)（SQL 窗口排序）或 O(n)（Pandas 顺序 cummax），其中 n 为柱子数。
-- 空间复杂度：O(n)，存储前缀最大与后缀最大列。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            *,
            -- 窗口函数分别计算每个位置及其左侧、右侧的最大高度 l 和 r
            MAX(height) OVER (ORDER BY id) AS l,
            MAX(height) OVER (ORDER BY id DESC) AS r
        FROM Heights
    )
-- 逐行计算 min(l, r) - height 并求和得到总蓄水量
SELECT SUM(LEAST(l, r) - height) AS total_trapped_water
FROM T;
