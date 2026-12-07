-- ============================================================================
-- 618. 学生地理信息报告 - 方法一：窗口函数 + GROUP BY
-- 
-- 【题目描述】
-- 表： student
-- 
-- +-------------+---------+
-- | Column Name | Type |
-- +-------------+---------+
-- | name | varchar |
-- | continent | varchar |
-- +-------------+---------+
-- 该表可能包含重复的行。
-- 该表的每一行表示学生的名字和他们来自的大陆。
-- 
-- 一所学校有来自亚洲、欧洲和美洲的学生。
-- 
-- 编写解决方案实现对大洲（continent）列的 透视表 操作，使得每个学生按照姓名的字母顺序依次排列在对应的大洲下面。输出的标题应依次为美洲（America）、亚洲（Asia）和欧洲（Europe）。
-- 
-- 测试用例的生成保证来自美国的学生人数不少于亚洲或欧洲的学生人数。
-- 
-- 返回结果格式如下所示。
-- 
-- 示例 1:
-- 
-- 输入:
-- Student table:
-- +--------+-----------+
-- | name | continent |
-- +--------+-----------+
-- | Jane | America |
-- | Pascal | Europe |
-- | Xi | Asia |
-- | Jack | America |
-- +--------+-----------+
-- 输出:
-- +---------+------+--------+
-- | America | Asia | Europe |
-- +---------+------+--------+
-- | Jack | Xi | Pascal |
-- | Jane | null | null |
-- +---------+------+--------+
-- 
-- 进阶：如果不能确定哪个大洲的学生数最多，你可以写出一个查询去生成上述学生报告吗？
-- 
-- 【算法思路】
-- 透视表需要将三个大洲的学生按姓名升序并排展示在 America、Asia、Europe 三列中，行号对应各洲内的名次。
-- 先利用 ROW_NUMBER() OVER (PARTITION BY continent ORDER BY name) 为每个大洲内的学生按姓名字母序编号 rk，再按 rk 分组并用条件聚合 MAX(IF(continent = ..., name, NULL)) 将不同大洲的同一行号对齐到对应列。
-- 
-- 【图示推演】
-- 按 continent 分区、name 排序赋行号 rk:
--   (Jack, America, rk=1), (Jane, America, rk=2)
--   (Xi,   Asia,    rk=1)
--   (Pascal, Europe, rk=1)
-- GROUP BY rk 条件聚合:
--   rk=1 -> America: Jack, Asia: Xi,   Europe: Pascal
--   rk=2 -> America: Jane, Asia: NULL, Europe: NULL
-- 
-- 【复杂度分析】
-- 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为 Student 表的行数。
-- ============================================================================

# Write your MySQL query statement below
WITH
    T AS (
        SELECT
            *,
            -- 按大洲分区、按姓名字母升序分配行号 rk
            ROW_NUMBER() OVER (
                PARTITION BY continent
                ORDER BY name
            ) AS rk
        FROM Student
    )
SELECT
    -- 使用 MAX(IF(...)) 条件聚合将各洲学生透视到对应列
    MAX(IF(continent = 'America', name, NULL)) AS 'America',
    MAX(IF(continent = 'Asia', name, NULL)) AS 'Asia',
    MAX(IF(continent = 'Europe', name, NULL)) AS 'Europe'
FROM T
-- 按行号 rk 分组对齐三大洲同一排的学生姓名
GROUP BY rk;
