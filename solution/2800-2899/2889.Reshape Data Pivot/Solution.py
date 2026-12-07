# ============================================================================
# 2889. 数据重塑：透视 - 方法一：使用 pivot 重塑
#
# 【算法思路】
# 题目要求将长表 weather 旋转为宽表，以 month 为行索引、city 为列、temperature 为单元格数值。
# 直接调用 weather.pivot(index='month', columns='city', values='temperature') 完成三维透视。
#
# 【图示推演】
# 长表：(Jacksonville, January, 13), (ElPaso, January, 20), ...
# pivot(index='month', columns='city', values='temperature')
# 宽表：行=January -> 列 ElPaso=20, Jacksonville=13
#
# 【复杂度分析】
# - 时间复杂度：O(n)，n 为原表行数。
# - 空间复杂度：O(n)，用于存储透视后的宽表。
# ============================================================================

import pandas as pd


def pivotTable(weather: pd.DataFrame) -> pd.DataFrame:
    # 以 month 为行、city 为列、temperature 为值进行透视重塑
    return weather.pivot(index='month', columns='city', values='temperature')
