# ============================================================================
# 177. 第N高的薪水 - 方法一：排序 + LIMIT
#
# 【算法思路】
# 求第 N 高的不同薪水：先对薪水去重并按降序排列，第 N 高对应的 0-based 偏移量为 N - 1。
# 在 MySQL 存储函数中先令 N = N - 1，再通过 DISTINCT + ORDER BY salary DESC + LIMIT 1 OFFSET N 精确取第 N 条；
# 外层套一层 SELECT (...) 在不足 N 个不同薪水时将空集转换为 NULL。
# Pandas 实现需额外特判 N < 1 及去重后长度不足 N 的情况。
#
# 【图示推演】
# Employee.salary = [100, 200, 300], N = 2
#   去重降序: [300, 200, 100]
#   偏移计算: N - 1 = 1 -> 取索引 1 处的值 -> 200
#   若 N = 4 (越界) -> 返回 NULL / None
#
# 【复杂度分析】
# 时间复杂度：O(m log m)，其中 m 为员工表行数，主要开销在去重与排序。
# 空间复杂度：O(m)，用于保存去重排序后的薪水序列。
#
# 【语言实现说明】
# Pandas 版本先特判 N < 1 与去重数量不足 N，再降序排序取索引 N - 1。
# ============================================================================

import pandas as pd


def nth_highest_salary(employee: pd.DataFrame, N: int) -> pd.DataFrame:
    # 特判非法名次 N < 1，直接返回空结果 None
    if N < 1:
        return pd.DataFrame({"getNthHighestSalary(" + str(N) + ")": [None]})
    # 提取所有不重复的薪水值
    unique_salaries = employee.salary.unique()
    if len(unique_salaries) < N:
        return pd.DataFrame([None], columns=[f"getNthHighestSalary({N})"])
    else:
        # 不同薪水数量足够时降序排序并取下标 N - 1
        salary = sorted(unique_salaries, reverse=True)[N - 1]
        return pd.DataFrame([salary], columns=[f"getNthHighestSalary({N})"])
