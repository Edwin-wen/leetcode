-- ============================================================================
-- 1767. 寻找没有被执行的任务对 - 方法一：递归生成数据表 + 左连接
-- 
-- 【算法思路】
-- Tasks 表仅给出了每个主任务的子任务总数 subtasks_count，而 Executed 表只记录了已执行的子任务。
-- 使用 MySQL 递归公用表表达式（WITH RECURSIVE）从 subtasks_count 递减至 1，展开生成全部理论上的 (task_id, subtask_id) 组合。
-- 将完整组合表 T 左连接 Executed 表，筛选右表匹配为空（IS NULL）的记录即为未执行的任务对。
-- 
-- 【图示推演】
-- 以 Tasks = [(1, 3)], Executed = [(1, 2)] 为例：
--   递归 CTE T 展开生成：(1, 3), (1, 2), (1, 1)
--   T LEFT JOIN Executed：
--     (1, 3) -> NULL  (保留)
--     (1, 2) -> (1, 2) (过滤)
--     (1, 1) -> NULL  (保留)
--   最终输出：(1, 3), (1, 1)
-- 
-- 【复杂度分析】
-- 时间复杂度：O(S)，其中 S 为所有主任务的 subtasks_count 总和。
-- 空间复杂度：O(S)，递归 CTE 临时表需存储全部生成的任务对。
-- ============================================================================

# Write your MySQL query statement below
-- 使用递归 CTE 展开每个主任务从 subtasks_count 到 1 的全部子任务编号
WITH RECURSIVE
    T(task_id, subtask_id) AS (
        SELECT
            task_id,
            subtasks_count
        FROM Tasks
        UNION ALL
        SELECT
            task_id,
            subtask_id - 1
        FROM t
        -- 递归终止条件：递减至 subtask_id = 1 时停止
        WHERE subtask_id > 1
    )
SELECT T.*
FROM T
-- 左连接已执行表，并通过 IS NULL 筛出未执行的任务对
LEFT JOIN Executed USING (task_id, subtask_id)
WHERE Executed.subtask_id IS NULL;
