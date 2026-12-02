# ============================================================================
# 185. 部门工资前三高的所有员工 - 方法一：相关子查询统计更高不同薪资数
#
# 【算法思路】
# 「排名前三的不同工资」意味着在该部门内，严格高于当前员工薪资的「不同薪资值」个数少于 3 个（即 0、1 或 2 个）。
# 因此对每一行员工记录，在相关子查询中统计同部门里 COUNT(DISTINCT e2.Salary) WHERE e2.Salary > e1.Salary，若结果 < 3 则该员工属于部门前三高薪。
# 该方法天然支持并列薪资且不依赖窗口函数语法，兼容旧版 SQL 引擎。
#
# 【图示推演】
# IT 部门不同薪资集合：{90000, 85000, 70000, 69000}
# 统计同部门严格更高的不同薪资个数：
#   90000 -> 比它高的有 {} (0 < 3，保留)
#   85000 -> 比它高的有 {90000} (1 < 3，保留)
#   70000 -> 比它高的有 {90000, 85000} (2 < 3，保留)
#   69000 -> 比它高的有 {90000, 85000, 70000} (3 不小于 3，淘汰)
#
# 【复杂度分析】
# - 时间复杂度：O(n^2) 最坏情况（每个员工在同部门内扫描比较，n 为员工总数）。
# - 空间复杂度：O(1) 额外查询辅助空间（不计输出表）。
#
# 【语言实现说明】
# Python 实现对 (salary, departmentId) 去重后取各部门前 3 大薪资的最小值作为门槛 cutoff，再向量化筛选 salary >= cutoff 的全部员工，等价于密集排名前三。
# ============================================================================

import pandas as pd


def top_three_salaries(
    employee: pd.DataFrame, department: pd.DataFrame
) -> pd.DataFrame:
    # 按部门对薪资去重后取前 3 高的最小值，作为该部门进入前三档的薪资门槛
    salary_cutoff = (
        employee.drop_duplicates(["salary", "departmentId"])
        .groupby("departmentId")["salary"]
        .nlargest(3)
        .groupby("departmentId")
        # 若部门不足 3 个不同薪资，min() 仍能准确取到最低一档从而保留全部员工
        .min()
    )
    employee["Department"] = department.set_index("id")["name"][
        employee["departmentId"]
    ].values
    # 将各部门的门槛薪资映射回员工表
    employee["cutoff"] = salary_cutoff[employee["departmentId"]].values
    # 保留薪资不低于所属部门门槛的员工并按指定列名返回
    return employee[employee["salary"] >= employee["cutoff"]].rename(
        columns={"name": "Employee", "salary": "Salary"}
    )[["Department", "Employee", "Salary"]]
