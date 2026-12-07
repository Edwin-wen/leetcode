# ============================================================================
# 3057. 员工项目分配 - 方法一：分组统计 + 等值连接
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
