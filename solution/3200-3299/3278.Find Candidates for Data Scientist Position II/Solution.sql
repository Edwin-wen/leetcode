-- ============================================================================
-- 3278. 寻找数据科学家职位的候选人 II - 方法一：等值连接 + 分组统计 + 窗口函数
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
