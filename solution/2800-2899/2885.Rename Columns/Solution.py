# ============================================================================
# 2885. 重命名列 - 方法一：字典映射重命名
#
# 【题目描述】
# DataFrame students
# +-------------+--------+
# | Column Name | Type |
# +-------------+--------+
# | id | int |
# | first | object |
# | last | object |
# | age | int |
# +-------------+--------+
#
# 编写一个解决方案，按以下方式重命名列：
#
# - id 重命名为 student_id
#
# - first 重命名为 first_name
#
# - last 重命名为 last_name
#
# - age 重命名为 age_in_years
#
# 返回结果格式如下示例所示。
#
# 示例 1:
#
# 输入：
# +----+---------+----------+-----+
# | id | first | last | age |
# +----+---------+----------+-----+
# | 1 | Mason | King | 6 |
# | 2 | Ava | Wright | 7 |
# | 3 | Taylor | Hall | 16 |
# | 4 | Georgia | Thompson | 18 |
# | 5 | Thomas | Moore | 10 |
# +----+---------+----------+-----+
# 输出：
# +------------+------------+-----------+--------------+
# | student_id | first_name | last_name | age_in_years |
# +------------+------------+-----------+--------------+
# | 1 | Mason | King | 6 |
# | 2 | Ava | Wright | 7 |
# | 3 | Taylor | Hall | 16 |
# | 4 | Georgia | Thompson | 18 |
# | 5 | Thomas | Moore | 10 |
# +------------+------------+-----------+--------------+
# 解释：
# 列名已相应更换。
#
# 【算法思路】
# 题目给出了固定的四对旧列名到新列名的映射关系。
# 使用 DataFrame.rename(columns={...}, inplace=True) 按列名精确替换，避免按位置赋值导致错列。
#
# 【图示推演】
# 原列名：['id', 'first', 'last', 'age']
# 映射表：id->student_id, first->first_name, last->last_name, age->age_in_years
# 新列名：['student_id', 'first_name', 'last_name', 'age_in_years']
#
# 【复杂度分析】
# - 时间复杂度：O(m)，m 为列数（本题 m = 4）。
# - 空间复杂度：O(1)，就地修改列名索引，不复制表数据。
# ============================================================================

import pandas as pd


def renameColumns(students: pd.DataFrame) -> pd.DataFrame:
    # 通过旧列名到新列名的字典映射批量重命名
    students.rename(
        columns={
            'id': 'student_id',
            'first': 'first_name',
            'last': 'last_name',
            'age': 'age_in_years',
        },
        # 设置 inplace=True 就地修改列名，避免拷贝整张表
        inplace=True,
    )
    return students
