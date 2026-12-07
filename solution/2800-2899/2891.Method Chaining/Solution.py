# ============================================================================
# 2891. 方法链 - 方法一：链式筛选、排序与投影
#
# 【算法思路】
# 需要按顺序完成三步操作：筛选体重严格大于 100 的动物、按体重降序排列、仅返回 name 列。
# 使用 pandas 方法链将布尔筛选、sort_values 降序排序与单列 DataFrame 投影 [['name']] 串联起来。
#
# 【图示推演】
# 输入：6 只动物（其中 Tatiana=464, Alex=328, Jonathan=463, Tommy=349 > 100）
# 1. 筛选 weight > 100 -> 保留 4 行
# 2. sort_values('weight', ascending=False) -> [Tatiana, Jonathan, Tommy, Alex]
# 3. [['name']] 投影 -> 仅保留 name 列并返回 DataFrame
#
# 【复杂度分析】
# - 时间复杂度：O(n log n)，瓶颈在于按体重排序。
# - 空间复杂度：O(n)，用于存储筛选和排序后的中间 DataFrame。
# ============================================================================

import pandas as pd


def findHeavyAnimals(animals: pd.DataFrame) -> pd.DataFrame:
    # 先过滤出体重严格大于 100 的行，再按体重降序排列
    return animals[animals['weight'] > 100].sort_values('weight', ascending=False)[
        # 使用双方括号仅选取 name 列并保持 DataFrame 返回类型
        ['name']
    ]
