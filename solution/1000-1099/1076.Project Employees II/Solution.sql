-- ============================================================================
-- 1076. 项目员工II - 方法一：分组聚合 + ALL 子查询
-- 【算法思路】
-- 按 project_id 分组统计每个项目的员工数 COUNT(1)。
-- 由于员工数最多的项目可能存在并列，使用 HAVING COUNT(1) >= ALL (各项目人数子查询) 筛出所有人数达到最大值的项目。
-- 【图示推演】
-- Project 分组统计：
--   project_id=1 -> 3人, project_id=2 -> 2人, project_id=3 -> 3人
-- 子查询返回人数集合 {3, 2, 3}
-- 外层 HAVING COUNT(1) >= ALL {3, 2, 3} -> 保留 project_id = 1 和 3
-- 【复杂度分析】
-- 时间复杂度：O(n)，对 Project 表分组计数并比较；空间复杂度：O(k)，k 为不同项目数。
-- ============================================================================

# Write your MySQL query statement below
SELECT project_id
FROM Project
-- 按 project_id 分组统计每个项目的员工人数
GROUP BY 1
HAVING
    -- 筛选人数大于等于所有项目人数的分组，保留并列最大值
    COUNT(1) >= ALL (
        SELECT COUNT(1)
        FROM Project
        GROUP BY project_id
    );
