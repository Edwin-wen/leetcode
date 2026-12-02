-- ============================================================================
-- 626. 换座位 - 方法四：窗口函数判定末行
-- 
-- 【算法思路】
-- 思路与方法二相同，但将子查询获取最大 id 改为单次窗口函数扫描：
-- 偶数 id 减 1；奇数 id 通过比较 ROW_NUMBER() OVER (ORDER BY id) 与 COUNT(id) OVER () 判断是否为最后一行，非末行加 1，末行保持不变，再按新 id 排序。
-- 
-- 【图示推演】
-- COUNT(id) OVER () = 5:
--   id=1 (偶数否, rn=1 != 5) -> id=2
--   id=2 (偶数)             -> id=1
--   id=5 (偶数否, rn=5 == 5) -> id=5
-- 
-- 【复杂度分析】
-- 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为 Seat 表行数。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    CASE
        -- 偶数座位号直接减 1 向前交换
        WHEN id & 1 = 0 THEN id - 1
        -- 利用窗口行号与总行数比较判断是否为末位奇数，非末位则加 1
        WHEN ROW_NUMBER() OVER (ORDER BY id) != COUNT(id) OVER () THEN id + 1
        ELSE id
    END AS id,
    student
FROM Seat
-- 按重算后的座位号升序排序
ORDER BY 1;
