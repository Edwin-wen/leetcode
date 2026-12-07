# ============================================================================
# 2879. 显示前三行 - 方法一：使用 head 方法
#
# 【算法思路】
# 题目要求按原顺序返回 DataFrame 的前 3 行。
# 直接调用 pandas DataFrame 的 head(3) 方法截取前 3 行即可。
#
# 【图示推演】
# 输入 DataFrame employees（6 行记录）
# 调用 employees.head(3) 截取索引 0, 1, 2 对应的前 3 行
# 返回包含 Bob, Alice, Tatiana 三条记录的 DataFrame
#
# 【复杂度分析】
# - 时间复杂度：O(1)，仅截取前 3 行。
# - 空间复杂度：O(1)，返回固定行数的切片视图或副本。
# ============================================================================

import pandas as pd


def selectFirstRows(employees: pd.DataFrame) -> pd.DataFrame:
    # 调用 head(3) 按顺序返回前 3 行数据
    return employees.head(3)
