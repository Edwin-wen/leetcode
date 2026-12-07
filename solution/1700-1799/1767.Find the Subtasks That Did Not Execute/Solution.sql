-- ============================================================================
-- 1767. 寻找没有被执行的任务对 - 方法一：递归生成数据表 + 左连接
-- 
-- 【题目描述】
-- 表：Tasks
-- 
-- +----------------+---------+
-- | Column Name | Type |
-- +----------------+---------+
-- | task_id | int |
-- | subtasks_count | int |
-- +----------------+---------+
-- task_id 具有唯一值的列。
-- task_id 表示的为主任务的id,每一个task_id被分为了多个子任务(subtasks)，subtasks_count表示为子任务的个数（n），它的值表示了子任务的索引从1到n。
-- 本表保证2 <=subtasks_count<= 20。
-- 
-- 表： Executed
-- 
-- +---------------+---------+
-- | Column Name | Type |
-- +---------------+---------+
-- | task_id | int |
-- | subtask_id | int |
-- +---------------+---------+
-- (task_id, subtask_id) 是该表中具有唯一值的列的组合。
-- 每一行表示标记为task_id的主任务与标记为subtask_id的子任务被成功执行。
-- 本表 保证 ，对于每一个task_id，subtask_id <= subtasks_count。
-- 
-- 编写解决方案报告没有被执行的（主任务，子任务）对，即没有被执行的（task_id, subtask_id）。
-- 
-- 以 任何顺序 返回即可。
-- 
-- 查询结果格式如下。
-- 
-- 示例 1：
-- 
-- 输入：
-- Tasks 表:
-- +---------+----------------+
-- | task_id | subtasks_count |
-- +---------+----------------+
-- | 1 | 3 |
-- | 2 | 2 |
-- | 3 | 4 |
-- +---------+----------------+
-- Executed 表:
-- +---------+------------+
-- | task_id | subtask_id |
-- +---------+------------+
-- | 1 | 2 |
-- | 3 | 1 |
-- | 3 | 2 |
-- | 3 | 3 |
-- | 3 | 4 |
-- +---------+------------+
-- 输出：
-- +---------+------------+
-- | task_id | subtask_id |
-- +---------+------------+
-- | 1 | 1 |
-- | 1 | 3 |
-- | 2 | 1 |
-- | 2 | 2 |
-- +---------+------------+
-- 解释：
-- Task 1 被分成了 3 subtasks (1, 2, 3)。只有 subtask 2 被成功执行, 所以我们返回 (1, 1) 和 (1, 3) 这两个主任务子任务对。
-- Task 2 被分成了 2 subtasks (1, 2)。没有一个subtask被成功执行, 因此我们返回(2, 1)和(2, 2)。
-- Task 3 被分成了 4 subtasks (1, 2, 3, 4)。所有的subtask都被成功执行，因此对于Task 3,我们不返回任何值。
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
