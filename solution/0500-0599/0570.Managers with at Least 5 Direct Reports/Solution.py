# ============================================================================
# 570. 至少有5名直接下属的经理 - 方法一：分组统计 + 连接
#
# 【题目描述】
# 表: Employee
#
# +-------------+---------+
# | Column Name | Type |
# +-------------+---------+
# | id | int |
# | name | varchar |
# | department | varchar |
# | managerId | int |
# +-------------+---------+
# id 是此表的主键（具有唯一值的列）。
# 该表的每一行表示雇员的名字、他们的部门和他们的经理的id。
# 如果managerId为空，则该员工没有经理。
# 没有员工会成为自己的管理者。
#
# 编写一个解决方案，找出至少有五个直接下属的经理。
#
# 以 任意顺序 返回结果表。
#
# 查询结果格式如下所示。
#
# 示例 1:
#
# 输入:
# Employee 表:
# +-----+-------+------------+-----------+
# | id | name | department | managerId |
# +-----+-------+------------+-----------+
# | 101 | John | A | Null |
# | 102 | Dan | A | 101 |
# | 103 | James | A | 101 |
# | 104 | Amy | A | 101 |
# | 105 | Anne | A | 101 |
# | 106 | Ron | B | 101 |
# +-----+-------+------------+-----------+
# 输出:
# +------+
# | name |
# +------+
# | John |
# +------+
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
