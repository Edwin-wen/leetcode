-- ============================================================================
-- 3050. 披萨配料成本分析 - 方法一：窗口函数 + 条件连接
-- 
-- 【题目描述】
-- 表：Toppings
-- 
-- +--------------+---------+
-- | Column Name | Type |
-- +--------------+---------+
-- | topping_name | varchar |
-- | cost | decimal |
-- +--------------+---------+
-- topping_name 是这张表的主键。
-- 这张表的每一行包含配料名和配料的花费。
-- 
-- 编写一个解决方案根据给定的配料表来计算 所有可能的 3 种配料 披萨组合的 总花费。总花费必须 舍入 到 2 位 整数。
-- 
-- 注意：
-- 
--  - 不要 包含 重复 配料的披萨。例如，‘Pepperoni, Pepperoni, Onion Pizza’。
-- 
--  - 配料 必须 以 字母顺序 排序。例如，'Chicken, Onions, Sausage'。'Onion, Sausage, Chicken' 不会被通过。
-- 
-- 返回结果表，以总花费 降序 排序，配料的组合 升序 排序。
-- 
-- 返回格式如下所示。
-- 
-- 示例 1：
-- 
-- 输入：
-- Toppings 表：
-- +--------------+------+
-- | topping_name | cost |
-- +--------------+------+
-- | Pepperoni | 0.50 |
-- | Sausage | 0.70 |
-- | Chicken | 0.55 |
-- | Extra Cheese | 0.40 |
-- +--------------+------+
-- 输出：
-- +--------------------------------+------------+
-- | pizza | total_cost |
-- +--------------------------------+------------+
-- | Chicken,Pepperoni,Sausage | 1.75 |
-- | Chicken,Extra Cheese,Sausage | 1.65 |
-- | Extra Cheese,Pepperoni,Sausage | 1.60 |
-- | Chicken,Extra Cheese,Pepperoni | 1.45 |
-- +--------------------------------+------------+
-- 解释：
-- 这三种配料只有四种不同的组合：
--  - Chicken, Pepperoni, Sausage：总花费是 $1.75 (Chicken $0.55，Pepperoni $0.50，Sausage $0.70)。
--  - Chicken, Extra Cheese, Sausage：总花费是 $1.65 (Chicken $0.55，Extra Cheese $0.40，Sausage $0.70)。
--  - Extra Cheese, Pepperoni, Sausage：总花费是 $1.60 (Extra Cheese $0.40，Pepperoni $0.50，Sausage $0.70)。
--  - Chicken, Extra Cheese, Pepperoni：总花费是 $1.45 (Chicken $0.55，Extra Cheese $0.40，Pepperoni $0.50)。
-- 输出表根据总花费降序排序。
-- 
-- 【算法思路】
-- 题目要求找出所有 3 种不同配料的组合，且组合内配料名按字母序排列、无重复组合。
-- 先用窗口函数 RANK() OVER (ORDER BY topping_name) 为每种配料按字母序分配排名 rk，
-- 再将临时表 T 自连接三次并限定 t1.rk < t2.rk < t3.rk，既保证了 3 种配料互不重复，
-- 又自动满足字母升序排列。最后拼接配料名、累加总成本并按总成本降序、名称升序输出。
-- 
-- 【图示推演】
-- 排序赋秩后：Chicken(1), Extra Cheese(2), Pepperoni(3), Sausage(4)
-- 按 t1.rk < t2.rk < t3.rk 连接得到 C(4,3) = 4 组有序组合：
--   (1,2,3), (1,2,4), (1,3,4), (2,3,4)
-- 计算三者 cost 之和并按 (total_cost DESC, pizza ASC) 排序。
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n^3)，其中 n 为配料种类数，需枚举所有三元组组合。
-- 空间复杂度：O(n^3)，存储三元组连接及排序的中间结果。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        -- 按配料名字母序赋秩 rk，用于后续严格递增自连接去重
        SELECT *, RANK() OVER (ORDER BY topping_name) AS rk
        FROM Toppings
    )
SELECT
    CONCAT(t1.topping_name, ',', t2.topping_name, ',', t3.topping_name) AS pizza,
    t1.cost + t2.cost + t3.cost AS total_cost
FROM T AS t1
-- 通过 t1.rk < t2.rk < t3.rk 保证三配料互异且按字典序排列
JOIN T AS t2 ON t1.rk < t2.rk
JOIN T AS t3 ON t2.rk < t3.rk
ORDER BY 2 DESC, 1 ASC;
