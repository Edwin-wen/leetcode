-- ============================================================================
-- 178. 分数排名 - 方法二：变量
-- 
-- 【算法思路】
-- 针对不支持窗口函数的旧版 MySQL，可按分数降序扫描并借助会话变量手工模拟 DENSE_RANK。
-- 初始化排名变量 @rank := 0 与上一行分数 @latest := NULL；按 Score DESC 逐行求值：
-- 若当前 Score 等于 @latest，则沿用当前 @rank；否则 @rank 自增 1，并随后将 @latest 更新为当前 Score。
-- 
-- 【图示推演】
-- 初始: @rank=0, @latest=NULL
--   行1 (4.00): != NULL -> @rank=1, @latest=4.00 -> rk=1
--   行2 (4.00): == 4.00 -> @rank=1, @latest=4.00 -> rk=1
--   行3 (3.85): != 4.00 -> @rank=2, @latest=3.85 -> rk=2
-- 
-- 【复杂度分析】
-- 时间复杂度：O(n log n)，按 Score 降序排序后单趟遍历赋值。
-- 空间复杂度：O(n)，用于排序临时结果集。
-- ============================================================================

SELECT
    Score,
    CONVERT(rk, SIGNED) `Rank`
FROM
    (
        SELECT
            Score,
            -- 必须先于 @latest 更新前判断：仅当分数变化时排名才加 1
            IF(@latest = Score, @rank, @rank := @rank + 1) rk,
            @latest := Score
        FROM
            Scores,
            (
                SELECT
                    -- 初始化排名计数与上一行分数变量（兼容无窗口函数的 MySQL）
                    @rank := 0,
                    @latest := NULL
            ) tmp
        ORDER BY
            -- 子查询先按 Score 降序排好，再由变量按序逐行结算名次
            Score DESC
    ) s;
