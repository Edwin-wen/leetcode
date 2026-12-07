-- ============================================================================
-- 3278. 寻找数据科学家职位的候选人 II - 方法一：等值连接 + 分组统计 + 窗口函数
-- 【题目描述】
-- 表：Candidates
-- 
-- +--------------+---------+
-- | Column Name | Type |
-- +--------------+---------+
-- | candidate_id | int |
-- | skill | varchar |
-- | proficiency | int |
-- +--------------+---------+
-- 是这张表的主键（有不同值的列）。
-- 每一行包括 candidate_id 和技能，以及熟练程度（1-5）。
-- 
-- 表：Projects
-- 
-- +--------------+---------+
-- | Column Name | Type |
-- +--------------+---------+
-- | project_id | int |
-- | skill | varchar |
-- | importance | int |
-- +--------------+---------+
-- (project_id, skill) 是这张表的主键。
-- 每一行包括 project_id，所需技能，以及项目的重要性（1-5）。
-- 
-- Leetcode 正在为多个数据科学项目招聘人员。编写一个解决方案来根据以下条件为 每一个项目 找到 最佳候选人：
-- 
--  - 候选人必须拥有项目所需的 所有 技能。
-- 
--  - 为每个候选人-项目对计算如下的 分数：
-- 
--  - 从 100 分 开始。
-- 
--  - 对于每一个技能，当 熟练程度 > 重要性 加 10 分。
-- 
--  - 对于每一个技能，当 熟练程度 < 重要性 减 5 分。
-- 
--  - 如果候选人的技能熟练程度 等于 项目的技能重要性，则分数保持不变
-- 
-- 仅包括每个项目的最佳候选人（最高分）。如果 相同，选择有 更小 candidate_id 的候选人。如果一个项目 没有适合的候选人，不要返回 那个项目。
-- 
-- 返回结果表以 project_id 升序排序。
-- 
-- 输出格式如下所示。
-- 
-- 示例：
-- 
-- 输入：
-- 
-- Candidates 表：
-- 
-- +--------------+-----------+-------------+
-- | candidate_id | skill | proficiency |
-- +--------------+-----------+-------------+
-- | 101 | Python | 5 |
-- | 101 | Tableau | 3 |
-- | 101 | PostgreSQL| 4 |
-- | 101 | TensorFlow| 2 |
-- | 102 | Python | 4 |
-- | 102 | Tableau | 5 |
-- | 102 | PostgreSQL| 4 |
-- | 102 | R | 4 |
-- | 103 | Python | 3 |
-- | 103 | Tableau | 5 |
-- | 103 | PostgreSQL| 5 |
-- | 103 | Spark | 4 |
-- +--------------+-----------+-------------+
-- 
-- Projects 表：
-- 
-- +-------------+-----------+------------+
-- | project_id | skill | importance |
-- +-------------+-----------+------------+
-- | 501 | Python | 4 |
-- | 501 | Tableau | 3 |
-- | 501 | PostgreSQL| 5 |
-- | 502 | Python | 3 |
-- | 502 | Tableau | 4 |
-- | 502 | R | 2 |
-- +-------------+-----------+------------+
-- 
-- 输出：
-- 
-- +-------------+--------------+-------+
-- | project_id | candidate_id | score |
-- +-------------+--------------+-------+
-- | 501 | 101 | 105 |
-- | 502 | 102 | 130 |
-- +-------------+--------------+-------+
-- 
-- 解释：
-- 
--  - 对于项目 501, 候选人 101 有最高的 105 分。所有其他的候选人有相同的分数，但候选人 101 有比他们更小的 candidate_id。
-- 
--  - 对于项目 502，候选人 102 有最高的 130 分。
-- 
-- 输出表以 project_id 升序排序。
-- 
-- 【算法思路】
-- 先将 Candidates 与 Projects 按 skill 等值连接，按 (candidate_id, project_id) 分组，同时统计每个候选人在各项目中匹配的技能数 matched_skills 和按规则加减后的总分 score（基准 100 分）。
-- 再统计每个项目所需的总技能数 required_skills，连接筛选出 matched_skills = required_skills 的合格候选人，并用 RANK() 按项目分区、分数降序和 candidate_id 升序排名，最后取 rk = 1。
-- 【图示推演】
-- Candidates JOIN Projects ON skill -> 表 S: (cand, proj, matched_skills, score)
-- Projects GROUP BY project_id      -> 表 T: (proj, required_skills)
-- S JOIN T WHERE matched = required -> 表 P: 按 proj 分区 RANK(score DESC, cand ASC)
-- 最终筛选: WHERE rk = 1 ORDER BY project_id
-- 【复杂度分析】
-- 时间复杂度取决于连接、分组与排序开销，约为 O(N log N)，空间复杂度 O(N)，其中 N 为连接后的记录数。
-- ============================================================================

WITH
    -- CTE S：连接候选人与项目技能，统计匹配技能数与总分
    S AS (
        SELECT
            candidate_id,
            project_id,
            COUNT(*) matched_skills,
            SUM(
                CASE
                    WHEN proficiency > importance THEN 10
                    WHEN proficiency < importance THEN -5
                    ELSE 0
                END
            ) + 100 AS score
        FROM Candidates
        -- 按技能等值连接两表
        JOIN Projects USING (skill)
        GROUP BY 1, 2
    ),
    T AS (
        SELECT project_id, COUNT(1) required_skills
        FROM Projects
        GROUP BY 1
    ),
    P AS (
        -- CTE T：统计每个项目所需的全部技能数量
        SELECT
            project_id,
            candidate_id,
            score,
            RANK() OVER (
                PARTITION BY project_id
                ORDER BY score DESC, candidate_id
            ) rk
        FROM S
        JOIN T USING (project_id)
        -- 仅保留掌握该项目全部所需技能的候选人
        WHERE matched_skills = required_skills
    )
SELECT project_id, candidate_id, score
FROM P
-- 每个项目只取分数最高且编号最小的最佳候选人
WHERE rk = 1
ORDER BY 1;
