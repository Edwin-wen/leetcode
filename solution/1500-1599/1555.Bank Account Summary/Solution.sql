-- ============================================================================
-- 1555. 银行账户概要 - 方法一：UNION ALL 合并流水 + 分组聚合
-- 【算法思路】
-- 1. 将每条交易拆为两条资金流水：付款方 paid_by 记为 -amount，收款方 paid_to 记为 +amount。
-- 2. 使用 UNION ALL 将交易流水与 Users 表的初始额度合并，确保无交易用户也会保留。
-- 3. 关联 Users 获取用户名并按 user_id 分组求和，通过 SUM(t.credit) < 0 判断是否透支。
-- 【图示推演】
--   Users:        (1, Moustafa, 100), (2, Jonathan, 200)
--   Transactions: 1 -> 2 金额 400
--   合并流水表 t: (1, -400), (2, +400), (1, +100), (2, +200)
--   按 user_id 求和: 1 -> -300 (Yes), 2 -> 600 (No)
-- 【复杂度分析】
-- 时间复杂度：O((U + T) log U)，空间复杂度：O(U + T)，其中 U 为用户数，T 为交易数。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    t.user_id,
    user_name,
    SUM(t.credit) AS credit,
    -- 期末余额小于 0 记为透支 Yes，否则为 No
    IF(SUM(t.credit) < 0, 'Yes', 'No') AS credit_limit_breached
FROM (
    -- 将转出记为负额、转入记为正额，并与初始额度 UNION ALL 合并
    SELECT paid_by AS user_id, -amount AS credit FROM Transactions
    UNION ALL
    SELECT paid_to AS user_id, amount AS credit FROM Transactions
    UNION ALL
    SELECT user_id, credit FROM Users
) AS t
JOIN Users AS u ON t.user_id = u.user_id
GROUP BY t.user_id;
