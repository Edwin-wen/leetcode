-- ============================================================================
-- 2346. 以百分比计算排名 - 方法一：窗口函数
-- 
-- 【算法思路】
-- 题目要求在每个院系 department_id 内按成绩 mark 降序计算并列排名（使用 RANK()），再套用公式 (rank - 1) * 100 / (count - 1) 并四舍五入保留两位小数。
-- 当某院系只有 1 名学生时分母 count - 1 为 0，MySQL 除法会返回 NULL，使用 IFNULL(..., 0) 将其转换为 0。
-- 
-- 【图示推演】
-- 院系 2 学生：id=2(650), id=8(650), id=1(920) -> 总人数 count = 3
-- 1. RANK() 按 mark 降序：id=1 -> 1，id=2 -> 2，id=8 -> 2
-- 2. 计算百分比：id=1 -> (1-1)*100/2 = 0.00；id=2,8 -> (2-1)*100/2 = 50.00
-- 3. 若某院系仅 1 人：分母为 0 -> 除法得 NULL -> IFNULL 转为 0
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，窗口函数按 department_id 分区并对 mark 排序。
-- 空间复杂度：O(n)，用于窗口分区与排序缓冲。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    student_id,
    department_id,
    -- 单人院系分母为 0 会产生 NULL，用 IFNULL 兜底为 0
    IFNULL(
        ROUND(
            (
                -- 按院系分区、成绩降序计算并列排名（同分同排名且跳号）
                RANK() OVER (
                    PARTITION BY department_id
                    ORDER BY mark DESC
                ) - 1
            -- 用 COUNT 窗口函数统计所在院系总人数并计算排名百分比
            ) * 100 / (COUNT(1) OVER (PARTITION BY department_id) - 1),
            2
        ),
        0
    ) AS percentage
FROM Students;
