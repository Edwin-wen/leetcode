-- ============================================================================
-- 3451. 查找无效的 IP 地址 - 方法一：条件过滤 + 分组计数
-- 
-- 【算法思路】
-- 合法 IPv4 地址必须恰好包含 4 个由 '.' 分隔的八位字节，且每个字节均为无前导零的 [0, 255] 整数。
-- 筛选出不满足上述任一条件的无效 IP 记录，按 ip 分组统计出现次数 invalid_count，最后按 invalid_count 降序、ip 降序排序返回。
-- 
-- 【图示推演】
-- 无效判定示例:
--   「192.168.1.1」   -> 4 段且均在 [0,255] 无前导零 -> 合法
--   「256.1.2.3」     -> 首段 256 > 255 -> 无效
--   「192.168.001.1」 -> 第 3 段含前导零 「001」 -> 无效
--   「192.168.1」     -> 仅 3 段 != 4 -> 无效
-- 
-- 【复杂度分析】
-- 时间复杂度：O(N log N)，过滤耗时 O(N)，分组与排序耗时 O(N log N)。
-- 空间复杂度：O(N)，用于存储过滤与分组聚合结果。
-- ============================================================================

SELECT
    ip,
    COUNT(*) AS invalid_count
FROM logs
WHERE
    -- 条件 1：点号数量不等于 3（即非 4 段）
    LENGTH(ip) - LENGTH(REPLACE(ip, '.', '')) != 3

    -- 条件 2：任意一段以 0 开头且后接数字（存在前导零）
    OR SUBSTRING_INDEX(ip, '.', 1) REGEXP '^0[0-9]'
    OR SUBSTRING_INDEX(SUBSTRING_INDEX(ip, '.', 2), '.', -1) REGEXP '^0[0-9]'
    OR SUBSTRING_INDEX(SUBSTRING_INDEX(ip, '.', 3), '.', -1) REGEXP '^0[0-9]'
    OR SUBSTRING_INDEX(ip, '.', -1) REGEXP '^0[0-9]'

    -- 条件 3：任意一段数值大于 255，最后分组计数并双降序排序
    OR SUBSTRING_INDEX(ip, '.', 1) > 255
    OR SUBSTRING_INDEX(SUBSTRING_INDEX(ip, '.', 2), '.', -1) > 255
    OR SUBSTRING_INDEX(SUBSTRING_INDEX(ip, '.', 3), '.', -1) > 255
    OR SUBSTRING_INDEX(ip, '.', -1) > 255

GROUP BY 1
ORDER BY 2 DESC, 1 DESC;
