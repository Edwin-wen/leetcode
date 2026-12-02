-- ============================================================================
-- 580. 统计各专业学生人数 - 方法一：左连接 + 分组统计
-- 
-- 【算法思路】
-- 需要列出所有专业（包括没有学生的专业，人数为 0），因此以 Department 为左表左连接 Student 表。
-- 按 dept_id 分组并用 COUNT(student_id) 计数（NULL 不计入），最后按人数降序、专业名称升序排序。
-- 
-- 【图示推演】
--   Department LEFT JOIN Student USING (dept_id):
--   Engineering -> 2 名学生 -> COUNT(student_id) = 2
--   Science     -> 1 名学生 -> COUNT(student_id) = 1
--   Law         -> NULL     -> COUNT(student_id) = 0
-- 
-- 【复杂度分析】
-- 时间复杂度 O(D log D + S)，空间复杂度 O(D)，其中 D 为专业数，S 为学生数。
-- ============================================================================

# Write your MySQL query statement below
SELECT dept_name, COUNT(student_id) AS student_number
FROM Department
-- 使用 LEFT JOIN 保留没有任何学生记录的专业，COUNT(student_id) 自动计 0
LEFT JOIN Student USING (dept_id)
GROUP BY dept_id
-- 按学生人数降序排列，人数相同时按专业名称字典序升序
ORDER BY 2 DESC, 1;
