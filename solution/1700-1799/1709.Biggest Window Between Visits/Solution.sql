-- ============================================================================
-- 1709. 访问日期之间最大的空档期 - 方法一：窗口函数
-- 【算法思路】
-- 每个用户的最大空档期等于其相邻两次访问日期的差值最大值，其中最后一次访问的下一次日期视为 2021-1-1。
-- 使用窗口函数 LEAD(visit_date, 1, '2021-1-1') OVER (PARTITION BY user_id ORDER BY visit_date) 获取下一次访问日期，用 DATEDIFF 计算间隔天数，再按 user_id 分组取 MAX 并排序。
-- 【图示推演】
-- 以 user_id = 1 的访问记录为例（按日期升序）：
--   2020-10-20 -> LEAD = 2020-11-28 -> diff = 39
--   2020-11-28 -> LEAD = 2020-12-03 -> diff = 5
--   2020-12-03 -> LEAD = 2021-01-01 -> diff = 29
-- 按 user_id = 1 取 MAX(diff) = 39
-- 【复杂度分析】
-- 时间复杂度：O(n log n)（窗口排序）；空间复杂度：O(n)，n 为访问记录数。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            user_id,
            DATEDIFF(
                -- 用 LEAD 窗口函数获取同用户的下一次访问日期，缺省为 2021-1-1
                LEAD(visit_date, 1, '2021-1-1') OVER (
                    PARTITION BY user_id
                    ORDER BY visit_date
                ),
                visit_date
            ) AS diff
        FROM UserVisits
    )
-- 按用户分组求最大空档期天数
SELECT user_id, MAX(diff) AS biggest_window
FROM T
GROUP BY 1
-- 按 user_id 升序输出结果
ORDER BY 1;
