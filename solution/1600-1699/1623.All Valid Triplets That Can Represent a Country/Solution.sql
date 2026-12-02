-- ============================================================================
-- 1623. 三人国家代表队 - 方法一：三表笛卡尔积 + 条件过滤
-- 【算法思路】
-- 需要从 SchoolA、SchoolB、SchoolC 三张表中各选一名学生组成三人代表队，且三人的 student_id 互不相同、student_name 也互不相同。
-- 直接对三张表做笛卡尔积连接，在 WHERE 子句中对三对姓名和三对学号分别添加不等约束即可筛选出所有合法组合。
-- 【图示推演】
-- 以 A=[(1,Alice)], B=[(2,Bob),(1,Tom)], C=[(3,Alice),(4,Jack)] 为例：
-- 笛卡尔积共 1 x 2 x 2 = 4 条候选三人组
-- 排除 (1,Alice)-(1,Tom)（id 相同）及 (1,Alice)-(3,Alice)（name 相同）
-- 仅剩合法组合：(Alice, Bob, Jack)
-- 【复杂度分析】
-- 时间复杂度：O(|A| * |B| * |C|)，三表笛卡尔积逐条校验不等条件。
-- 空间复杂度：O(1)，不额外创建临时表（不计输出结果集）。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    a.student_name AS member_A,
    b.student_name AS member_B,
    c.student_name AS member_C
-- 对三所学校的学生表执行笛卡尔积连接
FROM
    SchoolA AS a,
    SchoolB AS b,
    SchoolC AS c
WHERE
    -- 确保三名代表队成员的姓名两两互不相同
    a.student_name != b.student_name
    AND a.student_name != c.student_name
    AND b.student_name != c.student_name
    -- 确保三名代表队成员的学号两两互不相同
    AND a.student_id != b.student_id
    AND a.student_id != c.student_id
    AND b.student_id != c.student_id;
