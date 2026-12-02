# ============================================================================
# 570. 至少有5名直接下属的经理 - 方法一：分组统计 + 连接
#
# 【算法思路】
# 先按 managerId 分组统计每位经理拥有的直接下属人数，并筛选出人数 >= 5 的经理编号。
# 再将该聚合结果按 id 与原 Employee 表内连接，即可取出对应经理的姓名。
#
# 【图示推演】
#   Employee: (101,John,Null), (102..106, managerId=101)
#   按 managerId 分组统计 -> {101: 5} -> 过滤 >= 5 得 id=101
#   连接 Employee(id=101) -> 输出 name = 「John」
#
# 【复杂度分析】
# 时间复杂度 O(N)，空间复杂度 O(N)，其中 N 为员工表的行数。
#
# 【语言实现说明】
# 使用 Pandas DataFrame 的 groupby().size() 统计下属人数并过滤，再通过 merge 内连接主表获取经理姓名。
# ============================================================================

import pandas as pd


def find_managers(employee: pd.DataFrame) -> pd.DataFrame:
    # Group the employees by managerId and count the number of direct reports
    # 按 managerId 分组统计每位经理的直接下属数量
    manager_report_count = (
        employee.groupby("managerId").size().reset_index(name="directReports")
    )

    # Filter managers with at least five direct reports
    # 过滤出直接下属人数不少于 5 人的经理记录
    result = manager_report_count[manager_report_count["directReports"] >= 5]

    # Merge with the Employee table to get the names of these managers
    # 与 Employee 表按经理编号内连接，还原经理姓名
    result = result.merge(
        employee[["id", "name"]], left_on="managerId", right_on="id", how="inner"
    )

    # Select only the 'name' column and drop the 'id' and 'directReports' columns
    result = result[["name"]]

    return result
