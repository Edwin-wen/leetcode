-- ============================================================================
-- 1369. 获取最近第二次的活动 - 方法一：窗口函数
-- 【算法思路】
-- 在子查询中使用窗口函数：按 username 分区、startdate 降序计算每条活动的排名 rk，同时统计每个用户的总活动数 cnt。
-- 外层查询筛选出 rk = 2（最近第二次活动）或 cnt = 1（仅有一条活动）的记录即可。
-- 【图示推演】
-- Alice: (Travel,02-24,rk=1,cnt=3), (Dancing,02-21,rk=2,cnt=3), (Travel,02-12,rk=3,cnt=3) -> 取 rk=2
-- Bob:   (Travel,02-11,rk=1,cnt=1) -> 取 cnt=1
-- 输出: (Alice, Dancing, ...), (Bob, Travel, ...)
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，空间复杂度：O(n)，其中 n 为 UserActivity 表行数。
-- ============================================================================

SELECT
    username,
    activity,
    startdate,
    enddate
FROM (
    SELECT
        *,
        -- 按用户分区、开始日期降序计算活动排名
        RANK() OVER (
            PARTITION BY username
            ORDER BY startdate DESC
        ) AS rk,
        -- 统计每个用户的总活动次数
        COUNT(username) OVER (PARTITION BY username) AS cnt
    FROM UserActivity
) AS a
-- 保留最近第二次活动，或仅有一次活动的记录
WHERE a.rk = 2 OR a.cnt = 1;
