-- ============================================================================
-- 3118. 发生在周五的交易 III - 方法一：递归 CTE + 左连接汇总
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
