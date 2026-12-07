-- ============================================================================
-- 1127. 用户购买平台 - 方法一：日期平台骨架 + 左连接
-- 【题目描述】
-- 支出表: Spending
-- 
-- +-------------+---------+
-- | Column Name | Type |
-- +-------------+---------+
-- | user_id | int |
-- | spend_date | date |
-- | platform | enum |
-- | amount | int |
-- +-------------+---------+
-- 这张表记录了用户在一个在线购物网站的支出历史，该在线购物平台同时拥有桌面端（'desktop'）和手机端（'mobile'）的应用程序。
-- (user_id, spend_date, platform) 是这张表的主键(具有唯一值的列的组合)。
-- 平台列 platform 是一种 ENUM ，类型为（'desktop', 'mobile'）。
-- 
-- 编写解决方案找出每天 仅 使用手机端用户、仅 使用桌面端用户和 同时 使用桌面端和手机端的用户人数和总支出金额。
-- 
-- 以 任意顺序 返回结果表。
-- 
-- 返回结果格式如下例所示：
-- 
-- 示例 1：
-- 
-- 输入：
-- Spending table:
-- +---------+------------+----------+--------+
-- | user_id | spend_date | platform | amount |
-- +---------+------------+----------+--------+
-- | 1 | 2019-07-01 | mobile | 100 |
-- | 1 | 2019-07-01 | desktop | 100 |
-- | 2 | 2019-07-01 | mobile | 100 |
-- | 2 | 2019-07-02 | mobile | 100 |
-- | 3 | 2019-07-01 | desktop | 100 |
-- | 3 | 2019-07-02 | desktop | 100 |
-- +---------+------------+----------+--------+
-- 输出：
-- +------------+----------+--------------+-------------+
-- | spend_date | platform | total_amount | total_users |
-- +------------+----------+--------------+-------------+
-- | 2019-07-01 | desktop | 100 | 1 |
-- | 2019-07-01 | mobile | 100 | 1 |
-- | 2019-07-01 | both | 200 | 1 |
-- | 2019-07-02 | desktop | 100 | 1 |
-- | 2019-07-02 | mobile | 100 | 1 |
-- | 2019-07-02 | both | 0 | 0 |
-- +------------+----------+--------------+-------------+
-- 解释：
-- 在 2019-07-01, 用户1 同时 使用桌面端和手机端购买, 用户2 仅 使用了手机端购买，而用户3 仅 使用了桌面端购买。
-- 在 2019-07-02, 用户2 仅 使用了手机端购买, 用户3 仅 使用了桌面端购买，且没有用户 同时 使用桌面端和手机端购买。
-- 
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
