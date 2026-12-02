-- ============================================================================
-- 570. 至少有5名直接下属的经理 - 方法一：分组统计 + 连接
-- 
-- 【算法思路】
-- 先按 managerId 分组统计每位经理拥有的直接下属人数，并筛选出人数 >= 5 的经理编号。
-- 再将该聚合结果按 id 与原 Employee 表内连接，即可取出对应经理的姓名。
-- 
-- 【图示推演】
--   Employee: (101,John,Null), (102..106, managerId=101)
--   按 managerId 分组统计 -> {101: 5} -> 过滤 >= 5 得 id=101
--   连接 Employee(id=101) -> 输出 name = 「John」
-- 
-- 【复杂度分析】
-- 时间复杂度 O(N)，空间复杂度 O(N)，其中 N 为员工表的行数。
-- ============================================================================

# Write your MySQL query statement below
SELECT name
FROM Employee
JOIN (
    -- 子查询按 managerId 分组统计直接下属数并筛选至少 5 人的经理 id
    SELECT managerId AS id, COUNT(1) AS cnt
    FROM Employee
    GROUP BY 1
    HAVING cnt >= 5
) AS t
    -- 将满足条件的经理 id 与 Employee 表连接以输出姓名
    USING (id);
