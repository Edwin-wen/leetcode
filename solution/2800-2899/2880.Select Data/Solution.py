# ============================================================================
# 2880. 数据选取 - 方法一：布尔索引与列选择
#
# 【算法思路】
# 题目要求筛选出 student_id 等于 101 的学生，并仅保留 name 和 age 两列。
# 使用布尔索引 students['student_id'] == 101 定位目标行，再通过 [['name', 'age']] 选取指定列即可。
#
# 【图示推演】
# 输入：students = [(101, Ulysses, 13), (53, William, 10), ...]
# 布尔过滤 student_id == 101 -> [(101, Ulysses, 13)]
# 投影 [['name', 'age']]     -> [(Ulysses, 13)]
#
# 【复杂度分析】
# - 时间复杂度：O(n)，n 为学生表行数，需扫描 student_id 列。
# - 空间复杂度：O(n)，用于构造布尔掩码与结果 DataFrame。
# ============================================================================

import pandas as pd


def selectData(students: pd.DataFrame) -> pd.DataFrame:
    # 按 student_id == 101 过滤目标行，并仅选取 name 和 age 两列
    return students[students['student_id'] == 101][['name', 'age']]
