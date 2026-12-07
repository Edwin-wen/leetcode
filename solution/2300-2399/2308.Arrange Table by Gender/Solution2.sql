-- ============================================================================
-- 2308. 按性别排列表格 - 方法二：ORDER BY 内联窗口函数
-- 【题目描述】
-- 表: Genders
-- 
-- +-------------+---------+
-- | Column Name | Type |
-- +-------------+---------+
-- | user_id | int |
-- | gender | varchar |
-- +-------------+---------+
-- user_id 是该表的主键(具有唯一值的列)。
-- gender 的值是 'female', 'male','other' 之一。
-- 该表中的每一行都包含用户的 ID 及其性别。
-- 表格中 'female', 'male','other' 数量相等。
-- 
-- 编写一个解决方案以重新排列 Genders 表，使行按顺序在 'female', 'other' 和 'male' 之间交替。同时每种性别按照 user_id 升序进行排序。
-- 
-- 按 上述顺序 返回结果表。
-- 
-- 返回结果格式如以下示例所示。
-- 
-- 示例 1:
-- 
-- 输入:
-- Genders 表:
-- +---------+--------+
-- | user_id | gender |
-- +---------+--------+
-- | 4 | male |
-- | 7 | female |
-- | 2 | other |
-- | 5 | male |
-- | 3 | female |
-- | 8 | male |
-- | 6 | other |
-- | 1 | other |
-- | 9 | female |
-- +---------+--------+
-- 输出:
-- +---------+--------+
-- | user_id | gender |
-- +---------+--------+
-- | 3 | female |
-- | 1 | other |
-- | 4 | male |
-- | 7 | female |
-- | 2 | other |
-- | 5 | male |
-- | 9 | female |
-- | 6 | other |
-- | 8 | male |
-- +---------+--------+
-- 解释:
-- 女性：ID 3、7、9。
-- 其他性别：ID 1、2、6。
-- 男性：ID 4、5、8。
-- 我们在 'female', 'other','male' 之间交替排列表。
-- 注意，每种性别都是按 user_id 升序排序的。
-- 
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
