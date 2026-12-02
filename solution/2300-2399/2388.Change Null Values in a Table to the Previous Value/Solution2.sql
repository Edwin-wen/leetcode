-- ============================================================================
-- 2388. 将表中的空值更改为前一个值 - 方法二：窗口函数
-- 【算法思路】
-- 先用 ROW_NUMBER() OVER () 为输入行分配固定行号 rk，保持原始顺序。
-- 再用 SUM(CASE WHEN drink IS NULL THEN 0 ELSE 1 END) OVER (ORDER BY rk) 计算分组编号 gid，每个非空行开启一个新分组；最后在每个 gid 分组内用 MAX(drink) 取该组唯一的非空值。
-- 【图示推演】
-- 行号 rk 与分组编号 gid 示例：
--   rk=1, drink=「Rum and Coke」 -> 非空(+1), gid=1 -> MAX=「Rum and Coke」
--   rk=2, drink=NULL             -> 空(+0),   gid=1 -> MAX=「Rum and Coke」
--   rk=3, drink=NULL             -> 空(+0),   gid=1 -> MAX=「Rum and Coke」
--   rk=4, drink=「St Germain」   -> 非空(+1), gid=2 -> MAX=「St Germain」
-- 【复杂度分析】
-- 时间复杂度：O(n log n) 或 O(n)，取决于窗口函数的排序/分区执行计划。
-- 空间复杂度：O(n)，用于存储 CTE 中间结果与窗口状态。
-- ============================================================================

# Write your MySQL query statement below
WITH
    S AS (
        -- 为每一行生成保持原表顺序的行号 rk
        SELECT *, ROW_NUMBER() OVER () AS rk
        FROM CoffeeShop
    ),
    T AS (
        SELECT
            *,
            -- 遇到非空值累加 1，生成分段编号 gid
            SUM(
                CASE
                    WHEN drink IS NULL THEN 0
                    ELSE 1
                END
            ) OVER (ORDER BY rk) AS gid
        FROM S
    )
SELECT
    id,
    -- 在每个 gid 分组内取唯一的非空饮品值
    MAX(drink) OVER (
        PARTITION BY gid
        ORDER BY rk
    ) AS drink
FROM T;
