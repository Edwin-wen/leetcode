-- ============================================================================
-- 578. 查询回答率最高的问题 - 方法二：窗口函数求回答率
-- 
-- 【算法思路】
-- 使用窗口函数 SUM(...) OVER (PARTITION BY question_id) 分别计算每道题的作答数与展示数，得到每行的回答率 ratio。
-- 随后按 ratio 降序、题号升序排列并取第一条记录即可。
-- 
-- 【图示推演】
--   SurveyLog 窗口分区计算每题 ratio:
--   q=285 -> ratio=1.0,  q=369 -> ratio=0.0
--   外层按 ratio DESC, survey_log ASC 排序取 LIMIT 1 -> 285
-- 
-- 【复杂度分析】
-- 时间复杂度 O(N log N)，空间复杂度 O(N)，其中 N 为 SurveyLog 表记录数。
-- ============================================================================

WITH
    T AS (
        SELECT
            question_id AS survey_log,
            -- 使用开窗函数在各问题分区内计算 answer 与 show 次数之比
            (SUM(action = 'answer') OVER (PARTITION BY question_id)) / (
                SUM(action = 'show') OVER (PARTITION BY question_id)
            ) AS ratio
        FROM SurveyLog
    )
SELECT survey_log
FROM T
-- 依回答率降序、题号升序选出排名首位的 question_id
ORDER BY ratio DESC, 1
LIMIT 1;
