-- ============================================================================
-- 1440. 计算布尔表达式的值 - 方法一：两次等值连接 + CASE 表达式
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
