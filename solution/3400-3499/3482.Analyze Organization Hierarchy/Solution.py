# ============================================================================
# 3482. 分析组织层级 - 方法一：树形层级遍历 / 递归 CTE
# 【题目描述】
# 表：Employees
#
# +----------------+---------+
# | Column Name | Type |
# +----------------+---------+
# | employee_id | int |
# | employee_name | varchar |
# | manager_id | int |
# | salary | int |
# | department | varchar |
# +----------------+----------+
# employee_id 是这张表的唯一主键。
# 每一行包含关于一名员工的信息，包括他们的 ID，姓名，他们经理的 ID，薪水和部门。
# 顶级经理（CEO）的 manager_id 是空的。
#
# 编写一个解决方案来分析组织层级并回答下列问题：
#
# - 层级：对于每名员工，确定他们在组织中的层级（CEO 层级为 1，CEO 的直接下属员工层级为 2，以此类推）。
#
# - 团队大小：对于每个是经理的员工，计算他们手下的（直接或间接下属）总员工数。
#
# - 薪资预算：对于每个经理，计算他们控制的总薪资预算（所有手下员工的工资总和，包括间接下属，加上自己的工资）。
#
# 返回结果表以 层级 升序 排序，然后以预算 降序 排序，最后以 employee_name 升序 排序。
#
# 结果格式如下所示。
#
# 示例：
#
# 输入：
#
# Employees 表：
#
# +-------------+---------------+------------+--------+-------------+
# | employee_id | employee_name | manager_id | salary | department |
# +-------------+---------------+------------+--------+-------------+
# | 1 | Alice | null | 12000 | Executive |
# | 2 | Bob | 1 | 10000 | Sales |
# | 3 | Charlie | 1 | 10000 | Engineering |
# | 4 | David | 2 | 7500 | Sales |
# | 5 | Eva | 2 | 7500 | Sales |
# | 6 | Frank | 3 | 9000 | Engineering |
# | 7 | Grace | 3 | 8500 | Engineering |
# | 8 | Hank | 4 | 6000 | Sales |
# | 9 | Ivy | 6 | 7000 | Engineering |
# | 10 | Judy | 6 | 7000 | Engineering |
# +-------------+---------------+------------+--------+-------------+
#
# 输出：
#
# +-------------+---------------+-------+-----------+--------+
# | employee_id | employee_name | level | team_size | budget |
# +-------------+---------------+-------+-----------+--------+
# | 1 | Alice | 1 | 9 | 84500 |
# | 3 | Charlie | 2 | 4 | 41500 |
# | 2 | Bob | 2 | 3 | 31000 |
# | 6 | Frank | 3 | 2 | 23000 |
# | 4 | David | 3 | 1 | 13500 |
# | 7 | Grace | 3 | 0 | 8500 |
# | 5 | Eva | 3 | 0 | 7500 |
# | 9 | Ivy | 4 | 0 | 7000 |
# | 10 | Judy | 4 | 0 | 7000 |
# | 8 | Hank | 4 | 0 | 6000 |
# +-------------+---------------+-------+-----------+--------+
#
# 解释：
#
# - 组织结构：
#
# - Alice（ID：1）是 CEO（层级 1）没有经理。
#
# - Bob（ID：2）和 Charlie（ID：3）是 Alice 的直接下属（层级 2）
#
# - David（ID：4），Eva（ID：5）从属于 Bob，而 Frank（ID：6）和 Grace（ID：7）从属于 Charlie（层级 3）
#
# - Hank（ID：8）从属于 David，而 Ivy（ID：9）和 Judy（ID：10）从属于 Frank（层级 4）
#
# - 层级计算：
#
# - CEO（Alice）层级为 1
#
# - 每个后续的管理层级都会使层级数加 1
#
# - 团队大小计算：
#
# - Alice 手下有 9 个员工（除她以外的整个公司）
#
# - Bob 手下有 3 个员工（David，Eva 和 Hank）
#
# - Charlie 手下有 4 个员工（Frank，Grace，Ivy 和 Judy）
#
# - David 手下有 1 个员工（Hank）
#
# - Frank 手下有 2 个员工（Ivy 和 Judy）
#
# - Eva，Grace，Hank，Ivy 和 Judy 没有直接下属（team_size = 0）
#
# - 预算计算：
#
# - Alice 的预算：她的工资（12000）+ 所有员工的工资（72500）= 84500
#
# - Charlie 的预算：他的工资（10000）+ Frank 的预算（23000）+ Grace 的工资（8500）= 41500
#
# - Bob 的预算：他的工资 (10000) + David 的预算（13500）+ Eva 的工资（7500）= 31000
#
# - Frank 的预算：他的工资 (9000) + Ivy 的工资（7000）+ Judy 的工资（7000）= 23000
#
# - David 的预算：他的工资 (7500) + Hank 的工资（6000）= 13500
#
# - 没有直接下属的员工的预算等于他们自己的工资。
#
# 注意：
#
# - 结果先以层级升序排序
#
# - 在同一层级内，员工按预算降序排序，然后按姓名升序排序
#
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
