-- ============================================================================
-- 3338. 第二高的薪水 II - 方法一：窗口函数（密集排名）
-- 【算法思路】
-- 题目要求找出每个部门薪水第二高的所有雇员，且并列薪水占用同一名次，因此使用密集排名 DENSE_RANK()。
-- 按部门 dept 分组，按薪水 salary 降序计算密集排名 rk。
-- 筛选出 rk = 2 的记录，最后按 emp_id 升序返回 emp_id 和 dept。
-- 【图示推演】
-- 示例 Sales 部门薪水：90000(id=4), 80000(id=2,3), 70000(id=1)
-- 按 dept 分组、salary 降序做 DENSE_RANK()：
--   90000 -> rk=1；80000 -> rk=2（id=2,3 并列）；70000 -> rk=3
-- 筛选 rk=2 得到 (2, Sales), (3, Sales)，再按 emp_id 升序输出
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，按部门分组排序与最终按 emp_id 排序。
-- 空间复杂度：O(n)，存储分组排名结果。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            emp_id,
            dept,
            -- 按部门分组、薪水降序计算密集排名 rk
            DENSE_RANK() OVER (
                PARTITION BY dept
                ORDER BY salary DESC
            ) rk
        FROM Employees
    )
SELECT emp_id, dept
FROM T
-- 筛选出每个部门薪水第二高的全部雇员
WHERE rk = 2
-- 按 emp_id 升序排序输出
ORDER BY 1;
