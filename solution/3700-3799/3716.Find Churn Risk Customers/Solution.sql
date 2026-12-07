-- ============================================================================
-- 3716. 寻找流失风险客户 - 方法一：分组统计 + 连接 + 条件筛选
-- 
-- 【算法思路】
-- 1. 先按用户分组并按 (event_date, event_id) 排序取最后一条记录，得到每位用户的最新事件类型、当前套餐与当前月费。
-- 2. 再按 user_id 分组聚合历史统计信息：首日 start_date、末日 last_event_date、历史最高月费 max_historical_amount 与降级次数 downgrade_count。
-- 3. 将最新状态与历史统计表按 user_id 连接，筛选满足四个条件的流失风险客户（未取消、降级 >= 1 次、当前月费 < 历史最高 50%、订阅天数 >= 60），最后按 days_as_subscriber 降序、user_id 升序输出。
-- 
-- 【图示推演】
-- 按 user_id 合并最新事件与历史统计：
--   U1: last=downgrade, current=10 < 0.5*30=15, downgrades=1, days=90>=60 -> 流失风险(保留)
--   U2: last=cancel -> 已取消(过滤)
--   U3: last=downgrade, current=20 >= 0.5*30=15 -> 费用未腰斩(过滤)
-- 排序输出: 按 days_as_subscriber DESC, user_id ASC -> [U1]
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，排序/窗口函数耗时 O(n log n)，分组连接与筛选耗时 O(n)。
-- 空间复杂度：O(n)，用于存储中间表与连接结果。
-- ============================================================================

WITH
    user_with_last_event AS (
        SELECT
            s.*,
            -- 使用窗口函数按日期和事件 ID 倒序编号，定位每位用户的最后一条事件
            ROW_NUMBER() OVER (
                PARTITION BY user_id
                ORDER BY event_date DESC, event_id DESC
            ) AS rn
        FROM subscription_events s
    ),
    user_history AS (
        SELECT
            -- 按用户分组统计订阅起止时间、历史最高月费和降级次数
            user_id,
            MIN(event_date) AS start_date,
            MAX(event_date) AS last_event_date,
            MAX(monthly_amount) AS max_historical_amount,
            SUM(
                CASE
                    WHEN event_type = 'downgrade' THEN 1
                    ELSE 0
                END
            ) AS downgrade_count
        FROM subscription_events
        GROUP BY user_id
    ),
    latest_event AS (
        SELECT
            user_id,
            event_type AS last_event_type,
            plan_name AS current_plan,
            monthly_amount AS current_monthly_amount
        FROM user_with_last_event
        WHERE rn = 1
    )
SELECT
    l.user_id,
    l.current_plan,
    l.current_monthly_amount,
    h.max_historical_amount,
    DATEDIFF(h.last_event_date, h.start_date) AS days_as_subscriber
FROM latest_event l
JOIN user_history h ON l.user_id = h.user_id
WHERE
    -- 过滤满足四项流失风险条件的客户并按要求排序
    l.last_event_type <> 'cancel'
    AND h.downgrade_count >= 1
    AND l.current_monthly_amount < 0.5 * h.max_historical_amount
    AND DATEDIFF(h.last_event_date, h.start_date) >= 60
ORDER BY days_as_subscriber DESC, l.user_id ASC;
