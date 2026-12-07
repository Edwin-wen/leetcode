-- ============================================================================
-- 2837. 总旅行距离 - 方法一：左连接 + 分组求和
-- 
-- 【算法思路】
-- 需要输出所有用户的总旅行距离，即使该用户在 Rides 表中没有任何记录也要显示 0。
-- 因此以 Users 为主表左连接（LEFT JOIN）Rides 表，按 user_id 分组并对 distance 求和，
-- 使用 IFNULL(..., 0) 将无记录用户的 NULL 转为 0，最后按 user_id 升序排列。
-- 
-- 【图示推演】
--   Users LEFT JOIN Rides ON user_id：
--     user_id=2 (Avery)   -> Rides 有记录 -> SUM(distance) = 123
--     user_id=10 (Eleanor)-> Rides 无记录 -> SUM(distance) = NULL -> IFNULL 转为 0
--   按 user_id 升序输出结果
-- 
-- 【复杂度分析】
-- 时间复杂度：O((U + R) log U)，其中 U、R 分别为两表行数，连接分组后排序。
-- 空间复杂度：O(U)，用于分组聚合与排序。
-- ============================================================================

# Write your MySQL query statement below
-- 对每位用户的骑行距离求和，无记录时用 IFNULL 转为 0
SELECT user_id, name, IFNULL(SUM(distance), 0) AS 'traveled distance'
FROM Users
-- 左连接保留所有用户，即使在 Rides 中无匹配记录
LEFT JOIN Rides USING (user_id)
GROUP BY 1
ORDER BY 1;
