-- ============================================================================
-- 2230. 查找可享受优惠的用户 - 方法一：条件过滤 + 去重排序
-- 【算法思路】
-- 题目要求在存储过程中筛选出在闭区间 [startDate, endDate] 内单笔消费金额不少于 minAmount 的所有用户。
-- 在 WHERE 子句中同时限定 amount >= minAmount 和 time_stamp BETWEEN startDate AND endDate。
-- 最后使用 DISTINCT 对 user_id 去重，并按 user_id 升序排列返回。
-- 【图示推演】
-- 输入 Purchases 过滤流程：
--   原始行 (user_id, time_stamp, amount)
--     -> WHERE amount >= minAmount AND time_stamp BETWEEN startDate AND endDate
--     -> SELECT DISTINCT user_id 去重
--     -> ORDER BY user_id 升序输出。
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，其中 n 为 Purchases 表行数，主要开销在于去重与排序。
-- 空间复杂度：O(n)，用于存储满足条件的用户集合。
-- ============================================================================

CREATE PROCEDURE getUserIDs(startDate DATE, endDate DATE, minAmount INT)
BEGIN
    # Write your MySQL query statement below.
    -- 对满足条件的用户 ID 去重
    SELECT DISTINCT user_id
    FROM Purchases
    -- 筛选金额达标且购买时间落在 [startDate, endDate] 内的记录
    WHERE amount >= minAmount AND time_stamp BETWEEN startDate AND endDate
    -- 按 user_id 升序返回结果
    ORDER BY user_id;
END;
