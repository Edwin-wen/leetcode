-- ============================================================================
-- 1270. 向公司 CEO 汇报工作的所有人 - 方法一：两次自连接
-- 【算法思路】
-- 公司汇报层级至多为 3 层，且 CEO 的 employee_id 为 1，其 manager_id 也为 1。
-- 对 Employees 表进行两次自连接：e1 -> e2 -> e3，分别沿 manager_id 向上追踪两级直属经理，再检查 e3.manager_id = 1 即可覆盖 1 层、2 层和 3 层汇报关系。
-- 最后排除 CEO 本人（e1.employee_id != 1），即可得到所有直接或间接向 CEO 汇报的员工 ID。
-- 【图示推演】
-- 以示例数据为例（CEO 为 1，其 manager_id = 1）：
-- e1(7) --manager--> e2(4) --manager--> e3(2) --manager--> 1  (满足，输出 7)
-- e1(4) --manager--> e2(2) --manager--> e3(1) --manager--> 1  (满足，输出 4)
-- e1(2) --manager--> e2(1) --manager--> e3(1) --manager--> 1  (满足，输出 2)
-- e1(3) --manager--> e2(3) --manager--> e3(3) --manager--> 3  (不等于 1，过滤)
-- 【复杂度分析】
-- 时间复杂度：O(n)，借助主键 employee_id 索引完成两次等值连接；空间复杂度：O(1)（不计结果集）。
-- ============================================================================

# Write your MySQL query statement below
SELECT e1.employee_id
FROM Employees AS e1
-- 第一次自连接：定位员工 e1 的直属经理 e2
JOIN Employees AS e2 ON e1.manager_id = e2.employee_id
-- 第二次自连接：定位经理 e2 的上级经理 e3
JOIN Employees AS e3 ON e2.manager_id = e3.employee_id
-- 排除 CEO 本人，并要求向上第三级经理为 CEO（含不足三层在 CEO 处自环的情况）
WHERE e1.employee_id != 1 AND e3.manager_id = 1;
