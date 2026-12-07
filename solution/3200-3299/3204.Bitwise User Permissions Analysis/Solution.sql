-- ============================================================================
-- 3204. 按位用户权限分析 - 方法一：位运算
-- 
-- 【算法思路】
-- 每个用户的权限由整数的二进制位表示：所有用户共同拥有的权限位对应全部 permissions 的按位与，任一用户拥有的权限位对应全部 permissions 的按位或。
-- 直接使用 MySQL 聚合函数 BIT_AND(permissions) 和 BIT_OR(permissions) 一次扫描即可得到 common_perms 与 any_perms。
-- 
-- 【图示推演】
--   permissions: 5(0101), 12(1100), 7(0111), 3(0011)
--   BIT_AND = 0101 & 1100 & 0111 & 0011 = 0000 (0)
--   BIT_OR  = 0101 | 1100 | 0111 | 0011 = 1111 (15)
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n)，空间复杂度：O(1)，其中 n 为表行数。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    -- 使用 BIT_AND 求所有用户共同权限，BIT_OR 求任一用户拥有的权限
    BIT_AND(permissions) AS common_perms,
    BIT_OR(permissions) AS any_perms
FROM user_permissions;
