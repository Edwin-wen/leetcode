# ============================================================================
# 176. 第二高的薪水 - 方法一：使用 LIMIT 语句和子查询
#
# 【题目描述】
# Employee 表：
#
# +-------------+------+
# | Column Name | Type |
# +-------------+------+
# | id | int |
# | salary | int |
# +-------------+------+
# id 是这个表的主键。
# 表的每一行包含员工的工资信息。
#
# 查询并返回 Employee 表中第二高的 不同 薪水 。如果不存在第二高的薪水，查询应该返回 null(Pandas 则返回 None) 。
#
# 查询结果如下例所示。
#
# 示例 1：
#
# 输入：
# Employee 表：
# +----+--------+
# | id | salary |
# +----+--------+
# | 1 | 100 |
# | 2 | 200 |
# | 3 | 300 |
# +----+--------+
# 输出：
# +---------------------+
# | SecondHighestSalary |
# +---------------------+
# | 200 |
# +---------------------+
#
# 示例 2：
#
# 输入：
# Employee 表：
# +----+--------+
# | id | salary |
# +----+--------+
# | 1 | 100 |
# +----+--------+
# 输出：
# +---------------------+
# | SecondHighestSalary |
# +---------------------+
# | null |
# +---------------------+
#
# 【算法思路】
# 「第二高」针对的是去重后的不同薪水，若不同薪水总数不足 2 个，结果必须返回包含单个 NULL 的一行而非空结果集。
# 内层子查询先用 DISTINCT 对 salary 去重并按降序排列，再通过 LIMIT 1, 1（跳过第 1 条取第 2 条）取出第二高薪水；
# 外层再套一层标量子查询 SELECT (...) AS SecondHighestSalary，当内层返回空集时自动转换为单行 NULL。
#
# 【图示推演】
# 例1 Employee.salary = [100, 200, 300]
#   DISTINCT DESC -> [300, 200, 100] -> LIMIT 1, 1 取偏移 1 -> 200
# 例2 Employee.salary = [100]
#   DISTINCT DESC -> [100] -> LIMIT 1, 1 为空集 -> 外层 SELECT 转成 NULL
#
# 【复杂度分析】
# 时间复杂度：O(n log n)，主要开销为去重及按薪水降序排序（n 为表行数）。
# 空间复杂度：O(n)，用于去重与排序临时结果。
#
# 【语言实现说明】
# Pandas 版本对 salary 去重后使用 nlargest(2) 直接取第 2 大值，不足 2 个不同值时返回 None。
# ============================================================================

import pandas as pd


def second_highest_salary(employee: pd.DataFrame) -> pd.DataFrame:
    # Drop any duplicate salary values to avoid counting duplicates as separate salary ranks
    # 先去除重复薪水，避免并列最高薪水占据第二高位置
    unique_salaries = employee["salary"].drop_duplicates()

    # Sort the unique salaries in descending order and get the second highest salary
    second_highest = (
        # 至少存在两个不同薪水时取前两大的最后一个，否则置为 None
        unique_salaries.nlargest(2).iloc[-1] if len(unique_salaries) >= 2 else None
    )

    # If the second highest salary doesn't exist (e.g., there are fewer than two unique salaries), return None
    # 不足两个不同薪水时按题意返回仅含 None 的单行 DataFrame
    if second_highest is None:
        return pd.DataFrame({"SecondHighestSalary": [None]})

    # Create a DataFrame with the second highest salary
    result_df = pd.DataFrame({"SecondHighestSalary": [second_highest]})

    return result_df
