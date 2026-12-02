-- ============================================================================
-- 177. 第N高的薪水 - 方法一：排序 + LIMIT
-- 
-- 【算法思路】
-- 求第 N 高的不同薪水：先对薪水去重并按降序排列，第 N 高对应的 0-based 偏移量为 N - 1。
-- 在 MySQL 存储函数中先令 N = N - 1，再通过 DISTINCT + ORDER BY salary DESC + LIMIT 1 OFFSET N 精确取第 N 条；
-- 外层套一层 SELECT (...) 在不足 N 个不同薪水时将空集转换为 NULL。
-- Pandas 实现需额外特判 N < 1 及去重后长度不足 N 的情况。
-- 
-- 【图示推演】
-- Employee.salary = [100, 200, 300], N = 2
--   去重降序: [300, 200, 100]
--   偏移计算: N - 1 = 1 -> 取索引 1 处的值 -> 200
--   若 N = 4 (越界) -> 返回 NULL / None
-- 
-- 【复杂度分析】
-- 时间复杂度：O(m log m)，其中 m 为员工表行数，主要开销在去重与排序。
-- 空间复杂度：O(m)，用于保存去重排序后的薪水序列。
-- ============================================================================

CREATE FUNCTION getNthHighestSalary(N INT) RETURNS INT
BEGIN
    -- MySQL 的 OFFSET 从 0 开始计数，预先减 1 以定位第 N 高
    SET N = N - 1;
  RETURN (
      # Write your MySQL query statement below.
      -- 外层 SELECT 将内层空查询结果转换为单个 NULL
      SELECT (
          SELECT DISTINCT salary
          FROM Employee
          ORDER BY salary DESC
          -- 跳过前 N-1 个更高的不同薪水，取紧接着的 1 条
          LIMIT 1 OFFSET N
      )
  );
END
