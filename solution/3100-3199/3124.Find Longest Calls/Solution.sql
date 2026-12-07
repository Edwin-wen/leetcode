-- ============================================================================
-- 3124. 查找最长的电话 - 方法一：等值连接 + 窗口函数 RANK
-- 【算法思路】
-- 将 Calls 表与 Contacts 表按 contact_id = id 等值连接，获取联系人姓名与通话信息。
-- 将秒数 duration 格式化为 HH:MM:SS 字符串，并按通话类型 type 分组、按 duration 降序使用 RANK() 计算组内排名 rk。
-- 筛选出 rk <= 3 的记录，最后按 type、duration_formatted、first_name 均降序排序返回。
-- 【图示推演】
-- 1. Calls JOIN Contacts -> 每条通话附带 first_name
-- 2. 按 type (incoming / outgoing) 分区，对 duration 降序计算 RANK() -> 记为 rk
-- 3. 过滤 WHERE rk <= 3，保留呼入与呼出各自时长前三名
-- 4. 按 type DESC, duration_formatted DESC, first_name DESC 输出。
-- 【复杂度分析】
-- 时间复杂度：O(N log N)，其中 N 为 Calls 表行数，主要消耗在分组排序上。
-- 空间复杂度：O(N)，用于连接后的中间结果与排名列。
-- ============================================================================

WITH
    T AS (
        SELECT
            first_name,
            type,
            -- 将秒数 duration 格式化为 HH:MM:SS 字符串
            DATE_FORMAT(SEC_TO_TIME(duration), "%H:%i:%s") AS duration_formatted,
            -- 按通话类型分区并按时长降序计算 RANK 排名
            RANK() OVER (
                PARTITION BY type
                ORDER BY duration DESC
            ) AS rk
        FROM Calls AS c1
        JOIN Contacts AS c2 ON c1.contact_id = c2.id
    )
SELECT
    first_name,
    type,
    duration_formatted
FROM T
-- 仅保留各通话类型排名前三的记录并按要求三列降序输出
WHERE rk <= 3
ORDER BY 2 DESC, 3 DESC, 1 DESC;
