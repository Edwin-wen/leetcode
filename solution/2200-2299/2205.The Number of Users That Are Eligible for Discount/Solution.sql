-- ============================================================================
-- 2205. 有资格享受折扣的用户数量 - 方法一：行级过滤 + COUNT(DISTINCT)
-- 【算法思路】
-- 题目要求统计在时间区间 [startDate, endDate] 内至少有一笔单次购买金额 >= minAmount 的不同用户数。
-- 直接在 WHERE 子句中对每条购买记录进行行级过滤（time_stamp BETWEEN startDate AND endDate 且 amount >= minAmount），再用 COUNT(DISTINCT user_id) 对符合条件的用户去重计数。
-- 【图示推演】
-- Purchases 表行级筛选：
-- 1. 检查 time_stamp 是否落在 [startDate, endDate]（DATE 自动转为当日 00:00:00）
-- 2. 检查单笔 amount >= minAmount（非累计金额）
-- 3. 对筛出的记录执行 COUNT(DISTINCT user_id) 得到去重用户数
-- 【复杂度分析】
-- 时间复杂度：O(N)，其中 N 为 Purchases 表记录数（若有索引可更快）。
-- 空间复杂度：O(U)，用于 DISTINCT 去重哈希表，U 为符合条件的用户数。
-- ============================================================================

CREATE FUNCTION getUserIDs(startDate DATE, endDate DATE, minAmount INT) RETURNS INT
BEGIN
  RETURN (
      -- 对满足条件的用户 ID 去重计数
      SELECT COUNT(DISTINCT user_id) AS user_cnt
      FROM Purchases
      -- 行级过滤：时间戳在指定闭区间内且单笔消费不低于 minAmount
      WHERE time_stamp BETWEEN startDate AND endDate AND amount >= minAmount
  );
END
