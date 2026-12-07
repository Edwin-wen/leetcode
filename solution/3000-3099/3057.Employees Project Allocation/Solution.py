# ============================================================================
# 3057. 员工项目分配 - 方法一：分组统计 + 等值连接
#
# 【题目描述】
# 表：Project
#
# +-------------+---------+
# | Column Name | Type |
# +-------------+---------+
# | project_id | int |
# | employee_id | int |
# | workload | int |
# +-------------+---------+
# employee_id 是这张表的主键（有不同值的列）。
# employee_id 是 Employee 表的外键（引用列）。
# 这张表的每一行表示 employee_id 所指的员工正在 project_id 所指的项目上工作，以及项目的工作量。
#
# 表：Employees
#
# +------------------+---------+
# | Column Name | Type |
# +------------------+---------+
# | employee_id | int |
# | name | varchar |
# | team | varchar |
# +------------------+---------+
# employee_id 是这张表的主键（有不同值的列）。
# 这张表的每一行包含一个员工的信息。
#
# 编写一个解决方案，找出分配给项目的工作量 超过各自团队 所有员工 平均工作量 的 员工。
#
# 返回结果表，以 employee_id，project_id 升序 排序。
#
# 结果格式如下所示。
#
# 示例 1：
#
# 输入：
# Project 表：
# +-------------+-------------+----------+
# | project_id | employee_id | workload |
# +-------------+-------------+----------+
# | 1 | 1 | 45 |
# | 1 | 2 | 90 |
# | 2 | 3 | 12 |
# | 2 | 4 | 68 |
# +-------------+-------------+----------+
# Employees 表：
# +-------------+--------+------+
# | employee_id | name | team |
# +-------------+--------+------+
# | 1 | Khaled | A |
# | 2 | Ali | B |
# | 3 | John | B |
# | 4 | Doe | A |
# +-------------+--------+------+
# 输出：
# +-------------+------------+---------------+------------------+
# | employee_id | project_id | employee_name | project_workload |
# +-------------+------------+---------------+------------------+
# | 2 | 1 | Ali | 90 |
# | 4 | 2 | Doe | 68 |
# +-------------+------------+---------------+------------------+
# 解释：
# - ID 为 1 的员工项目工作量为 45 并属于 Team A，其中平均工作量为 56.50。因为这个项目工作量没有超过小组的平均工作量，他将被排除。
# - ID 为 2 的员工项目工作量为 90 并属于 Team B，其中平均工作量为 51.00。因为这个项目工作量超过小组的平均工作量，他将包含在结果中。
# - ID 为 3 的员工项目工作量为 12 并属于 Team B，其中平均工作量为 51.00。因为这个项目工作量没有超过小组的平均工作量，他将被排除。
# - ID 为 4 的员工项目工作量为 68 并属于 Team A，其中平均工作量为 56.50。因为这个项目工作量超过小组的平均工作量，他将包含在结果中。
# 结果表以 employee_id，project_id 升序排序。
#
# 【算法思路】
# 先按 employee_id 将 Project 表与 Employees 表连接，得到每条项目分配对应的团队 team，
# 再按 team 分组求出每个团队的平均工作量 avg_workload。
# 随后将团队平均工作量按 team 回连到项目分配记录上，筛选出 workload > avg_workload 的记录，
# 最后按 employee_id、project_id 升序排列输出。
#
# 【图示推演】
# 连接 Project 与 Employees 后按 team 分组求均值：
#   Team A 均值 = 20 -> 筛选 Team A 中 workload > 20 的员工项目
#   Team B 均值 = 35 -> 筛选 Team B 中 workload > 35 的员工项目
# 将筛选结果按 (employee_id ASC, project_id ASC) 排序。
#
# 【复杂度分析】
# 时间复杂度：O(n log n)，其中 n 为记录数，连接聚合 O(n)，最终排序 O(n log n)。
# 空间复杂度：O(n)，存储连接表与团队均值临时表。
# ============================================================================

import pandas as pd


def employees_with_above_avg_workload(
    project: pd.DataFrame, employees: pd.DataFrame
) -> pd.DataFrame:
    merged_df = pd.merge(project, employees, on="employee_id")
    # 按 team 分组计算各团队平均工作量
    avg_workload_per_team = merged_df.groupby("team")["workload"].mean().reset_index()
    merged_df = pd.merge(
        merged_df, avg_workload_per_team, on="team", suffixes=("", "_avg")
    )
    # 回连团队均值后筛选工作量严格高于所在团队均值的记录
    ans = merged_df[merged_df["workload"] > merged_df["workload_avg"]]
    ans = ans[["employee_id", "project_id", "name", "workload"]]
    ans = ans.rename(columns={"name": "employee_name", "workload": "project_workload"})
    return ans.sort_values(by=["employee_id", "project_id"])
