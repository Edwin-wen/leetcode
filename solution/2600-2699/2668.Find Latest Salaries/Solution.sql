-- ============================================================================
-- 2668. 查询员工当前薪水 - 方法一：分组聚合
-- 
-- 【算法思路】
-- 由于员工薪水逐年递增，同一员工的多条历史记录中最大值即为当前最新薪水。
-- 按 emp_id 分组并对 salary 取 MAX 聚合，其余个人信息在组内一致，最后按 emp_id 升序输出。
-- 
-- 【图示推演】
-- 输入表 Salary 中 emp_id = 1 有两条记录：(1, Todd, Wilson, 110000, D1006) 与 (1, Todd, Wilson, 106119, D1006)
-- 1. GROUP BY emp_id 将同一员工的记录归为一组
-- 2. MAX(salary) 选出该员工的最高薪水 110000 作为当前薪水
-- 3. ORDER BY emp_id 按员工编号升序返回最终结果表
-- 
-- 【复杂度分析】
--  - 时间复杂度：O(n log n)，分组聚合与排序的开销，其中 n 为 Salary 表行数。
--  - 空间复杂度：O(n)，用于分组哈希表或排序缓冲区。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    emp_id,
    firstname,
    lastname,
    -- 薪水逐年递增，取组内最大值即为当前最新薪水
    MAX(salary) AS salary,
    department_id
FROM Salary
-- 按员工编号分组，合并同一员工的历史薪资记录
GROUP BY emp_id
-- 按 emp_id 升序排列输出结果
ORDER BY emp_id;
