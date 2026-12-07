-- ============================================================================
-- 578. 查询回答率最高的问题 - 方法二：窗口函数求回答率
-- 
-- 【题目描述】
-- SurveyLog 表：
-- 
-- +-------------+------+
-- | Column Name | Type |
-- +-------------+------+
-- | id | int |
-- | action | ENUM |
-- | question_id | int |
-- | answer_id | int |
-- | q_num | int |
-- | timestamp | int |
-- +-------------+------+
-- 这张表可能包含重复项。
-- action 是一个 ENUM(category) 数据，可以是 "show"、"answer" 或者 "skip" 。
-- 这张表的每一行表示：ID = id 的用户对 question_id 的问题在 timestamp 时间进行了 action 操作。
-- 如果用户对应的操作是 "answer" ，answer_id 将会是对应答案的 id ，否则，值为 null 。
-- q_num 是该问题在当前会话中的数字顺序。
-- 
-- 回答率 是指：同一问题编号中回答次数占显示次数的比率。
-- 
-- 编写一个解决方案以报告 回答率 最高的问题。如果有多个问题具有相同的最大 回答率 ，返回 question_id 最小的那个。
-- 
-- 查询结果如下例所示。
-- 
-- 示例 1：
-- 
-- 输入：
-- SurveyLog table:
-- +----+--------+-------------+-----------+-------+-----------+
-- | id | action | question_id | answer_id | q_num | timestamp |
-- +----+--------+-------------+-----------+-------+-----------+
-- | 5 | show | 285 | null | 1 | 123 |
-- | 5 | answer | 285 | 124124 | 1 | 124 |
-- | 5 | show | 369 | null | 2 | 125 |
-- | 5 | skip | 369 | null | 2 | 126 |
-- +----+--------+-------------+-----------+-------+-----------+
-- 输出：
-- +------------+
-- | survey_log |
-- +------------+
-- | 285 |
-- +------------+
-- 解释：
-- 问题 285 显示 1 次、回答 1 次。回答率为 1.0 。
-- 问题 369 显示 1 次、回答 0 次。回答率为 0.0 。
-- 问题 285 回答率最高。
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
