-- ============================================================================
-- 1321. 餐馆营业额变化增长 - 方法一：窗口函数
-- 【算法思路】
-- 先按 visited_on 分组汇总每日消费总额，确保每个日期仅占一行。
-- 再使用窗口函数 SUM(...) OVER (ORDER BY visited_on ROWS 6 PRECEDING) 计算包含当日在内连续 7 天的滑动窗口总和，并用 RANK() 过滤掉不足 7 天的前 6 天，最后计算保留两位小数的 7 日均值。
-- 【图示推演】
-- 每日汇总: 01-01(100), 01-02(110), ..., 01-07(150), 01-08(80)
-- 窗口 ROWS 6 PRECEDING: 01-07 对应 [01-01..01-07] 和 = 860, rk = 7
-- 过滤 rk > 6 -> 输出 01-07: amount=860, avg=ROUND(860/7, 2)=122.86
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，分组聚合与按日期排序开窗的开销。
-- 空间复杂度：O(n)，用于存储中间聚合表与窗口排序缓冲。
-- ============================================================================

# Write your MySQL query statement below
WITH
    t AS (
        SELECT
            visited_on,
            -- 按日期升序开窗，计算包含当日在内往前 6 行（共 7 天）的消费总和
            SUM(amount) OVER (
                ORDER BY visited_on
                ROWS 6 PRECEDING
            ) AS amount,
            -- 对日期编号，用于过滤不足 7 天的前 6 天
            RANK() OVER (ORDER BY visited_on) AS rk
        FROM (
            -- 先按天聚合每日总消费额
            SELECT visited_on, SUM(amount) AS amount
            FROM Customer
            GROUP BY visited_on
        ) AS tt
    )
SELECT visited_on, amount, ROUND(amount / 7, 2) AS average_amount
FROM t
-- 仅保留满 7 天窗口的日期（第 7 天及以后）
WHERE rk > 6
ORDER BY visited_on;
