-- ============================================================================
-- 2205. 有资格享受折扣的用户数量 - 方法一：行级过滤 + COUNT(DISTINCT)
-- 【题目描述】
-- 表: Purchases
-- 
-- +-------------+----------+
-- | Column Name | Type |
-- +-------------+----------+
-- | user_id | int |
-- | time_stamp | datetime |
-- | amount | int |
-- +-------------+----------+
-- (user_id, time_stamp) 是该表的主键。
-- 每一行都包含 ID 为 user_id 的用户的购买时间和支付金额的信息。
-- 
-- 如果用户在时间间隔 [startDate, endDate] 内进行过一次购买了至少 minAmount 金额的商品，则有资格获得折扣。若要将日期转换为时间，两个日期都应该被视为一天的 开始 (即 endDate = 2022-03-05 应该被视为时间 2022-03-05 00:00:00)。
-- 
-- 编写一个 SQL 来查询有资格享受折扣的用户数量。
-- 
-- 查询结果格式如下所示。
-- 
-- 示例 1:
-- 
-- 输入:
-- Purchases 表:
-- +---------+---------------------+--------+
-- | user_id | time_stamp | amount |
-- +---------+---------------------+--------+
-- | 1 | 2022-04-20 09:03:00 | 4416 |
-- | 2 | 2022-03-19 19:24:02 | 678 |
-- | 3 | 2022-03-18 12:03:09 | 4523 |
-- | 3 | 2022-03-30 09:43:42 | 626 |
-- +---------+---------------------+--------+
-- startDate = 2022-03-08, endDate = 2022-03-20, minAmount = 1000
-- 输出:
-- +----------+
-- | user_cnt |
-- +----------+
-- | 1 |
-- +----------+
-- 解释:
-- 在这三个用户中，只有用户 3 有资格享受折扣。
--  - 用户 1 有一次购买的金额大于 minAmount，但不在时间间隔内。
--  - 用户 2 在时间间隔内有一次购买，但金额小于 minAmount。
--  - 用户 3 是唯一一个购买行为同时满足这两个条件的用户。
-- 
-- 重要提示：此问题与 2230. 查找可享受优惠的用户 基本相同。
-- 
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
