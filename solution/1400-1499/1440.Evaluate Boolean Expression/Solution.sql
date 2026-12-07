-- ============================================================================
-- 1440. 计算布尔表达式的值 - 方法一：两次等值连接 + CASE 表达式
-- 【题目描述】
-- 表 Variables:
-- 
-- +---------------+---------+
-- | Column Name | Type |
-- +---------------+---------+
-- | name | varchar |
-- | value | int |
-- +---------------+---------+
-- 在 SQL 中，name 是该表主键.
-- 该表包含了存储的变量及其对应的值.
-- 
-- 表 Expressions:
-- 
-- +---------------+---------+
-- | Column Name | Type |
-- +---------------+---------+
-- | left_operand | varchar |
-- | operator | enum |
-- | right_operand | varchar |
-- +---------------+---------+
-- 在 SQL 中，(left_operand, operator, right_operand) 是该表主键.
-- 该表包含了需要计算的布尔表达式.
-- operator 是枚举类型, 取值于('<', '>', '=')
-- left_operand 和 right_operand 的值保证存在于 Variables 表单中.
-- 
-- 计算表 Expressions 中的布尔表达式。
-- 
-- 返回的结果表 无顺序要求 。
-- 
-- 结果格式如下例所示。
-- 
-- 示例 1：
-- 
-- 输入：
-- Variables 表:
-- +------+-------+
-- | name | value |
-- +------+-------+
-- | x | 66 |
-- | y | 77 |
-- +------+-------+
-- 
-- Expressions 表:
-- +--------------+----------+---------------+
-- | left_operand | operator | right_operand |
-- +--------------+----------+---------------+
-- | x | > | y |
-- | x | < | y |
-- | x | = | y |
-- | y | > | x |
-- | y | < | x |
-- | x | = | x |
-- +--------------+----------+---------------+
-- 
-- 输出:
-- +--------------+----------+---------------+-------+
-- | left_operand | operator | right_operand | value |
-- +--------------+----------+---------------+-------+
-- | x | > | y | false |
-- | x | < | y | true |
-- | x | = | y | false |
-- | y | > | x | true |
-- | y | < | x | false |
-- | x | = | x | true |
-- +--------------+----------+---------------+-------+
-- 解释：
-- 如上所示, 你需要通过使用 Variables 表来找到 Expressions 表中的每一个布尔表达式的值.
-- 
-- 【算法思路】
-- Expressions 表仅保存左右操作数的变量名，需要分别与 Variables 表做两次 INNER JOIN 获取左值 v1.value 与右值 v2.value。
-- 使用 CASE WHEN 按 operator 的三种取值 '='、'>'、'<' 分别比较 v1.value 与 v2.value，成立输出 'true'，否则输出 'false'。
-- 【图示推演】
-- Variables: x=66, y=77
-- Expressions: (x, '>', y) -> 连接得 v1.value=66, v2.value=77 -> 66 > 77 不成立 -> 'false'
-- Expressions: (x, '<', y) -> 连接得 v1.value=66, v2.value=77 -> 66 < 77 成立   -> 'true'
-- 【复杂度分析】
-- 时间复杂度 O(E + V)（哈希连接或主键索引查找下），空间复杂度 O(V)，其中 E、V 分别为两表行数。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    left_operand,
    operator,
    right_operand,
    CASE
        WHEN
            (
                -- 根据运算符 '=', '>', '<' 分别比较左右操作数的实际数值
                (operator = '=' AND v1.value = v2.value)
                OR (operator = '>' AND v1.value > v2.value)
                OR (operator = '<' AND v1.value < v2.value)
            )
        THEN
            'true'
        ELSE 'false'
    END AS value
FROM Expressions AS e
-- 将左操作数变量名连接到 Variables 表获取左值 v1.value
JOIN Variables AS v1 ON e.left_operand = v1.name
-- 将右操作数变量名连接到 Variables 表获取右值 v2.value
JOIN Variables AS v2 ON e.right_operand = v2.name;
