# ============================================================================
# 2877. 从表中创建 DataFrame - 方法一：直接构造 DataFrame
#
# 【算法思路】
# 二维列表 student_data 每一行已对应一条包含学生编号与年龄的记录。
# 直接调用 pandas.DataFrame 构造函数，并通过 columns 参数指定列名 ['student_id', 'age'] 即可。
#
# 【图示推演】
# 输入：[[1, 15], [2, 11], [3, 11], [4, 20]]
# 指定列名：columns = ['student_id', 'age']
# 输出 DataFrame：
#   student_id  age
#   1           15
#   2           11  ...
#
# 【复杂度分析】
# - 时间复杂度：O(n)，n 为学生记录行数。
# - 空间复杂度：O(n)，用于存储生成的 DataFrame。
# ============================================================================

import pandas as pd


def createDataframe(student_data: list[list[int]]) -> pd.DataFrame:
    # 直接由二维列表构造 DataFrame 并指定 student_id 和 age 两列
    return pd.DataFrame(student_data, columns=['student_id', 'age'])
