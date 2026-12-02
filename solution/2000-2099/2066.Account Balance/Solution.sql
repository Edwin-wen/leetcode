-- ============================================================================
-- 2066. 账户余额 - 方法一：窗口函数累加
-- 【算法思路】
-- 每笔交易对账户余额的影响为：存款（Deposit）增加 amount，取款（Withdraw）减少 amount。
-- 使用窗口函数 SUM(...) OVER (PARTITION BY account_id ORDER BY day) 对每个账户按日期升序计算带符号交易金额的前缀和，即可得到每次交易完成后的账户余额，最后按 account_id 和 day 升序输出。
-- 【图示推演】
-- account_id = 1 的交易按 day 排序：
--   2021-11-07 Deposit  2000 -> +2000，累计 balance = 2000
--   2021-11-09 Withdraw 1000 -> -1000，累计 balance = 1000
--   2021-11-11 Deposit  3000 -> +3000，累计 balance = 4000
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，窗口函数排序与最终排序均为 O(n log n)。
-- 空间复杂度：O(n)。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    account_id,
    day,
    -- 将存款映射为正金额、取款映射为负金额，并按账户分区按日期累加前缀和
    SUM(IF(type = 'Deposit', amount, -amount)) OVER (
        PARTITION BY account_id
        ORDER BY day
    ) AS balance
FROM Transactions
-- 按 account_id 和 day 升序排列最终结果
ORDER BY 1, 2;
