-- ============================================================================
-- 3475. DNA 模式识别 - 方法一：模糊匹配 + 正则表达式
-- 【算法思路】
-- 题目要求对每条 DNA 序列分别判断 4 种模式，并输出 0/1 标志列，最后按 sample_id 升序排列。
-- 使用前缀匹配（LIKE 「ATG%」 / startswith）判断起始密码子 ATG，使用正则后缀匹配（REGEXP 「TAA$|TAG$|TGA$」 / endswith）判断终止密码子。
-- 使用子串包含（LIKE 「%ATAT%」 / contains）判断基序 ATAT，使用正则 「GGG+」 判断是否包含至少 3 个连续的 G。
-- 【图示推演】
-- 以样本 dna_sequence = 「ATGCTAGCTAGCTAA」 为例：
--   1. 前缀匹配 「ATG」      -> 匹配成功 -> has_start = 1
--   2. 后缀匹配 TAA/TAG/TGA  -> 结尾 TAA -> has_stop  = 1
--   3. 子串包含 「ATAT」     -> 未出现   -> has_atat  = 0
--   4. 正则匹配 「GGG+」     -> 未出现   -> has_ggg   = 0
-- 【复杂度分析】
-- 时间复杂度：O(N * L)，其中 N 为样本行数，L 为单条 DNA 序列的平均长度，每行执行常数次线性扫描/正则匹配；排序耗时 O(N log N)。
-- 空间复杂度：O(N)，用于存储新增的 4 个标志列及排序结果。
-- ============================================================================

# Write your MySQL query statement below
SELECT
    sample_id,
    dna_sequence,
    species,
    -- 使用 LIKE 前缀匹配检测是否以起始密码子 ATG 开头
    dna_sequence LIKE 'ATG%' AS has_start,
    -- 使用正则行尾锚点 $ 检测是否以 TAA、TAG 或 TGA 结尾
    dna_sequence REGEXP 'TAA$|TAG$|TGA$' AS has_stop,
    -- 使用 LIKE 模糊匹配检测是否包含基序 ATAT
    dna_sequence LIKE '%ATAT%' AS has_atat,
    -- 使用正则 GGG+ 检测是否包含至少 3 个连续的 G
    dna_sequence REGEXP 'GGG+' AS has_ggg
FROM Samples
ORDER BY 1;
