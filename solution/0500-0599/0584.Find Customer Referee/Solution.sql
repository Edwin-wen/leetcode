-- ============================================================================
-- 584. 寻找用户推荐人 - 方法一：条件过滤
-- 
-- 【算法思路】
-- SQL 中 NULL 与任何值的比较（包括 != 2）都会返回 UNKNOWN 而非 TRUE，直接写 referee_id != 2 会漏掉没有推荐人的客户。
-- 使用 IFNULL(referee_id, 0) != 2 将 NULL 映射为 0 后再比较，即可同时保留无推荐人与非 2 号推荐人的客户。
-- 
-- 【图示推演】
--   (Will, null) -> IFNULL(null, 0) = 0 != 2  [保留]
--   (Alex, 2)    -> IFNULL(2, 0)    = 2 == 2  [过滤]
--   (Zack, 1)    -> IFNULL(1, 0)    = 1 != 2  [保留]
-- 
-- 【复杂度分析】
-- 时间复杂度 O(N)，空间复杂度 O(1)（流式过滤），其中 N 为 Customer 表行数。
-- ============================================================================

# Write your MySQL query statement below
SELECT name
FROM Customer
-- 用 IFNULL 把 NULL 转为 0，防止 SQL 三值逻辑漏掉无推荐人的客户
WHERE IFNULL(referee_id, 0) != 2;
