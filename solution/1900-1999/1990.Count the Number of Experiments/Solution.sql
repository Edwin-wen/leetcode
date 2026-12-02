-- ============================================================================
-- 1990. 统计实验的数量 - 方法一：笛卡尔积构造全组合 + 左连接计数
-- 
-- 【算法思路】
-- 1. 题目要求输出 3 个平台与 3 种实验的全部 9 种组合，即使某组合在 Experiments 表中无记录也要输出 0。
-- 2. 先用 CTE 分别构造平台表 P 与实验名表 Exp，通过笛卡尔积生成包含全部 9 种组合的模板表 T。
-- 3. 将 T 左连接 Experiments 表，按 (platform, experiment_name) 分组并统计非空 experiment_id 的个数。
-- 
-- 【图示推演】
-- P(3行) x Exp(3行) => T(9行全组合)
--   T LEFT JOIN Experiments USING (platform, experiment_name)
--   GROUP BY platform, experiment_name -> COUNT(experiment_id) 自动将无匹配行计为 0
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n)，其中 n 为 Experiments 表行数，全组合模板固定为 9 行。
-- 空间复杂度：O(1)，分组结果固定最多 9 行。
-- ============================================================================

# Write your MySQL query statement below
WITH
    -- 构造全部 3 种平台的临时表
    P AS (
        SELECT 'Android' AS platform
        UNION
        SELECT 'IOS'
        UNION
        SELECT 'Web'
    ),
    -- 构造全部 3 种实验名称的临时表
    Exp AS (
        SELECT 'Reading' AS experiment_name
        UNION
        SELECT 'Sports'
        UNION
        SELECT 'Programming'
    ),
    T AS (
        -- 笛卡尔积生成全部 9 种 (平台, 实验名) 组合
        SELECT *
        FROM
            P,
            Exp
    )
SELECT platform, experiment_name, COUNT(experiment_id) AS num_experiments
FROM T AS t
-- 左连接实验表并统计每组非空实验编号数量
LEFT JOIN Experiments USING (platform, experiment_name)
GROUP BY 1, 2;
