# ============================================================================
# 2878. 获取 DataFrame 的大小 - 方法一：使用 shape 属性
#
# 【算法思路】
# pandas DataFrame 的 shape 属性直接返回二元组 (行数, 列数)。
# 将其转换为 Python 列表 list(players.shape) 即可满足返回格式要求。
#
# 【图示推演】
# 输入 DataFrame players（假设 10 行 5 列）
# players.shape  -> (10, 5)
# list(...)      -> [10, 5]
#
# 【复杂度分析】
# - 时间复杂度：O(1)，shape 属性直接读取元数据。
# - 空间复杂度：O(1)，仅返回长度为 2 的列表。
# ============================================================================

import pandas as pd


def getDataframeSize(players: pd.DataFrame) -> list[int]:
    # 读取 DataFrame 的 shape 元组 (行数, 列数) 并转为列表返回
    return list(players.shape)
