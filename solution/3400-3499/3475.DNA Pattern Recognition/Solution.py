# ============================================================================
# 3475. DNA 模式识别 - 方法一：模糊匹配 + 正则表达式
# 【题目描述】
# 表：Samples
#
# +----------------+---------+
# | Column Name | Type |
# +----------------+---------+
# | sample_id | int |
# | dna_sequence | varchar |
# | species | varchar |
# +----------------+---------+
# sample_id 是这张表的唯一主键。
# 每一行包含一个 DNA 序列以一个字符（A，T，G，C）组成的字符串表示以及它所采集自的物种。
#
# 生物学家正在研究 DNA 序列中的基本模式。编写一个解决方案以识别具有以下模式的 sample_id：
#
# - 以 ATG 开头 的序列（一个常见的 起始密码子）
#
# - 以 TAA，TAG 或 TGA 结尾 的序列（终止密码子）
#
# - 包含基序 ATAT 的序列（一个简单重复模式）
#
# - 有 至少 3 个连续 G 的序列（如 GGG 或 GGGG）
#
# 返回结果表以 sample_id 升序 排序。
#
# 结果格式如下所示。
#
# 示例：
#
# 输入：
#
# Samples 表：
#
# +-----------+------------------+-----------+
# | sample_id | dna_sequence | species |
# +-----------+------------------+-----------+
# | 1 | ATGCTAGCTAGCTAA | Human |
# | 2 | GGGTCAATCATC | Human |
# | 3 | ATATATCGTAGCTA | Human |
# | 4 | ATGGGGTCATCATAA | Mouse |
# | 5 | TCAGTCAGTCAG | Mouse |
# | 6 | ATATCGCGCTAG | Zebrafish |
# | 7 | CGTATGCGTCGTA | Zebrafish |
# +-----------+------------------+-----------+
#
# 输出：
#
# +-----------+------------------+-------------+-------------+------------+------------+------------+
# | sample_id | dna_sequence | species | has_start | has_stop | has_atat | has_ggg |
# +-----------+------------------+-------------+-------------+------------+------------+------------+
# | 1 | ATGCTAGCTAGCTAA | Human | 1 | 1 | 0 | 0 |
# | 2 | GGGTCAATCATC | Human | 0 | 0 | 0 | 1 |
# | 3 | ATATATCGTAGCTA | Human | 0 | 0 | 1 | 0 |
# | 4 | ATGGGGTCATCATAA | Mouse | 1 | 1 | 0 | 1 |
# | 5 | TCAGTCAGTCAG | Mouse | 0 | 0 | 0 | 0 |
# | 6 | ATATCGCGCTAG | Zebrafish | 0 | 1 | 1 | 0 |
# | 7 | CGTATGCGTCGTA | Zebrafish | 0 | 0 | 0 | 0 |
# +-----------+------------------+-------------+-------------+------------+------------+------------+
#
# 解释：
#
# - 样本 1（ATGCTAGCTAGCTAA）：
#
# - 以 ATG 开头（has_start = 1）
#
# - 以 TAA 结尾（has_stop = 1）
#
# - 不包含 ATAT（has_atat = 0）
#
# - 不包含至少 3 个连续 ‘G’（has_ggg = 0）
#
# - 样本 2（GGGTCAATCATC）：
#
# - 不以 ATG 开头（has_start = 0）
#
# - 不以 TAA，TAG 或 TGA 结尾（has_stop = 0）
#
# - 不包含 ATAT（has_atat = 0）
#
# - 包含 GGG（has_ggg = 1）
#
# - 样本 3（ATATATCGTAGCTA）：
#
# - 不以 ATG 开头（has_start = 0）
#
# - 不以 TAA，TAG 或 TGA 结尾（has_stop = 0）
#
# - 包含 ATAT（has_atat = 1）
#
# - 不包含至少 3 个连续 ‘G’（has_ggg = 0）
#
# - 样本 4（ATGGGGTCATCATAA）：
#
# - 以 ATG 开头（has_start = 1）
#
# - 以 TAA 结尾（has_stop = 1）
#
# - 不包含 ATAT（has_atat = 0）
#
# - 包含 GGGG（has_ggg = 1）
#
# - 样本 5（TCAGTCAGTCAG）：
#
# - 不匹配任何模式（所有字段 = 0）
#
# - 样本 6（ATATCGCGCTAG）：
#
# - 不以 ATG 开头（has_start = 0）
#
# - 以 TAG 结尾（has_stop = 1）
#
# - 包含 ATAT（has_atat = 1）
#
# - 不包含至少 3 个连续 ‘G’（has_ggg = 0）
#
# - 样本 7（CGTATGCGTCGTA）：
#
# - 不以 ATG 开头（has_start = 0）
#
# - 不以 TAA，TAG 或 TGA 结尾（has_stop = 0）
#
# - 不包含 ATAT（has_atat = 0）
#
# - 不包含至少 3 个连续 ‘G’（has_ggg = 0）
#
# 注意：
#
# - 结果以 sample_id 升序排序
#
# - 对于每个模式，1 表示该模式存在，0 表示不存在
#
# 【算法思路】
# 题目要求对每条 DNA 序列分别判断 4 种模式，并输出 0/1 标志列，最后按 sample_id 升序排列。
# 使用前缀匹配（LIKE 「ATG%」 / startswith）判断起始密码子 ATG，使用正则后缀匹配（REGEXP 「TAA$|TAG$|TGA$」 / endswith）判断终止密码子。
# 使用子串包含（LIKE 「%ATAT%」 / contains）判断基序 ATAT，使用正则 「GGG+」 判断是否包含至少 3 个连续的 G。
# 【图示推演】
# 以样本 dna_sequence = 「ATGCTAGCTAGCTAA」 为例：
#   1. 前缀匹配 「ATG」      -> 匹配成功 -> has_start = 1
#   2. 后缀匹配 TAA/TAG/TGA  -> 结尾 TAA -> has_stop  = 1
#   3. 子串包含 「ATAT」     -> 未出现   -> has_atat  = 0
#   4. 正则匹配 「GGG+」     -> 未出现   -> has_ggg   = 0
# 【复杂度分析】
# 时间复杂度：O(N * L)，其中 N 为样本行数，L 为单条 DNA 序列的平均长度，每行执行常数次线性扫描/正则匹配；排序耗时 O(N log N)。
# 空间复杂度：O(N)，用于存储新增的 4 个标志列及排序结果。
#
# 【语言实现说明】
# Python 版本使用 pandas 向量化字符串方法 startswith / endswith / contains 计算四列 0/1 标志并按 sample_id 排序。
# ============================================================================

import pandas as pd


def analyze_dna_patterns(samples: pd.DataFrame) -> pd.DataFrame:
    # 判断序列是否以起始密码子 ATG 开头，并转为 0/1 整数
    samples["has_start"] = samples["dna_sequence"].str.startswith("ATG").astype(int)
    samples["has_stop"] = (
        # 判断序列是否以终止密码子 TAA、TAG 或 TGA 结尾
        samples["dna_sequence"].str.endswith(("TAA", "TAG", "TGA")).astype(int)
    )
    # 判断序列是否包含基序 ATAT
    samples["has_atat"] = samples["dna_sequence"].str.contains("ATAT").astype(int)
    # 使用正则 GGG+ 判断是否包含至少 3 个连续的 G
    samples["has_ggg"] = samples["dna_sequence"].str.contains("GGG+").astype(int)
    return samples.sort_values(by="sample_id").reset_index(drop=True)
