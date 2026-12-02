-- ============================================================================
-- 1934. 确认率 - 方法一：左连接 + 条件聚合
-- 
-- 【算法思路】
-- 部分注册用户可能没有任何确认请求记录，其确认率应为 0.00，因此必须以 Signups 为左表左连接 Confirmations。
-- 按 user_id 分组后，利用 MySQL 布尔表达式 SUM(action = 'confirmed') 统计确认次数，除以 COUNT(1) 得到确认率。
-- 无记录用户的 SUM 结果为 NULL，使用 IFNULL(..., 0) 置零并用 ROUND 保留两位小数。
-- 
-- 【图示推演】
-- Signups LEFT JOIN Confirmations USING (user_id)：
--   user 6：无确认记录 → SUM=NULL → IFNULL=0 → 0.00
--   user 3：2 条 timeout → SUM=0, COUNT=2 → 0.00
--   user 7：3 条 confirmed → SUM=3, COUNT=3 → 1.00
-- 
-- 【复杂度分析】
-- 时间复杂度：O(S + C)，其中 S 为注册表行数，C 为确认表行数（基于 user_id 索引连接与分组）。
-- 空间复杂度：O(S)，用于存储按 user_id 分组聚合的结果。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    user_id,
    -- 统计 confirmed 占比，空值由 IFNULL 置 0 并四舍五入保留两位小数
    ROUND(IFNULL(SUM(action = 'confirmed') / COUNT(1), 0), 2) AS confirmation_rate
FROM SignUps
-- 以 SignUps 左连接 Confirmations，保留无确认记录的注册用户
LEFT JOIN Confirmations USING (user_id)
GROUP BY 1;
