-- ============================================================================
-- 578. 查询回答率最高的问题 - 方法一：分组统计排序
-- 
-- 【算法思路】
-- 回答率定义为同一问题中 action = 'answer' 的次数与 action = 'show' 的次数之比。
-- 按 question_id 分组后直接在 ORDER BY 中按回答率降序、题号升序排序，再用 LIMIT 1 取出最优问题。
-- 
-- 【图示推演】
--   按 question_id 分组统计:
--   q=285: show=1, answer=1 -> ratio = 1/1 = 1.0
--   q=369: show=1, answer=0 -> ratio = 0/1 = 0.0
--   降序取 LIMIT 1 -> 输出 survey_log = 285
-- 
-- 【复杂度分析】
-- 时间复杂度 O(N log N)，空间复杂度 O(Q)，其中 N 为日志行数，Q 为不同问题数。
-- ============================================================================

# Write your MySQL query statement below
SELECT question_id AS survey_log
FROM SurveyLog
-- 按 question_id 分组汇总每道题的曝光与作答日志
GROUP BY 1
-- 按回答率降序排列，平局时按 question_id 升序并取第一条
ORDER BY SUM(action = 'answer') / SUM(action = 'show') DESC, 1
LIMIT 1;
