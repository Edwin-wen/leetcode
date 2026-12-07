# ============================================================================
# 3328. 查找每个州的城市 II - 方法一：分组聚合 + 过滤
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
# (state, city) 是这张表中值互不相同的列的组合。
# 这张表的每一行包含州名和其中的城市名。
#
# 编写一个解决方案来找到 每个州 中的 所有城市 并且根据下列条件分析它们：
#
# - 用 逗号分隔 字符串组合每一个州的所有城市。
#
# - 只显示有 至少 3 个城市的州。
#
# - 只显示 至少有一个城市 以与 州名相同字母开头 的州。
#
# 返回结果表以字母匹配城市的数量 降序 排序，然后按州名称 升序 排序的结果表。
#
# 结果格式如下所示。
#
# 示例：
#
# 输入：
#
# cities 表：
#
# +--------------+---------------+
# | state | city |
# +--------------+---------------+
# | New York | New York City |
# | New York | Newark |
# | New York | Buffalo |
# | New York | Rochester |
# | California | San Francisco |
# | California | Sacramento |
# | California | San Diego |
# | California | Los Angeles |
# | Texas | Tyler |
# | Texas | Temple |
# | Texas | Taylor |
# | Texas | Dallas |
# | Pennsylvania | Philadelphia |
# | Pennsylvania | Pittsburgh |
# | Pennsylvania | Pottstown |
# +--------------+---------------+
#
# 输出：
#
# +-------------+-------------------------------------------+-----------------------+
# | state | cities | matching_letter_count |
# +-------------+-------------------------------------------+-----------------------+
# | Pennsylvania| Philadelphia, Pittsburgh, Pottstown | 3 |
# | Texas | Dallas, Taylor, Temple, Tyler | 3 |
# | New York | Buffalo, Newark, New York City, Rochester | 2 |
# +-------------+-------------------------------------------+-----------------------+
#
# 解释：
#
# - Pennsylvania:
#
# - 有 3 个城市（符合最低条件）
#
# - 所有的 3 个城市都以 'P' 开头（与州相同）
#
# - matching_letter_count = 3
#
# - Texas:
#
# - 有 4 个城市（符合最低条件）
#
# - 3 个城市 (Taylor, Temple, Tyler) 以 'T' 开头（与州相同）
#
# - matching_letter_count = 3
#
# - New York:
#
# - 有 4 个城市（符合最低条件）
#
# - 2 个城市 (Newark, New York City) 以 'N' 开头（与州相同）
#
# - matching_letter_count = 2
#
# - California 没有包含在输出表，因为：
#
# - 尽管它有 4 个城市（符合最低条件）
#
# - 没有城市以 'C' 开头（不符合字母匹配条件）
#
# 注意：
#
# - 结果以 matching_letter_count 降序排序。
#
# - 当 matching_letter_count 持平（Texas 和 New York 都为 2），按州名字母序排序。
#
# - 每一行的城市也以字母序排序。
#
# 【算法思路】
# 按州名 state 分组，对每个州聚合三项指标：按字典序拼接城市列表、统计城市名与州名首字母相同的数量 matching_letter_count、以及该州的城市总数。
# 过滤保留城市总数 >= 3 且 matching_letter_count > 0 的州，最终按 matching_letter_count 降序、state 升序输出结果。
#
# 【图示推演】
# 以 New York 为例（4 个城市：Buffalo, New York City, Newark, Rochester）：
#   首字母匹配 'N' 的城市：New York City, Newark -> matching_letter_count = 2
#   city_count = 4 >= 3 且 matching_letter_count = 2 > 0 -> 保留该州
#   拼接结果：Buffalo, New York City, Newark, Rochester。
#
# 【复杂度分析】
# 时间复杂度：O(n log n)，主要耗时在组内城市排序拼接及结果排序。
# 空间复杂度：O(n)，用于存储分组聚合后的中间表。
# ============================================================================

import pandas as pd


def state_city_analysis(cities: pd.DataFrame) -> pd.DataFrame:
    # 标记每个城市的首字母是否与所在州首字母相同
    cities["matching_letter"] = cities["city"].str[0] == cities["state"].str[0]

    result = (
        cities.groupby("state")
        .agg(
            # 按州分组：字典序拼接城市、汇总首字母匹配数与城市总数
            cities=("city", lambda x: ", ".join(sorted(x))),
            matching_letter_count=("matching_letter", "sum"),
            city_count=("city", "count"),
        )
        .reset_index()
    )

    # 筛选至少有 3 个城市且至少有 1 个首字母匹配城市的州
    result = result[(result["city_count"] >= 3) & (result["matching_letter_count"] > 0)]

    result = result.sort_values(
        by=["matching_letter_count", "state"], ascending=[False, True]
    )

    result = result.drop(columns=["city_count"])

    return result
