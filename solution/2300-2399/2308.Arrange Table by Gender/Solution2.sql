-- ============================================================================
-- 2308. 按性别排列表格 - 方法二：ORDER BY 内联窗口函数
-- 【算法思路】
-- 无需借助 CTE 与显式 CASE 映射，直接在 ORDER BY 子句中使用 RANK() 窗口函数按性别分区并对 user_id 排序作为第一排序键。
-- 以第 2 列（gender）作为第二排序键；注意本解法按 gender 字典序排列，利用 ORDER BY 内联窗口函数精简查询结构。
-- 【图示推演】
-- 按 gender 分区对 user_id 编号:
--   rk=1: (3,female), (4,male), (1,other)
--   rk=2: (7,female), (5,male), (2,other)
--   rk=3: (9,female), (8,male), (6,other)
-- ORDER BY 窗口排名, 第2列 -> 先按组内名次交替，再按第二键排序
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，窗口函数排序与最终排序均为 O(n log n)。
-- 空间复杂度：O(n)，窗口计算与排序所需的临时空间。
-- ============================================================================

SELECT
    user_id,
    gender
FROM Genders
ORDER BY
    (
        -- 直接在 ORDER BY 中按性别分区对 user_id 求组内排名
        RANK() OVER (
            PARTITION BY gender
            ORDER BY user_id
        )
    ),
    -- 以 SELECT 的第 2 列 gender 作为次级排序键
    2;
