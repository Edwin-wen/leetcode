-- ============================================================================
-- 2388. 将表中的空值更改为前一个值 - 方法一：临时变量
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
