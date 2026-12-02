-- ============================================================================
-- 618. 学生地理信息报告 - 方法一：窗口函数 + GROUP BY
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
