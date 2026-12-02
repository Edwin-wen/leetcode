-- ============================================================================
-- 1501. 可以放心投资的国家 - 方法二：CTE 公共表表达式
-- 【算法思路】
-- 与方法一核心连接逻辑一致，将三表连接并按国家聚合平均通话时长的查询定义为公共表表达式 T。
-- 外层直接从 T 中筛选出平均时长严格大于全球平均通话时长的国家，使 SQL 结构更清晰易读。
-- 【图示推演】
-- CTE T: 关联 Person、Calls、Country 并按国家求 AVG(duration)
-- 外层查询: SELECT country FROM T
-- 过滤条件: WHERE duration > (SELECT AVG(duration) FROM Calls)
-- 【复杂度分析】
-- 时间复杂度：O(P + C)，空间复杂度：O(P + C)，其中 P、C 为人数与通话记录数。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT c.name AS country, AVG(duration) AS duration
        FROM Person
        -- 将通话记录关联到主叫与被叫双方用户
        JOIN Calls ON id IN (caller_id, callee_id)
        JOIN Country AS c ON LEFT(phone_number, 3) = country_code
        GROUP BY 1
    )
SELECT country
FROM T
-- 对比 CTE 中的国家均值与全局平均通话时长
WHERE duration > (SELECT AVG(duration) FROM Calls);
