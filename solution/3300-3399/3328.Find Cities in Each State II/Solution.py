# ============================================================================
# 3328. 查找每个州的城市 II - 方法一：分组聚合 + 过滤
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
