-- ============================================================================
-- 1873. 计算特殊奖金 - 方法一：IF 条件判断 + ORDER BY 排序
-- 
-- 【算法思路】
-- 1. 雇员获得 100% 工资作为奖金的条件是：employee_id 为奇数且 name 不以 'M' 开头；否则奖金为 0。
-- 2. 在 SELECT 中使用 IF(employee_id % 2 = 0 OR LEFT(name, 1) = 'M', 0, salary) 直接计算 bonus 列，并按 employee_id（第 1 列）升序排序。
-- 
-- 【图示推演】
-- 以示例员工为例：
--   (2, Meir, 3000):   id 偶数且 M 开头 -> bonus = 0
--   (3, Michael, 3800): M 开头 -> bonus = 0
--   (7, Addilyn, 7400): id 奇数且非 M 开头 -> bonus = 7400
-- 
-- 【复杂度分析】
--  - 时间复杂度：O(N log N)，按 employee_id 排序开销，其中 N 为员工表行数。
--  - 空间复杂度：O(1)，无额外临时表。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    employee_id,
    -- 若工号为偶数或姓名以 M 开头则奖金为 0，否则为全额工资
    IF(employee_id % 2 = 0 OR LEFT(name, 1) = 'M', 0, salary) AS bonus
FROM employees
ORDER BY 1;
