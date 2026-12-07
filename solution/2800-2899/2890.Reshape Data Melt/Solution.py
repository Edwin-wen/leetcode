# ============================================================================
# 2890. 重塑数据：融合 - 方法一：使用 melt 宽表转长表
#
# 【算法思路】
# 题目要求将宽表中的 quarter_1..quarter_4 列融合为「quarter」与「sales」两列。
# 使用 pd.melt 以 product 作为标识列 id_vars，其余季度列名放入 quarter，对应数值放入 sales。
#
# 【图示推演】
# 宽表：(Umbrella, q1=417, q2=224, q3=379, q4=611)
# pd.melt(report, id_vars=['product'], var_name='quarter', value_name='sales')
# 长表：(Umbrella, quarter_1, 417), (Umbrella, quarter_2, 224), ...
#
# 【复杂度分析】
# - 时间复杂度：O(n * m)，n 为产品数，m 为季度列数。
# - 空间复杂度：O(n * m)，用于存储展开后的长表。
# ============================================================================

import pandas as pd


def meltTable(report: pd.DataFrame) -> pd.DataFrame:
    # 保留 product 为标识列，将各季度列融合为 quarter 和 sales 两列
    return pd.melt(report, id_vars=['product'], var_name='quarter', value_name='sales')
