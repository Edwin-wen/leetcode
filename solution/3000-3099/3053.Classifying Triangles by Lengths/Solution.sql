-- ============================================================================
-- 3053. 根据长度分类三角形 - 方法一：使用 CASE WHEN 语句
-- 
-- 【算法思路】
-- 使用 CASE WHEN 按优先级依次判定每行三边 (A, B, C) 的三角形类型：
-- 1. 先校验三角形不等式，若任意两边之和 <= 第三边，则为 Not A Triangle；
-- 2. 再判断三边全等（A = B AND B = C），则为 Equilateral；
-- 3. 再判断恰有两边相等，利用布尔表达式求和 (A=B)+(B=C)+(A=C)=1，则为 Isosceles；
-- 4. 其余情况三边互异，为 Scalene。
-- 
-- 【图示推演】
--   (13, 14, 30): 13 + 14 <= 30 -> Not A Triangle
--   (20, 20, 20): 满足不等式且三边相等 -> Equilateral
--   (20, 20, 23): 满足不等式且 (A=B)=1 -> Isosceles
--   (20, 21, 22): 满足不等式且三边互异 -> Scalene
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n)，其中 n 为 Triangles 表行数，每行常数次判断。
-- 空间复杂度：O(1)，不需要额外存储空间。
-- ============================================================================

# Write your MySQL query statement below
SELECT CASE
    -- 优先校验三角形不等式，不满足则无法构成三角形
    WHEN A + B <= C OR A + C <= B OR B + C <= A THEN 'Not A Triangle'
    WHEN A = B AND B = c THEN 'Equilateral'
    -- 排除等边后，恰有一对边相等即为等腰三角形
    WHEN (A = B) + (B = C) + (A = C) = 1 THEN 'Isosceles'
    ELSE 'Scalene'
END AS triangle_type
FROM Triangles;
