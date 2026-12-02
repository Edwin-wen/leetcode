-- ============================================================================
-- 1050. 合作过至少三次的演员和导演 - 方法一：分组统计
-- 
-- 【算法思路】
-- 表中的每一行对应一次演员与导演的合作记录（timestamp 为主键），统计某对组合的合作次数只需按 (actor_id, director_id) 分组计数。
-- 使用 GROUP BY 对两个编号联合分组后，在 HAVING 子句中用 COUNT(1) >= 3 过滤出合作至少三次的组合即可。
-- 
-- 【图示推演】
-- ActorDirector 表按 (actor_id, director_id) 分组：
--   (1, 1) -> 记录 timestamp=0, 1, 2 -> COUNT=3 >= 3 (保留)
--   (1, 2) -> 记录 timestamp=3, 4    -> COUNT=2 < 3  (过滤)
--   (2, 1) -> 记录 timestamp=5, 6    -> COUNT=2 < 3  (过滤)
-- 最终输出：(1, 1)
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n)，一次分组聚合扫描全表（视索引或哈希聚合情况而定）；空间复杂度：O(k)，k 为不同合作对的数量。
-- ============================================================================

# Write your MySQL query statement below
SELECT actor_id, director_id
FROM ActorDirector
-- 按 SELECT 中第 1、2 列即 (actor_id, director_id) 联合分组
GROUP BY 1, 2
-- 筛选组内合作记录数不少于 3 次的演员与导演组合
HAVING COUNT(1) >= 3;
