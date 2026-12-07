# ============================================================================
# 2884. 修改列 - 方法一：就地向量化修改
#
# 【算法思路】
# 题目要求将 employees 表中的 salary 列整体乘以 2，其余列保持不变。
# 直接对 salary 列执行就地向量化乘法 employees['salary'] *= 2 并返回即可。
#
# 【图示推演】
# 输入：[(Jack, 19666), (Piper, 74754)]
# 就地执行 salary *= 2 -> [39332, 149508]
# 返回修改后的 DataFrame：[(Jack, 39332), (Piper, 149508)]
#
# 【复杂度分析】
# - 时间复杂度：O(n)，n 为员工表行数，向量化更新 salary 列。
# - 空间复杂度：O(1)，就地修改原有列，不增加额外列。
# ============================================================================

import pandas as pd


def modifySalaryColumn(employees: pd.DataFrame) -> pd.DataFrame:
    # 对 salary 列执行就地向量化乘 2 操作
    employees['salary'] *= 2
    return employees
