-- ============================================================================
-- 3673. 查找僵尸会话 - 方法一：分组统计
-- 
-- 【算法思路】
-- 1. 按 (session_id, user_id) 对事件表分组，统计每个会话的持续时长（最大与最小时间戳之差的分钟数）以及 scroll、click、purchase 三类事件的发生次数。
-- 2. 依据僵尸会话的四个条件进行过滤：持续时长 >= 30 分钟、滚动次数 >= 5、点击滚动比 < 0.20、购买次数 == 0。
-- 3. 最后按 scroll_count 降序、session_id 升序排列并返回目标列。
-- 
-- 【图示推演】
-- 事件表按 session_id 分组聚合：
--   S1 (U1): 时长=40min, scroll=6, click=1 (1/6=0.17<0.2), purchase=0 -> 满足条件(保留)
--   S2 (U2): 时长=35min, scroll=5, click=2 (2/5=0.40>=0.2), purchase=0 -> 点击比过高(过滤)
--   S3 (U3): 时长=45min, scroll=8, click=0 (0/8=0.00<0.2), purchase=1 -> 存在购买(过滤)
-- 排序输出: 按 scroll_count DESC, session_id ASC -> [S1]
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，分组聚合耗时 O(n)，结果排序耗时 O(k log k)（k 为满足条件的会话数）。
-- 空间复杂度：O(n)，用于存储分组聚合后的中间结果。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    session_id,
    user_id,
    -- 计算同一会话首尾事件的时间差（分钟）
    TIMESTAMPDIFF(MINUTE, MIN(event_timestamp), MAX(event_timestamp)) session_duration_minutes,
    SUM(event_type = 'scroll') scroll_count
FROM app_events
-- 按会话 ID 分组聚合
GROUP BY session_id
HAVING
    -- 过滤满足时长、点击滚动比、无购买及滚动次数条件的僵尸会话
    session_duration_minutes >= 30
    AND SUM(event_type = 'click') / SUM(event_type = 'scroll') < 0.2
    AND SUM(event_type = 'purchase') = 0
    AND SUM(event_type = 'scroll') >= 5
-- 按滚动次数降序、会话 ID 升序输出
ORDER BY scroll_count DESC, session_id;
