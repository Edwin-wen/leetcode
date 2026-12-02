-- ============================================================================
-- 2480. 形成化学键 - 方法一：自连接（笛卡尔积）
-- 【算法思路】
-- 任意一个金属元素（Metal）与任意一个非金属元素（Nonmetal）均可形成化学键，即求两类元素的笛卡尔积。
-- 将 Elements 表自连接为别名 a 和 b，通过 WHERE 条件限定 a.type = 'Metal' 且 b.type = 'Nonmetal'，输出对应的元素符号对即可。
-- 【图示推演】
-- Metal 集合: {Na, Ca, La}
-- Nonmetal 集合: {Cl, O}
-- 自连接笛卡尔积结果:
--   (Na, Cl), (Na, O), (Ca, Cl), (Ca, O), (La, Cl), (La, O)
-- 【复杂度分析】
-- 时间复杂度：O(m * k)，其中 m 为金属元素数量，k 为非金属元素数量。
-- 空间复杂度：O(m * k)，存储返回的元素对结果集。
-- ============================================================================

# Write your MySQL query statement below
SELECT a.symbol AS metal, b.symbol AS nonmetal
FROM
    Elements AS a,
    Elements AS b
-- 通过自连接筛选所有金属与非金属元素的配对组合
WHERE a.type = 'Metal' AND b.type = 'Nonmetal';
