-- ============================================================================
-- 176. 第二高的薪水 - 方法三：使用 DISTINCT 和窗口函数
-- 
-- 【算法思路】
-- 利用窗口函数 DENSE_RANK() OVER (ORDER BY salary DESC) 为所有薪水生成无跳号的降序名次（相同薪水名次并列）。
-- 随后筛选出排名 rk = 2 的记录并用 DISTINCT 去重，最后再包裹外层标量子查询，使不存在第 2 名时返回单行 NULL。
-- 
-- 【图示推演】
-- Employee.salary = [300, 300, 200, 100]
--   DENSE_RANK DESC -> (300, rk=1), (300, rk=1), (200, rk=2), (100, rk=3)
--   筛选 WHERE rk = 2 并 DISTINCT -> 200 (若无 rk=2 则外层返回 NULL)
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，窗口函数排序耗时 O(n log n)。
-- 空间复杂度：O(n)，CTE 临时表 T 存储各行及对应排名。
-- ============================================================================

# Write your MySQL query statement below
-- DENSE_RANK 保证并列最高薪水同为第 1 名，第二高薪水严格获得 rk = 2
WITH T AS (SELECT salary, DENSE_RANK() OVER (ORDER BY salary DESC) AS rk FROM Employee)
-- 对 rk = 2 去重并用外层 SELECT 兜底输出单行 NULL
SELECT (SELECT DISTINCT salary FROM T WHERE rk = 2) AS SecondHighestSalary;
