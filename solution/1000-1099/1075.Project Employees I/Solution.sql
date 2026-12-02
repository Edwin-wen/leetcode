-- ============================================================================
-- 1075. 项目员工 I - 方法一：内连接 + 分组求平均
-- 
-- 【算法思路】
-- 项目成员关系存储在 Project 表，员工工龄存储在 Employee 表，两表通过外键 employee_id 关联。
-- 使用 JOIN ... USING (employee_id) 内连接两张表后，按 project_id 分组，再通过 ROUND(AVG(experience_years), 2) 计算各项目成员平均工龄并保留两位小数。
-- 
-- 【图示推演】
-- Project JOIN Employee ON employee_id：
--   project_id=1: 员工 (1:3年), (2:2年), (3:1年) -> AVG=(3+2+1)/3 = 2.00
--   project_id=2: 员工 (1:3年), (4:2年)          -> AVG=(3+2)/2   = 2.50
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n + m)，连接后按 project_id 分组聚合；空间复杂度：O(n + m)。
-- ============================================================================

# Write your MySQL query statement
-- 计算各项目员工平均工作年限并四舍五入至两位小数
SELECT project_id, ROUND(AVG(experience_years), 2) AS average_years
FROM Project
-- 通过 employee_id 关联项目表与员工表
JOIN Employee USING (employee_id)
GROUP BY 1;
