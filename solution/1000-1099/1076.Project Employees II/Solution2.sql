-- ============================================================================
-- 1076. 项目员工II - 方法二：分组聚合 + 窗口函数 RANK()
-- 【算法思路】
-- 在 CTE 中按 project_id 分组后，使用窗口函数 RANK() OVER (ORDER BY COUNT(employee_id) DESC) 按员工数降序排名。
-- 员工数并列最多的项目都会获得排名 rk = 1，外层查询直接过滤 WHERE rk = 1 即可。
-- 【图示推演】
-- CTE 分组并按人数降序 RANK()：
--   project_id=1 (3人) -> rk=1
--   project_id=3 (3人) -> rk=1
--   project_id=2 (2人) -> rk=3
-- 外层 WHERE rk = 1 -> 输出 project_id = 1, 3
-- 【复杂度分析】
-- 时间复杂度：O(n + k log k)，分组计数后对 k 个项目按人数排序；空间复杂度：O(k)。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            project_id,
            -- 按项目员工数降序计算并列排名，最多人数的项目排名为 1
            RANK() OVER (ORDER BY COUNT(employee_id) DESC) AS rk
        FROM Project
        GROUP BY 1
    )
SELECT project_id
FROM T
-- 仅保留排名为 1 的所有项目
WHERE rk = 1;
