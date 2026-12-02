-- ============================================================================
-- 1127. 用户购买平台 - 方法一：日期平台骨架 + 左连接
-- 【算法思路】
-- 题目要求每一天都必须输出 desktop、mobile、both 三种平台记录（即使当天该类别无用户也要补 0），因此先构造 CTE P，将所有出现过的 spend_date 与三种平台组合形成完整骨架。
-- 再构造 CTE T，按 (user_id, spend_date) 分组汇总每人当天总支出，并根据 COUNT(platform) = 1 判断其属于单一平台还是 both；最后用 P 左连接 T，按 (spend_date, platform) 聚合统计总金额（空值补 0）与用户数。
-- 【图示推演】
-- CTE P（骨架）: (2019-07-01, desktop/mobile/both), (2019-07-02, desktop/mobile/both)
-- CTE T（归类）: (u1, 07-01, both, 200), (u2, 07-01, mobile, 100), (u3, 07-01, desktop, 100)
-- P LEFT JOIN T 并分组聚合 -> 缺失组合自动以 total_amount=0, total_users=0 输出
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，涉及去重、分组与连接，n 为 Spending 表行数。
-- 空间复杂度：O(n)，用于存储 CTE 中间结果。
-- ============================================================================

# Write your MySQL query statement below
WITH
    P AS (
        -- 构造包含每个日期与三类平台的完整骨架表 P
        SELECT DISTINCT spend_date, 'desktop' AS platform FROM Spending
        UNION
        SELECT DISTINCT spend_date, 'mobile' FROM Spending
        UNION
        SELECT DISTINCT spend_date, 'both' FROM Spending
    ),
    T AS (
        SELECT
            user_id,
            spend_date,
            SUM(amount) AS amount,
            -- 按用户和日期分组，仅用一个平台取原平台名，否则归为 both
            IF(COUNT(platform) = 1, platform, 'both') AS platform
        FROM Spending
        GROUP BY 1, 2
    )
SELECT
    p.*,
    -- 左连接后对空组用 IFNULL 补 0，并统计用户数
    IFNULL(SUM(amount), 0) AS total_amount,
    COUNT(t.user_id) AS total_users
FROM P AS p
LEFT JOIN T AS t USING (spend_date, platform)
GROUP BY 1, 2;
