-- ============================================================================
-- 3617. 查找具有螺旋学习模式的学生 - 方法一：连续性校验 + 周期匹配
-- 
-- 【算法思路】
-- 按学生分组并将全部学习记录按 (session_date, session_id) 升序排列，首先检查相邻两次学习的日期间隔是否均不超过 2 天，只要出现 > 2 天的断层即整段不合法。
-- 对日期连续的学生，取不同学科数 k 作为周期长度，校验 k >= 3、总记录数 n >= 2k 且 n 能被 k 整除。
-- 最后逐位比对整段学科序列是否严格等于前 k 门课的周期重复，满足则汇总总学习时长并与 students 表关联，按周期长度降序、总学习时长降序输出。
-- 
-- 【图示推演】
-- 某学生按日期排序后的学习记录：[Math, Phys, Chem, Math, Phys, Chem]
-- 相邻日期差均 <= 2 天 -> 通过连续性校验
-- 不同学科数 k = 3 (>=3)，总记录数 n = 6 (>=2k 且 6%3==0)
-- 首轮 [Math, Phys, Chem] 重复 2 次与原序列完全一致 -> 合法螺旋模式
-- 
-- 【复杂度分析】
-- 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为学习记录总数。
-- ============================================================================

# Write your MySQL query statement below
WITH
    ranked_sessions AS (
        SELECT
            ss.student_id,
            ss.session_id,
            ss.session_date,
            ss.subject,
            ss.hours_studied,
            -- 计算同一学生相邻两次学习记录的日期间隔 date_diff
            DATEDIFF(
                ss.session_date,
                LAG(ss.session_date) OVER (
                    PARTITION BY ss.student_id
                    ORDER BY ss.session_date, ss.session_id
                )
            ) AS date_diff,
            ROW_NUMBER() OVER (
                PARTITION BY ss.student_id
                ORDER BY ss.session_date, ss.session_id
            ) AS session_index
        FROM study_sessions ss
    ),
    contiguous_students AS (
        SELECT student_id
        FROM ranked_sessions
        GROUP BY student_id
        HAVING
            -- 筛选全程无超过 2 天断层的连续学习学生
            SUM(
                CASE
                    WHEN date_diff > 2 THEN 1
                    ELSE 0
                END
            ) = 0
    ),
    student_stats AS (
        SELECT
            r.student_id,
            COUNT(*) AS session_count,
            COUNT(DISTINCT r.subject) AS cycle_length,
            SUM(r.hours_studied) AS total_hours
        FROM ranked_sessions r
        JOIN contiguous_students c ON c.student_id = r.student_id
        GROUP BY r.student_id
        HAVING
            -- 校验不同学科数 >= 3 且总记录数至少包含 2 个完整周期
            cycle_length >= 3
            AND session_count >= cycle_length * 2
            AND session_count % cycle_length = 0
    )
SELECT
    s.student_id,
    s.student_name,
    s.major,
    st.cycle_length,
    st.total_hours AS total_study_hours
FROM student_stats st
JOIN students s ON s.student_id = st.student_id
WHERE
    NOT EXISTS (
        SELECT 1
        FROM ranked_sessions cur
        JOIN ranked_sessions cyc
            ON cyc.student_id = cur.student_id
            -- 通过取模映射到首轮对应位置，确认整段学科严格按周期重复
            AND cyc.session_index = (cur.session_index - 1) % st.cycle_length + 1
        WHERE cur.student_id = st.student_id AND NOT (cur.subject <=> cyc.subject)
    )
ORDER BY st.cycle_length DESC, st.total_hours DESC;
