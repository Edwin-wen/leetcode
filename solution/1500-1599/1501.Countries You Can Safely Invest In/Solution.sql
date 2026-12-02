-- ============================================================================
-- 1501. 可以放心投资的国家 - 方法一：等值连接 + 分组 + 子查询
-- 【算法思路】
-- 将 Person 与 Calls 按 id IN (caller_id, callee_id) 连接，使每条通话记录同时计入主叫与被叫双方所在国家；再通过 LEFT(phone_number, 3) = country_code 连接 Country 表。
-- 按国家分组计算各国平均通话时长，外层筛选出严格大于 Calls 表全局平均通话时长的国家。
-- 【图示推演】
-- Person(id, phone) JOIN Calls(id in caller/callee) JOIN Country(left 3 = code)
-- 按 country 分组求 AVG(duration) 得各国平均时长
-- 过滤 duration > (SELECT AVG(duration) FROM Calls)
-- 【复杂度分析】
-- 时间复杂度：O(P + C)，空间复杂度：O(P + C)，其中 P、C 为人数与通话记录数。
-- ============================================================================

# Write your MySQL query statement below
SELECT country
FROM (
    SELECT c.name AS country, AVG(duration) AS duration
    FROM Person
    -- 主叫和被叫均计入对应用户的通话记录
    JOIN Calls ON id IN (caller_id, callee_id)
    JOIN Country AS c ON LEFT(phone_number, 3) = country_code
    GROUP BY 1
) AS t
-- 筛选平均通话时长严格高于全球平均水平的国家
WHERE duration > (SELECT AVG(duration) FROM Calls);
