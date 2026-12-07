-- ============================================================================
-- 3118. 发生在周五的交易 III - 方法一：递归 CTE + 左连接汇总
-- 【题目描述】
-- 表：Purchases
-- 
-- +---------------+------+
-- | Column Name | Type |
-- +---------------+------+
-- | user_id | int |
-- | purchase_date | date |
-- | amount_spend | int |
-- +---------------+------+
-- (user_id, purchase_date, amount_spend) 是该表的主键(具有唯一值的列)。
-- purchase_date 的范围从 2023 年 11 月 1 日到 2023 年 11 月 30 日，并包括这两个日期。
-- 每一行包含 user_id, purchase_date，和 amount_spend。
-- 
-- 表：Users
-- 
-- +-------------+------+
-- | Column Name | Type |
-- +-------------+------+
-- | user_id | int |
-- | membership | enum |
-- +-------------+------+
-- user_id 是这张表的主键。
-- membership 是 ('Standard', 'Premium', 'VIP') 的枚举类型。
-- 这张表的每一行表示 user_id 和会员类型。
-- 
-- 编写一个解决方案来计算 Premium 和 VIP 会员在 2023 年 11 月 每周的周五 的 总花费。如果某个周五没有 Premium 或 VIP 会员购买，把它当作 0。
-- 
-- 按照每月的周次序 升序 排列结果表，然后以 membership 升序 排序。
-- 
-- 结果格式如下所示。
-- 
-- 示例：
-- 
-- 输入：
-- 
-- Purchases 表：
-- 
-- +---------+---------------+--------------+
-- | user_id | purchase_date | amount_spend |
-- +---------+---------------+--------------+
-- | 11 | 2023-11-03 | 1126 |
-- | 15 | 2023-11-10 | 7473 |
-- | 17 | 2023-11-17 | 2414 |
-- | 12 | 2023-11-24 | 9692 |
-- | 8 | 2023-11-24 | 5117 |
-- | 1 | 2023-11-24 | 5241 |
-- | 10 | 2023-11-22 | 8266 |
-- | 13 | 2023-11-21 | 12000 |
-- +---------+---------------+--------------+
-- 
-- Users 表：
-- 
-- +---------+------------+
-- | user_id | membership |
-- +---------+------------+
-- | 11 | Premium |
-- | 15 | VIP |
-- | 17 | Standard |
-- | 12 | VIP |
-- | 8 | Premium |
-- | 1 | VIP |
-- | 10 | Standard |
-- | 13 | Premium |
-- +---------+------------+
-- 
-- 输出：
-- 
-- +---------------+-------------+--------------+
-- | week_of_month | membership | total_amount |
-- +---------------+-------------+--------------+
-- | 1 | Premium | 1126 |
-- | 1 | VIP | 0 |
-- | 2 | Premium | 0 |
-- | 2 | VIP | 7473 |
-- | 3 | Premium | 0 |
-- | 3 | VIP | 0 |
-- | 4 | Premium | 5117 |
-- | 4 | VIP | 14933 |
-- +---------------+-------------+--------------+
-- 
-- 解释：
-- 
--  - 在 2023 年 11 月的第一周，周五有一笔交易，2023-11-03，由一个 Premium 会员花费了 $1,126。这天没有 VIP 会员交易，所以值为 0。
-- 
--  - 在 2023 年 11 月的第二周，周五有一笔交易，2023-11-10，由一个 VIP 会员花费了 $7,473。因为这条没有 Premium 会员交易，Premium 会员的输出为 0。
-- 
--  - 相似地，在 2023 年 11 月的第三周，周五没有 Premium 或 VIP 会员交易，2023-11-17，所以这周两种分类都输出 0。
-- 
--  - 在 2023 年 11 月的第四周，周五存在交易，2023-11-24，有一名 Premium 会员购买了 $5,117 以及 VIP 会员购买了总共 $14,933（一个花费 $9,692，另一个花费 $5,241）。
-- 
-- 注意：输出表以 week_of_month 和 membership 升序排序。
-- 
-- 【算法思路】
-- 题目要求输出 2023 年 11 月第 1~4 周每周周五 Premium 与 VIP 两类会员的总消费，缺失组合需补 0。
-- 先用递归 CTE 生成周次表 T（1~4）与会员类型表 M（Premium, VIP），两者交叉连接构成完整的 8 行结果骨架。
-- 再从 Purchases 与 Users 关联表 P 中筛选周五记录（DAYOFWEEK = 6）并按 CEIL(DAYOFMONTH / 7) 计算周次，最后左连接 P 并按周次与会员分组求和、空值置 0。
-- 【图示推演】
-- T = {1, 2, 3, 4}，M = {'Premium', 'VIP'} -> T JOIN M 生成全部 8 个 (周次, 会员) 组合
-- P 筛选 DAYOFWEEK(purchase_date) = 6（周五）并映射 week_of_month
-- LEFT JOIN P 后 GROUP BY week_of_month, membership，无记录行 SUM 为 NULL -> IFNULL 转为 0
-- 按 week_of_month, membership 升序输出最终结果。
-- 【复杂度分析】
-- 时间复杂度：O(N + M)，其中 N、M 分别为 Purchases 与 Users 表的行数。
-- 空间复杂度：O(N)，用于存放中间 CTE 与分组聚合结果。
-- ============================================================================

# Write your MySQL query statement below
WITH RECURSIVE
    -- 递归生成 1 到 4 的月内周次表 T
    T AS (
        SELECT 1 AS week_of_month
        UNION
        SELECT week_of_month + 1
        FROM T
        WHERE week_of_month < 4
    ),
    -- 构造目标会员类型表 M（Premium 与 VIP）
    M AS (
        SELECT 'Premium' AS membership
        UNION
        SELECT 'VIP'
    ),
    P AS (
        -- 计算周五交易所属的月内周次（DAYOFWEEK=6 表示周五）
        SELECT CEIL(DAYOFMONTH(purchase_date) / 7) AS week_of_month, membership, amount_spend
        FROM Purchases
        JOIN Users USING (user_id)
        WHERE DAYOFWEEK(purchase_date) = 6
    )
-- 左连接实际交易表并将无消费组合的总金额置为 0
SELECT week_of_month, membership, IFNULL(SUM(amount_spend), 0) AS total_amount
FROM T
JOIN M
LEFT JOIN P USING (week_of_month, membership)
GROUP BY 1, 2
ORDER BY 1, 2;
