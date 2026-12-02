-- ============================================================================
-- 1412. 查找成绩处于中游的学生 - 方法一：使用 RANK() 窗口函数 + 分组聚合
-- 【算法思路】
-- 使用 CTE 与 RANK() 窗口函数，按 exam_id 分区分别计算每位学生在每场考试中的升序排名 rk1（最低分为 1）和降序排名 rk2（最高分为 1）。
-- 将结果与 Student 表内连接（自动过滤从未参加考试的学生），按 student_id 分组后用 HAVING SUM(rk1 = 1) = 0 AND SUM(rk2 = 1) = 0 筛选出所有场次均未拿过最高分或最低分的学生。
-- 【图示推演】
-- Exam 按 exam_id 分区求 rk1(升序), rk2(降序)：
-- 学生 1：在某场拿过最低分 (rk1=1) -> SUM(rk1=1) > 0 -> 排除
-- 学生 2：所有场次均 rk1>1 且 rk2>1 -> 保留
-- 学生 5：无考试记录，内连接自动排除 -> 最终按 student_id 升序输出
-- 【复杂度分析】
-- 时间复杂度：O(M log M + N)，窗口排序与连接分组；空间复杂度：O(M + N)。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            student_id,
            -- 计算每场考试的升序排名 rk1（最低分为 1）
            RANK() OVER (
                PARTITION BY exam_id
                ORDER BY score
            ) AS rk1,
            -- 计算每场考试的降序排名 rk2（最高分为 1）
            RANK() OVER (
                PARTITION BY exam_id
                ORDER BY score DESC
            ) AS rk2
        FROM Exam
    )
SELECT student_id, student_name
FROM T
JOIN Student USING (student_id)
GROUP BY 1
-- 筛选从未拿过最低分也从未拿过最高分的学生
HAVING SUM(rk1 = 1) = 0 AND SUM(rk2 = 1) = 0
ORDER BY 1;
