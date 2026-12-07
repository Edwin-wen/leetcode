# ============================================================================
# 2880. 数据选取 - 方法一：布尔索引与列选择
#
# 【题目描述】
# DataFrame students
# +-------------+--------+
# | Column Name | Type |
# +-------------+--------+
# | student_id | int |
# | name | object |
# | age | int |
# +-------------+--------+
#
# 编写一个解决方案，选择 student_id = 101 的学生的 name 和 age 并输出。
#
# 返回结果格式如下示例所示。
#
# 示例 1:
#
# 输入：
# +------------+---------+-----+
# | student_id | name | age |
# +------------+---------+-----+
# | 101 | Ulysses | 13 |
# | 53 | William | 10 |
# | 128 | Henry | 6 |
# | 3 | Henry | 11 |
# +------------+---------+-----+
# 输出：
# +---------+-----+
# | name | age |
# +---------+-----+
# | Ulysses | 13 |
# +---------+-----+
# 解释：
# 学生 Ulysses 的 student_id = 101，所以我们输出了他的 name 和 age。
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
