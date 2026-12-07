-- ============================================================================
-- 2388. 将表中的空值更改为前一个值 - 方法一：临时变量
-- 【题目描述】
-- 表: CoffeeShop
-- 
-- +-------------+---------+
-- | Column Name | Type |
-- +-------------+---------+
-- | id | int |
-- | drink | varchar |
-- +-------------+---------+
-- id 是该表的主键（具有唯一值的列）。
-- 该表中的每一行都显示了订单 id 和所点饮料的名称。一些饮料行为 null。
-- 
-- 编写一个解决方案将 drink 的 null 值替换为前面最近一行不为 null 的 drink。保证表第一行的 drink 不为 null。
-- 
-- 返回 与输入顺序相同的 结果表。
-- 
-- 查询结果格式示例如下。
-- 
-- 示例 1:
-- 
-- 输入:
-- CoffeeShop 表:
-- +----+-------------------+
-- | id | drink |
-- +----+-------------------+
-- | 9 | Rum and Coke |
-- | 6 | null |
-- | 7 | null |
-- | 3 | St Germain Spritz |
-- | 1 | Orange Margarita |
-- | 2 | null |
-- +----+-------------------+
-- 输出:
-- +----+-------------------+
-- | id | drink |
-- +----+-------------------+
-- | 9 | Rum and Coke |
-- | 6 | Rum and Coke |
-- | 7 | Rum and Coke |
-- | 3 | St Germain Spritz |
-- | 1 | Orange Margarita |
-- | 2 | Orange Margarita |
-- +----+-------------------+
-- 解释:
-- 对于 ID 6，之前不为空的值来自 ID 9。我们将 null 替换为 "Rum and Coke"。
-- 对于 ID 7，之前不为空的值来自 ID 9。我们将 null 替换为 "Rum and Coke"。
-- 对于 ID 2，之前不为空的值来自 ID 1。我们将 null 替换为 "Orange Margarita"。
-- 请注意，输出中的行与输入中的行相同。
-- 
-- 【算法思路】
-- 利用 MySQL 用户会话变量 @cur 在顺序扫描表时记录最近一次出现的非空 drink 值。
-- 当当前行的 drink 非空时，将 @cur 更新为当前 drink 并返回；当 drink 为 NULL 时直接返回 @cur。
-- 【图示推演】
-- 扫描顺序与 @cur 变化：
--   id=9, drink=「Rum and Coke」 -> @cur 更新为 「Rum and Coke」
--   id=6, drink=NULL             -> 返回 @cur = 「Rum and Coke」
--   id=7, drink=NULL             -> 返回 @cur = 「Rum and Coke」
--   id=3, drink=「St Germain」   -> @cur 更新为 「St Germain」
-- 【复杂度分析】
-- 时间复杂度：O(n)，顺序扫描全表一次。
-- 空间复杂度：O(1)，仅使用单个会话变量 @cur。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    id,
    CASE
        -- 非空时更新会话变量 @cur 为当前饮品
        WHEN drink IS NOT NULL THEN @cur := drink
        -- 为空时沿用最近一次记录的 @cur
        ELSE @cur
    END AS drink
FROM CoffeeShop;
