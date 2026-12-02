-- ============================================================================
-- 1747. 应该被禁止的 Leetflex 账户 - 方法一：自连接（时间区间重叠判定）
-- 
-- 【算法思路】
-- 若同一账户在不同 IP 上存在登录时间段重叠，则必然存在某条记录 a 的登录时间 a.login 落在另一条不同 IP 记录 b 的 [b.login, b.logout] 闭区间内。
-- 将 LogInfo 表自连接为 a 和 b，连接条件为：account_id 相同、ip_address 不同、且 a.login BETWEEN b.login AND b.logout，最后用 DISTINCT 对 account_id 去重返回。
-- 
-- 【图示推演】
-- LogInfo 自连接示例（account_id = 1）：
--   记录 a: ip=1, [09:00:00, 09:30:00]
--   记录 b: ip=2, [08:00:00, 11:30:00]
--   满足 a.ip != b.ip 且 09:00:00 BETWEEN 08:00:00 AND 11:30:00 -> 账户 1 应被禁止
-- 
-- 【复杂度分析】
--  - 时间复杂度：O(N^2)（最坏情况，若对 account_id 建索引则按单账户记录数平方级处理）。
--  - 空间复杂度：O(N)，用于连接与去重缓存。
-- ============================================================================

# Write your MySQL query statement below
-- 对命中违规条件的账户编号去重
SELECT DISTINCT a.account_id
FROM LogInfo AS a
JOIN LogInfo AS b
    ON a.account_id = b.account_id
    -- 筛选同一账户下不同 IP 且登录时刻落在另一条在线区间内的记录
    AND a.ip_address != b.ip_address
    AND a.login BETWEEN b.login AND b.logout;
