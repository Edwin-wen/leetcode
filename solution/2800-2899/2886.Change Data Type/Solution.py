# ============================================================================
# 2886. 改变数据类型 - 方法一：列类型转换
#
# 【算法思路】
# 题目要求将 students 表中以浮点数存储的 grade 列转换为整数类型。
# 使用 pandas Series 的 astype(int) 方法对 grade 列进行类型转换并写回原列即可。
#
# 【图示推演】
# 输入：grade = [73.0, 87.0] (float)
# 执行 students['grade'].astype(int)
# 输出：grade = [73, 87] (int)
#
# 【复杂度分析】
# - 时间复杂度：O(n)，n 为学生表行数，逐元素转换数据类型。
# - 空间复杂度：O(n)，生成转换后的新列数组。
# ============================================================================

import pandas as pd


def changeDatatype(students: pd.DataFrame) -> pd.DataFrame:
    # 使用 astype(int) 将 grade 列从浮点型转换为整型
    students['grade'] = students['grade'].astype(int)
    return students
