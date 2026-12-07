-- ============================================================================
-- 3050. 披萨配料成本分析 - 方法一：窗口函数 + 条件连接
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
