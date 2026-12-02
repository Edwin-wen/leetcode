-- ============================================================================
-- 1225. 报告系统状态的连续日期 - 方法一：UNION ALL + 窗口函数连续区间分组
-- 【算法思路】
-- 1. 筛选 Failed 与 Succeeded 表中 2019 年的记录，附加状态标签 'failed'/'succeeded' 后用 UNION ALL 合并为统一事件流 T。
-- 2. 按状态分区、日期排序计算 RANK()，同一连续区间内的日期减去其组内排名得到相同的基准日期 pt；按 (st, pt) 分组取 MIN(dt) 与 MAX(dt) 即为每段连续状态的起止日期。
-- 【图示推演】
-- 2019-01-01(S, rk=1) -> SUBDATE=2018-12-31
-- 2019-01-02(S, rk=2) -> SUBDATE=2018-12-31 (同组 -> 合并为 [01-01, 01-02])
-- 2019-01-04(F, rk=1) -> SUBDATE=2019-01-03 (独立组 -> [01-04, 01-04])
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，窗口排序与最终排序主导；空间复杂度：O(n)。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT fail_date AS dt, 'failed' AS st
        FROM Failed
        WHERE YEAR(fail_date) = 2019
        -- 合并 2019 年的失败与成功日期为带状态标签的事件表
        UNION ALL
        SELECT success_date AS dt, 'succeeded' AS st
        FROM Succeeded
        WHERE YEAR(success_date) = 2019
    )
SELECT
    st AS period_state,
    MIN(dt) AS start_date,
    MAX(dt) AS end_date
FROM (
    SELECT
        *,
        -- 日期减去同状态组内排名，连续日期会映射到同一基准值 pt
        SUBDATE(
            dt,
            RANK() OVER (
                PARTITION BY st
                ORDER BY dt
            )
        ) AS pt
    FROM T
) AS t
-- 按状态与连续组标识 pt 聚合起止日期并按开始日期排序
GROUP BY 1, pt
ORDER BY 2;
