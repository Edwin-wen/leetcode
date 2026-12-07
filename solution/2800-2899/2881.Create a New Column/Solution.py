# ============================================================================
# 2881. 创建新列 - 方法一：直接计算
#
# 【算法思路】
# 题目要求新增一列 bonus，其值为 salary 列的两倍。
# 利用 pandas 的向量化运算，直接执行 employees['bonus'] = employees['salary'] * 2 即可。
#
# 【图示推演】
# 输入：[(Piper, 4548), (Grace, 28150)]
# 向量化计算 salary * 2 -> [9096, 56300]
# 写入新列 bonus -> [(Piper, 4548, 9096), (Grace, 28150, 56300)]
#
# 【复杂度分析】
# - 时间复杂度：O(n)，n 为员工表行数，向量化遍历 salary 列。
# - 空间复杂度：O(n)，新增一列长度为 n 的 bonus 数据。
# ============================================================================

import pandas as pd


def createBonusColumn(employees: pd.DataFrame) -> pd.DataFrame:
    # 向量化计算 salary 的两倍并写入新列 bonus
    employees['bonus'] = employees['salary'] * 2
    return employees
