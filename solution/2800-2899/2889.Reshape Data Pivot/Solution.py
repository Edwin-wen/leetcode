# ============================================================================
# 2889. 数据重塑：透视 - 方法一：使用 pivot 重塑
#
# 【题目描述】
# DataFrame weather
# +-------------+--------+
# | Column Name | Type |
# +-------------+--------+
# | city | object |
# | month | object |
# | temperature | int |
# +-------------+--------+
#
# 编写一个解决方案，以便将数据 旋转，使得每一行代表特定月份的温度，而每个城市都是一个单独的列。
#
# 输出结果格式如下示例所示。
#
# 示例 1:
#
# 输入：
# +--------------+----------+-------------+
# | city | month | temperature |
# +--------------+----------+-------------+
# | Jacksonville | January | 13 |
# | Jacksonville | February | 23 |
# | Jacksonville | March | 38 |
# | Jacksonville | April | 5 |
# | Jacksonville | May | 34 |
# | ElPaso | January | 20 |
# | ElPaso | February | 6 |
# | ElPaso | March | 26 |
# | ElPaso | April | 2 |
# | ElPaso | May | 43 |
# +--------------+----------+-------------+
# 输出：
# +----------+--------+--------------+
# | month | ElPaso | Jacksonville |
# +----------+--------+--------------+
# | April | 2 | 5 |
# | February | 6 | 23 |
# | January | 20 | 13 |
# | March | 26 | 38 |
# | May | 43 | 34 |
# +----------+--------+--------------+
# 解释：
# 表格被旋转，每一列代表一个城市，每一行代表特定的月份。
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
