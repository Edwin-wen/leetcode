# ============================================================================
# 2888. 重塑数据：连结 - 方法一：纵向拼接 DataFrame
#
# 【算法思路】
# 两张表 df1 和 df2 具有完全相同的列结构，需要垂直（按行）拼接成一张表。
# 调用 pd.concat([df1, df2], ignore_index=True) 纵向合并，并重新生成连续行索引。
#
# 【图示推演】
# df1: 4 行 (student_id 1..4)
# df2: 2 行 (student_id 5..6)
# pd.concat([df1, df2], ignore_index=True) -> 6 行连续索引 0..5
#
# 【复杂度分析】
# - 时间复杂度：O(n1 + n2)，n1、n2 分别为两表行数。
# - 空间复杂度：O(n1 + n2)，存储拼接后的新 DataFrame。
# ============================================================================

import pandas as pd


def concatenateTables(df1: pd.DataFrame, df2: pd.DataFrame) -> pd.DataFrame:
    # 纵向拼接 df1 与 df2，并通过 ignore_index=True 重置行索引
    return pd.concat([df1, df2], ignore_index=True)
