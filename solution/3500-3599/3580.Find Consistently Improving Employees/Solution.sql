-- ============================================================================
-- 3580. 寻找持续进步的员工 - 方法一：窗口函数与聚合筛选
-- 
-- 【算法思路】
-- 按员工分组并按评估日期降序编号 rn，同时用移位函数取上一次（更新日期）的评分，计算相邻两次评分差 delta = 后次评分 - 前次评分。
-- 只保留 rn 在 [2, 3] 的两行记录，按员工聚合：若记录数恰好为 2（说明至少有 3 次评估）且最小差值 min(delta) > 0（说明严格递增），则总进步分数为 sum(delta)。
-- 最后关联员工表获取姓名，按进步分数降序、姓名升序排列输出。
-- 
-- 【图示推演】
-- 某员工按日期倒序的评估评分：[5, 4, 2, 3]
-- rn=1: rating=5, lag=NULL, delta=NULL
-- rn=2: rating=4, lag=5,    delta=+1
-- rn=3: rating=2, lag=4,    delta=+2
-- 筛选 rn in {2,3}: count=2, min(delta)=1 > 0, improvement_score = 1 + 2 = 3
-- 
-- 【复杂度分析】
-- 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为绩效评估记录数。
-- ============================================================================

WITH
    recent AS (
        SELECT
            employee_id,
            review_date,
            -- 按员工分组、日期降序编号，标记最近评估次序
            ROW_NUMBER() OVER (
                PARTITION BY employee_id
                ORDER BY review_date DESC
            ) AS rn,
            (
                -- 用 LAG 获取更近一次的评分并作差，得到每次评估的进步值 delta
                LAG(rating) OVER (
                    PARTITION BY employee_id
                    ORDER BY review_date DESC
                ) - rating
            ) AS delta
        FROM performance_reviews
    )
SELECT
    employee_id,
    name,
    SUM(delta) AS improvement_score
FROM recent
JOIN employees USING (employee_id)
-- 仅取第 2、3 行（最近三次评估间的两次差值）
WHERE rn > 1 AND rn <= 3
GROUP BY 1
-- 要求恰好有 2 次差值且最小差值大于 0，保证严格递增
HAVING COUNT(*) = 2 AND MIN(delta) > 0
ORDER BY 3 DESC, 2;
