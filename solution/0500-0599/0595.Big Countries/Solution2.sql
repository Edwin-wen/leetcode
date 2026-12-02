-- ============================================================================
-- 595. 大的国家 - 方法二：UNION 合并
-- 
-- 【算法思路】
-- 分别查询「面积 >= 3000000」和「人口 >= 25000000」的两个子结果集，再用 UNION 合并并自动去重。
-- 当 area 与 population 分别建有单列索引时，UNION 拆分相比 OR 更容易命中各自索引。
-- 
-- 【图示推演】
--   子查询 1 (area >= 3000000)  ∪  子查询 2 (population >= 25000000)
--   UNION 自动去除两条件同时成立的重复国家行
--   输出 name, population, area
-- 
-- 【复杂度分析】
-- 时间复杂度 O(N log N)（UNION 去重代价），空间复杂度 O(N)，其中 N 为 World 表行数。
-- ============================================================================

# Write your MySQL query statement below
SELECT name, population, area
FROM World
-- 筛选面积达标的国家并与人口达标集合做 UNION 合并去重
WHERE area >= 3000000
UNION
SELECT name, population, area
FROM World
-- 筛选人口至少 2500 万的国家
WHERE population >= 25000000;
