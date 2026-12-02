-- ============================================================================
-- 1715. 苹果和橘子的个数 - 方法一：左连接 + 空值处理求和
-- 
-- 【算法思路】
-- 每个大箱子 (Boxes) 可能装有一个小盒子 (Chests)，也可能 chest_id 为空；总果数等于所有大箱子与对应小盒子果数之和。
-- 以 Boxes 为左表、Chests 为右表，按 chest_id 执行左连接（LEFT JOIN），保留所有大箱子记录。
-- 将连接后可能出现的空值（NULL / NaN）填充为 0，分别对苹果列和橘子列求和即可得到单行汇总结果。
-- 
-- 【图示推演】
-- Boxes 左连接 Chests (ON chest_id)：
--   box_id | chest_id | b.apple | c.apple | 合计苹果
--   -------+----------+---------+---------+---------
--     1    |   NULL   |    6    |  NULL->0|    6
--     2    |    14    |    4    |    5    |    9
--   最终汇总：SUM(合计苹果) = 15，橘子同理求和
-- 
-- 【复杂度分析】
--  - 时间复杂度：O(N + M)，其中 N、M 分别为 Boxes 表和 Chests 表的行数。
--  - 空间复杂度：O(N + M)，用于连接结果表的存储与聚合计算。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    -- 用 IFNULL 将空值转为 0 后汇总苹果总数
    SUM(IFNULL(b.apple_count, 0) + IFNULL(c.apple_count, 0)) AS apple_count,
    -- 用 IFNULL 将空值转为 0 后汇总橘子总数
    SUM(IFNULL(b.orange_count, 0) + IFNULL(c.orange_count, 0)) AS orange_count
FROM Boxes AS b
-- 按 chest_id 左连接 Chests 表，保留无小盒子的箱子
LEFT JOIN Chests AS c USING (chest_id);
