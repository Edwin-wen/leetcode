-- ============================================================================
-- 1843. 可疑银行账户 - 方法二：分组 HAVING 筛超限月 + PERIOD_ADD 判断下月存在
-- 
-- 【算法思路】
-- 1. 过滤出 type = 'Creditor' 的记录并与 Accounts 表连接，按 (account_id, YYYYMM) 分组。
-- 2. 利用 HAVING SUM(amount) > AVG(max_income) 直接筛出所有收入超限的 (账户, 年月) 集合 S。
-- 3. 在集合 S 中查询满足 (account_id, PERIOD_ADD(yearmonth, 1)) 同样属于 S 的账户，即存在连续两个超限月份的可疑账户。
-- 
-- 【图示推演】
-- 以超限集合 S = {(3, 202106), (3, 202107), (4, 202105)} 为例：
--   检查 (3, PERIOD_ADD(202106, 1)) = (3, 202107) IN S -> 成立，保留账户 3
--   检查 (4, PERIOD_ADD(202105, 1)) = (4, 202106) IN S -> 不成立，排除账户 4
-- 
-- 【复杂度分析】
--  - 时间复杂度：O(N log N)，按账户与年月分组聚合及集合查询开销。
--  - 空间复杂度：O(N)，CTE 集合 S 存储超限的 (账户, 年月) 记录。
-- ============================================================================

# Write your MySQL query statement below
WITH
    S AS (
        SELECT
            account_id,
            DATE_FORMAT(day, '%Y%m') AS yearmonth,
            transaction_id AS tx
        FROM Transactions
        JOIN Accounts USING (account_id)
        -- 仅保留存入资金记录
        WHERE type = 'Creditor'
        GROUP BY account_id, yearmonth
        -- 按账户与年月分组，筛选当月总收入超限的记录
        HAVING SUM(amount) > AVG(max_income)
    )
SELECT DISTINCT account_id
FROM S
-- 利用 PERIOD_ADD 判断下一连续月份是否同样超限
WHERE (account_id, PERIOD_ADD(yearmonth, 1)) IN (SELECT account_id, yearmonth FROM S)
ORDER BY tx;
