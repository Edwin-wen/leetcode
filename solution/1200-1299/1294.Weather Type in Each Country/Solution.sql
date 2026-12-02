-- ============================================================================
-- 1294. 不同国家的天气类型 - 方法一：表连接 + 分组聚合
-- 【算法思路】
-- 将 Weather 表与 Countries 表按 country_id 内连接，以获取每个国家的名称 country_name。
-- 使用 WHERE 条件筛选出 2019 年 11 月（'2019-11'）的天气记录。
-- 按国家分组后计算平均气温 AVG(weather_state)，再通过 CASE WHEN 按阈值 <= 15、>= 25 划分为 Cold、Hot 或 Warm。
-- 【图示推演】
-- 过滤 2019-11 记录后按 country_name 分组：
--   USA    : AVG(weather_state) = 15.0 <= 15 -> 'Cold'
--   Morocco: AVG(weather_state) = 25.0 >= 25 -> 'Hot'
--   China  : AVG(weather_state) = 18.0       -> 'Warm'
-- 【复杂度分析】
-- 时间复杂度：O(W + C)，其中 W、C 分别为两表行数；空间复杂度：O(C)。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    country_name,
    -- 根据月均气温划定 Cold / Hot / Warm 天气类型
    CASE
        WHEN AVG(weather_state) <= 15 THEN 'Cold'
        WHEN AVG(weather_state) >= 25 THEN 'Hot'
        ELSE 'Warm'
    END AS weather_type
FROM Weather AS w
JOIN Countries USING (country_id)
-- 仅保留 2019 年 11 月的天气记录并按国家分组聚合
WHERE DATE_FORMAT(day, '%Y-%m') = '2019-11'
GROUP BY 1;
