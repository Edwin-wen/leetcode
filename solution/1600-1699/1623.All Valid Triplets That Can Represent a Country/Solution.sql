-- ============================================================================
-- 1623. 三人国家代表队 - 方法一：三表笛卡尔积 + 条件过滤
-- 【题目描述】
-- 表: SchoolA
-- 
-- +---------------+---------+
-- | Column Name | Type |
-- +---------------+---------+
-- | student_id | int |
-- | student_name | varchar |
-- +---------------+---------+
-- student_id 是该表具有唯一值的列
-- 表中的每一行包含了学校 A 中每一个学生的名字和 ID
-- 所有 student_name 在表中都是独一无二的
-- 
-- 表: SchoolB
-- 
-- +---------------+---------+
-- | Column Name | Type |
-- +---------------+---------+
-- | student_id | int |
-- | student_name | varchar |
-- +---------------+---------+
-- student_id 是该表具有唯一值的列
-- 表中的每一行包含了学校 B 中每一个学生的名字和 ID
-- 所有 student_name 在表中都是独一无二的
-- 
-- 表: SchoolC
-- 
-- +---------------+---------+
-- | Column Name | Type |
-- +---------------+---------+
-- | student_id | int |
-- | student_name | varchar |
-- +---------------+---------+
-- student_id 是该表具有唯一值的列
-- 表中的每一行包含了学校 C 中每一个学生的名字和 ID
-- 所有 student_name 在表中都是独一无二的
-- 
-- 有一个国家只有三所学校，这个国家的每一个学生只会注册 一所学校。
-- 
-- 这个国家正在参加一个竞赛，他们希望从这三所学校中各选出一个学生来组建一支三人的代表队。例如：
-- 
--  - member_A 是从 SchoolA 中选出的
-- 
--  - member_B 是从 SchoolB 中选出的
-- 
--  - member_C 是从 SchoolC 中选出的
-- 
--  - 被选中的学生具有不同的名字和 ID（没有任何两个学生拥有相同的名字、没有任何两个学生拥有相同的 ID）
-- 
-- 使用上述条件，编写一个解决方案来找到所有可能的三人国家代表队组合。
-- 
-- 返回结果 无顺序要求。
-- 
-- 结果格式如下示例所示。
-- 
-- 示例 1:
-- 
-- 输入：
-- SchoolA table:
-- +------------+--------------+
-- | student_id | student_name |
-- +------------+--------------+
-- | 1 | Alice |
-- | 2 | Bob |
-- +------------+--------------+
-- SchoolB table:
-- +------------+--------------+
-- | student_id | student_name |
-- +------------+--------------+
-- | 3 | Tom |
-- +------------+--------------+
-- SchoolC table:
-- +------------+--------------+
-- | student_id | student_name |
-- +------------+--------------+
-- | 3 | Tom |
-- | 2 | Jerry |
-- | 10 | Alice |
-- +------------+--------------+
-- 输出：
-- +----------+----------+----------+
-- | member_A | member_B | member_C |
-- +----------+----------+----------+
-- | Alice | Tom | Jerry |
-- | Bob | Tom | Alice |
-- +----------+----------+----------+
-- 解释：
-- 让我们看看有哪些可能的组合：
--  - (Alice, Tom, Tom) --> 不适用，因为member_B（Tom）和member_C（Tom）有相同的名字和ID
--  - (Alice, Tom, Jerry) --> 可能的组合
--  - (Alice, Tom, Alice) --> 不适用，因为member_A和member_C有相同的名字
--  - (Bob, Tom, Tom) --> 不适用，因为member_B和member_C有相同的名字和ID
--  - (Bob, Tom, Jerry) --> 不适用，因为member_A和member_C有相同的ID
--  - (Bob, Tom, Alice) --> 可能的组合.
-- 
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
