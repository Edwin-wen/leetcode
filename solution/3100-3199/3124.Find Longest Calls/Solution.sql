-- ============================================================================
-- 3124. 查找最长的电话 - 方法一：等值连接 + 窗口函数 RANK
-- 【题目描述】
-- 表：Contacts
-- 
-- +-------------+---------+
-- | Column Name | Type |
-- +-------------+---------+
-- | id | int |
-- | first_name | varchar |
-- | last_name | varchar |
-- +-------------+---------+
-- id 是这张表的主键（有不同值的列）。
-- id 是 Calls 表的外键（引用列）。
-- 这张表的每一行都包含 id，first_name 和 last_name。
-- 
-- 表：Calls
-- 
-- +-------------+------+
-- | Column Name | Type |
-- +-------------+------+
-- | contact_id | int |
-- | type | enum |
-- | duration | int |
-- +-------------+------+
-- (contact_id, type, duration) 是这张表的主键（有不同值的列）。
-- type 字段是 ('incoming', 'outgoing') 的 ENUM (category)。
-- 这张表的每一行包含有 calls, 包括 contact_id，type 和以秒为单位的 duration 的信息。
-- 
-- 编写一个解决方案来找到 三个最长的呼入 和 呼出 电话。
-- 
-- 返回结果表，以 type，duration 和 first_name 降序排序 ，duration 的格式必须为 HH:MM:SS。
-- 
-- 结果格式如下所示。
-- 
-- 示例 1：
-- 
-- 输入：
-- 
-- Contacts 表：
-- 
-- +----+------------+-----------+
-- | id | first_name | last_name |
-- +----+------------+-----------+
-- | 1 | John | Doe |
-- | 2 | Jane | Smith |
-- | 3 | Alice | Johnson |
-- | 4 | Michael | Brown |
-- | 5 | Emily | Davis |
-- +----+------------+-----------+
-- 
-- Calls 表：
-- 
-- +------------+----------+----------+
-- | contact_id | type | duration |
-- +------------+----------+----------+
-- | 1 | incoming | 120 |
-- | 1 | outgoing | 180 |
-- | 2 | incoming | 300 |
-- | 2 | outgoing | 240 |
-- | 3 | incoming | 150 |
-- | 3 | outgoing | 360 |
-- | 4 | incoming | 420 |
-- | 4 | outgoing | 200 |
-- | 5 | incoming | 180 |
-- | 5 | outgoing | 280 |
-- +------------+----------+----------+
-- 
-- 输出：
-- 
-- +-----------+----------+-------------------+
-- | first_name| type | duration_formatted|
-- +-----------+----------+-------------------+
-- | Michael | incoming | 00:07:00 |
-- | Jane | incoming | 00:05:00 |
-- | Emily | incoming | 00:03:00 |
-- | Alice | outgoing | 00:06:00 |
-- | Emily | outgoing | 00:04:40 |
-- | Jane | outgoing | 00:04:00 |
-- +-----------+----------+-------------------+
-- 
-- 解释:
-- 
--  - Michael 有一通长达 7 分钟的呼入电话。
-- 
--  - Jane 有一通长达 5 分钟的呼入电话。
-- 
--  - Emily 有一通长达 3 分钟的呼入电话。
-- 
--  - Alice 有一通长达 6 分钟的呼出电话。
-- 
--  - Emily 有一通长达 4 分 40 秒的呼出电话。
-- 
--  - Jane 有一通长达 4 分钟的呼出电话。
-- 
-- 注意：输出表以 type，duration 和 first_name 降序排序。
-- 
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
