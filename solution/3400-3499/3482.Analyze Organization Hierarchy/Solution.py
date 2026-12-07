# ============================================================================
# 3482. 分析组织层级 - 方法一：树形层级遍历 / 递归 CTE
# 【算法思路】
# 员工与经理的汇报关系构成一棵以 CEO（manager_id 为空）为根的有根树，需要统计每个节点的深度（level）、子树下属数量（team_size）和子树总薪资（budget）。
# 自上而下从 CEO（层级 1）逐层向下确定每位员工的层级；随后自下而上（或通过递归展开所有祖先-后代关系）将每个节点的团队人数与薪资累加给其所有上级经理。
# 最后按 level 升序、budget 降序、employee_name 升序输出结果。
# 【图示推演】
# 假设组织树为：CEO(1, 薪资100) -> 经理A(2, 薪资80) -> 员工B(3, 薪资50)：
#   1. 层级计算：CEO level=1, 经理A level=2, 员工B level=3
#   2. 自底向上汇总：
#      - 员工B：team_size=0, budget=50 -> 回传给经理A
#      - 经理A：team_size=1, budget=80+50=130 -> 回传给CEO
#      - CEO ：team_size=2, budget=100+130=230
#   3. 按 (level ASC, budget DESC, employee_name ASC) 排序输出。
# 【复杂度分析】
# 时间复杂度：O(n * h + n log n)，其中 n 为员工数，h 为组织树高度，排序耗时 O(n log n)。
# 空间复杂度：O(n * h)（SQL 递归 CTE 存储祖先-后代对）或 O(n)（Python 字典按层汇总）。
#
# 【语言实现说明】
# Python 版本先通过 BFS/递归自顶向下计算每名员工的 level，再按 level 降序自底向上将 team_size 与 budget 逐级汇总到直接经理。
# ============================================================================

import pandas as pd


def analyze_organization_hierarchy(employees: pd.DataFrame) -> pd.DataFrame:
    # Copy the input DataFrame to avoid modifying the original
    employees = employees.copy()
    employees["level"] = None

    # Identify the CEO (level 1)
    # 定位 manager_id 为空的 CEO 并将其层级设为 1
    ceo_id = employees.loc[employees["manager_id"].isna(), "employee_id"].values[0]
    employees.loc[employees["employee_id"] == ceo_id, "level"] = 1

    # Recursively compute employee levels
    def compute_levels(emp_df, level):
        next_level_ids = emp_df[emp_df["level"] == level]["employee_id"].tolist()
        if not next_level_ids:
            return
        # 按层向下将当前层员工的直接下属层级标为 level + 1
        emp_df.loc[emp_df["manager_id"].isin(next_level_ids), "level"] = level + 1
        compute_levels(emp_df, level + 1)

    compute_levels(employees, 1)

    # Initialize team size and budget dictionaries
    team_size = {eid: 0 for eid in employees["employee_id"]}
    budget = {
        eid: salary
        for eid, salary in zip(employees["employee_id"], employees["salary"])
    }

    # Compute team size and budget for each employee
    # 按层级降序遍历，自底向上将每个人的下属数与总预算累加到其经理
    for eid in employees.sort_values("level", ascending=False)["employee_id"]:
        manager_id = employees.loc[
            employees["employee_id"] == eid, "manager_id"
        ].values[0]
        if pd.notna(manager_id):
            team_size[manager_id] += team_size[eid] + 1
            budget[manager_id] += budget[eid]

    # Map computed team size and budget to employees DataFrame
    employees["team_size"] = employees["employee_id"].map(team_size)
    employees["budget"] = employees["employee_id"].map(budget)

    # Sort the final result by level (ascending), budget (descending), and employee name (ascending)
    employees = employees.sort_values(
        by=["level", "budget", "employee_name"], ascending=[True, False, True]
    )

    return employees[["employee_id", "employee_name", "level", "team_size", "budget"]]
