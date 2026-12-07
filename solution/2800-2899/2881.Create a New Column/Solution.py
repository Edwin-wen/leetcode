# ============================================================================
# 2881. 创建新列 - 方法一：直接计算
#
# 【题目描述】
# DataFrame employees
# +-------------+--------+
# | Column Name | Type. |
# +-------------+--------+
# | name | object |
# | salary | int. |
# +-------------+--------+
#
# 一家公司计划为员工提供奖金。
#
# 编写一个解决方案，创建一个名为 bonus 的新列，其中包含 salary 值的 两倍。
#
# 返回结果格式如下示例所示。
#
# 示例 1:
#
# 输入：
# DataFrame employees
# +---------+--------+
# | name | salary |
# +---------+--------+
# | Piper | 4548 |
# | Grace | 28150 |
# | Georgia | 1103 |
# | Willow | 6593 |
# | Finn | 74576 |
# | Thomas | 24433 |
# +---------+--------+
# 输出：
# +---------+--------+--------+
# | name | salary | bonus |
# +---------+--------+--------+
# | Piper | 4548 | 9096 |
# | Grace | 28150 | 56300 |
# | Georgia | 1103 | 2206 |
# | Willow | 593 | 13186 |
# | Finn | 74576 | 149152 |
# | Thomas | 24433 | 48866 |
# +---------+--------+--------+
# 解释：
# 通过将 salary 列中的值加倍创建了一个新的 bonus 列。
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
