-- ============================================================================
-- 1454. 活跃用户 - 方法一：去重 + 窗口函数连续日期分组
-- 【算法思路】
-- 同一用户一天内可能多次登录，先将 Logins 与 Accounts 连接并去重（SELECT DISTINCT），确保每个用户每天至多一条记录。
-- 对每个用户按登录日期排序赋行号 ROW_NUMBER()，用 login_date 减去行号天数得到基准日期 g：连续登录的日期具有相同的 g。
-- 按 (id, g) 分组筛选记录数 >= 5 的用户，去重并按 id 升序输出。
-- 【图示推演】
-- 用户 7 去重登录日期：05-30(rn=1), 05-31(rn=2), 06-01(rn=3), 06-02(rn=4), 06-03(rn=5)
-- 计算基准日期 g = login_date - rn 天：
--   全部得到相同的 g = 2020-05-29 -> 按 (id=7, g) 分组 COUNT(*) = 5 >= 5 -> 活跃用户
-- 【复杂度分析】
-- 时间复杂度 O(n log n)（排序与窗口函数），空间复杂度 O(n)，其中 n 为登录记录数。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        -- 连接两表并去重，消除同一用户单日多次登录的重复记录
        SELECT DISTINCT *
        FROM Logins
        JOIN Accounts USING (id)
    ),
    P AS (
        SELECT
            *,
            -- 用登录日期减去用户内按日期排序的行号，连续日期会映射到同一基准日期 g
            DATE_SUB(
                login_date,
                INTERVAL ROW_NUMBER() OVER (
                    PARTITION BY id
                    ORDER BY login_date
                ) DAY
            ) g
        FROM T
    )
SELECT DISTINCT id, name
FROM P
GROUP BY id, g
-- 按用户与基准日期分组，筛选连续登录不少于 5 天的活跃用户
HAVING COUNT(*) >= 5
ORDER BY 1;
