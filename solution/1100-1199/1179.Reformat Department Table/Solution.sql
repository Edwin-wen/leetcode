-- ============================================================================
-- 1179. 重新格式化部门表 - 方法一：GROUP BY + CASE WHEN 行转列
-- 【算法思路】
-- 经典 SQL 行转列问题：原表按 (id, month) 联合主键存储每个部门各月收入，目标是将 12 个月份展开为 12 个独立列。
-- 按 id 分组，对每个月份使用 SUM(CASE month WHEN 'Mon' THEN revenue END) 提取该月收入；由于每个部门每月至多一行，SUM 即为该月收入，缺失月份自动返回 NULL。
-- 【图示推演】
-- Department 表按 id = 1 分组：
--   行数据: (1, 8000, Jan), (1, 7000, Feb), (1, 6000, Mar)
--   行转列后: id=1 | Jan=8000 | Feb=7000 | Mar=6000 | Apr=NULL | ... | Dec=NULL。
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，按部门分组聚合；空间复杂度：O(n)。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    id,
    -- 通过条件聚合提取一月收入，缺失时返回 NULL
    SUM(
        CASE month
            WHEN 'Jan' THEN revenue
        END
    ) AS Jan_Revenue,
    SUM(
        CASE month
            WHEN 'Feb' THEN revenue
        END
    ) AS Feb_Revenue,
    SUM(
        CASE month
            WHEN 'Mar' THEN revenue
        END
    ) AS Mar_Revenue,
    SUM(
        CASE month
            WHEN 'Apr' THEN revenue
        END
    ) AS Apr_Revenue,
    SUM(
        CASE month
            WHEN 'May' THEN revenue
        END
    ) AS May_Revenue,
    SUM(
        CASE month
            WHEN 'Jun' THEN revenue
        END
    ) AS Jun_Revenue,
    SUM(
        CASE month
            WHEN 'Jul' THEN revenue
        END
    ) AS Jul_Revenue,
    SUM(
        CASE month
            WHEN 'Aug' THEN revenue
        END
    ) AS Aug_Revenue,
    SUM(
        CASE month
            WHEN 'Sep' THEN revenue
        END
    ) AS Sep_Revenue,
    SUM(
        CASE month
            WHEN 'Oct' THEN revenue
        END
    ) AS Oct_Revenue,
    SUM(
        CASE month
            WHEN 'Nov' THEN revenue
        END
    ) AS Nov_Revenue,
    -- 通过条件聚合提取十二月收入
    SUM(
        CASE month
            WHEN 'Dec' THEN revenue
        END
    ) AS Dec_Revenue
FROM Department
-- 按部门 id 分组完成行转列
GROUP BY 1;
