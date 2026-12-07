# ============================================================================
# 3198. 查找每个州的城市 - 方法一：分组聚合
#
# 【题目描述】
# 表：cities
#
# +-------------+---------+
# | Column Name | Type |
# +-------------+---------+
# | state | varchar |
# | city | varchar |
# +-------------+---------+
# (state, city) 是这张表的主键（有不同值的列的组合）。
# 这张表的每一行包含州名和其中的城市名。
#
# 编写一个解决方案来 查找每个州的所有城市，并将它们组合成 一个逗号分隔 的字符串。
#
# 返回结果表以 state 升序 排序。
#
# 结果格式如下所示。
#
# 示例：
#
# 输入：
#
# cities 表：
#
# +-------------+---------------+
# | state | city |
# +-------------+---------------+
# | California | Los Angeles |
# | California | San Francisco |
# | California | San Diego |
# | Texas | Houston |
# | Texas | Austin |
# | Texas | Dallas |
# | New York | New York City |
# | New York | Buffalo |
# | New York | Rochester |
# +-------------+---------------+
#
# 输出：
#
# +-------------+---------------------------------------+
# | state | cities |
# +-------------+---------------------------------------+
# | California | Los Angeles, San Diego, San Francisco |
# | New York | Buffalo, New York City, Rochester |
# | Texas | Austin, Dallas, Houston |
# +-------------+---------------------------------------+
#
# 解释：
#
# - California：所有城市 ("Los Angeles", "San Diego", "San Francisco") 以逗号分隔的字符串列出。
#
# - New York：所有城市 ("Buffalo", "New York City", "Rochester") 以逗号分隔的字符串列出。
#
# - Texas：所有城市 ("Austin", "Dallas", "Houston") 以逗号分隔的字符串列出。
#
# 注意：输出表以州名升序排序。
#
# 【算法思路】
# 按 state 字段对记录分组，在每个分组内部将 city 按字典序升序排列，并以逗号加空格（', '）拼接为一个字符串。
# SQL 中直接使用 GROUP_CONCAT(city ORDER BY city SEPARATOR ', ') 并按 state 升序排序；Pandas 中使用 groupby('state')['city'].apply 排序拼接并重置索引。
#
# 【图示推演】
#   输入: (Texas, Houston), (Texas, Austin), (Texas, Dallas)
#   GROUP BY state -> Texas 组内城市 [Houston, Austin, Dallas]
#   组内排序并拼接 -> 「Austin, Dallas, Houston」
#   按 state 升序输出每州一行
#
# 【复杂度分析】
# 时间复杂度：O(n log n)（排序与分组），空间复杂度：O(n)，其中 n 为记录行数。
# ============================================================================

import pandas as pd


def find_cities(cities: pd.DataFrame) -> pd.DataFrame:
    result = (
        cities.groupby("state")["city"]
        # 按州分组后对组内城市名按字典序排序并用逗号空格拼接
        .apply(lambda x: ", ".join(sorted(x)))
        .reset_index()
    )
    # 按题目要求重命名输出列为 state 和 cities
    result.columns = ["state", "cities"]
    return result
