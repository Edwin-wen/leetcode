-- ============================================================================
-- 196. 删除重复的电子邮箱 - 方法二：ROW_NUMBER 窗口函数
-- 
-- 【算法思路】
-- 对每个邮箱分区，按主键 id 升序生成行号 ROW_NUMBER() OVER (PARTITION BY email ORDER BY id) AS rk。
-- 每个重复邮箱分组中，rk = 1 的记录恰好是 id 最小的那一行；外层找出所有 rk = 1 的 id，删除不在此保留集合中的行即可。
-- 
-- 【图示推演】
-- 窗口排序 (PARTITION BY email ORDER BY id)：
--   (1, john@example.com) -> rk = 1（保留）
--   (3, john@example.com) -> rk = 2（不在 rk=1 集合中，删除）
--   (2, bob@example.com)  -> rk = 1（保留）
-- 
-- 【复杂度分析】
--  - 时间复杂度：O(n log n)，窗口按 email 分区并按 id 排序（n 为表行数）。
--  - 空间复杂度：O(n)，窗口物化派生表所需空间。
-- ============================================================================

# Write your MySQL query statement below
-- 删除所有非各邮箱组内第一条（最小 id）的记录
DELETE FROM Person
WHERE
    id NOT IN (
        SELECT id
        FROM (
            SELECT
                id,
                -- 按 email 分区、id 升序编排唯一行号，rk=1 即最小 id 行
                ROW_NUMBER() OVER (
                    PARTITION BY email
                    ORDER BY id
                ) AS rk
            FROM Person
        ) AS p
        -- 筛选出每个邮箱应被保留的 rk=1 主键集合
        WHERE rk = 1
    );
