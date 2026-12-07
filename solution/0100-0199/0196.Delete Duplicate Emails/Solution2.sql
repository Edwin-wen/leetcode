-- ============================================================================
-- 196. 删除重复的电子邮箱 - 方法二：ROW_NUMBER 窗口函数
-- 
-- 【题目描述】
-- 表: Person
-- 
-- +-------------+---------+
-- | Column Name | Type |
-- +-------------+---------+
-- | id | int |
-- | email | varchar |
-- +-------------+---------+
-- id 是该表的主键列(具有唯一值的列)。
-- 该表的每一行包含一封电子邮件。电子邮件将不包含大写字母。
-- 
-- 编写解决方案 删除 所有重复的电子邮件，只保留一个具有最小 id 的唯一电子邮件。
-- 
-- （对于 SQL 用户，请注意你应该编写一个 DELETE 语句而不是 SELECT 语句。）
-- 
-- （对于 Pandas 用户，请注意你应该直接修改 Person 表。）
-- 
-- 运行脚本后，显示的答案是 Person 表。驱动程序将首先编译并运行您的代码片段，然后再显示 Person 表。Person 表的最终顺序 无关紧要 。
-- 
-- 返回结果格式如下示例所示。
-- 
-- 示例 1:
-- 
-- 输入:
-- Person 表:
-- +----+------------------+
-- | id | email |
-- +----+------------------+
-- | 1 | john@example.com |
-- | 2 | bob@example.com |
-- | 3 | john@example.com |
-- +----+------------------+
-- 输出:
-- +----+------------------+
-- | id | email |
-- +----+------------------+
-- | 1 | john@example.com |
-- | 2 | bob@example.com |
-- +----+------------------+
-- 解释: john@example.com重复两次。我们保留最小的Id = 1。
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
