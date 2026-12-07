# ============================================================================
# 181. 超过经理收入的员工 - 方法一：自连接 + 条件筛选
#
# 【题目描述】
# 表：Employee
#
# +-------------+---------+
# | Column Name | Type |
# +-------------+---------+
# | id | int |
# | name | varchar |
# | salary | int |
# | managerId | int |
# +-------------+---------+
# id 是该表的主键（具有唯一值的列）。
# 该表的每一行都表示雇员的ID、姓名、工资和经理的ID。
#
# 编写解决方案，找出收入比经理高的员工。
#
# 以 任意顺序 返回结果表。
#
# 结果格式如下所示。
#
# 示例 1:
#
# 输入:
# Employee 表:
# +----+-------+--------+-----------+
# | id | name | salary | managerId |
# +----+-------+--------+-----------+
# | 1 | Joe | 70000 | 3 |
# | 2 | Henry | 80000 | 4 |
# | 3 | Sam | 60000 | Null |
# | 4 | Max | 90000 | Null |
# +----+-------+--------+-----------+
# 输出:
# +----------+
# | Employee |
# +----------+
# | Joe |
# +----------+
# 解释: Joe 是唯一挣得比经理多的雇员。
#
# 【算法思路】
# 员工与经理存储在同一张 Employee 表中，每名员工通过 managerId 外键指向其直属经理的 id。
# 将 Employee 表自身按 e1.managerId = e2.id 进行内连接（自连接），即可把同一行中员工薪资与经理薪资对齐，随后筛选 e1.salary > e2.salary 即可。
# 由于没有经理（managerId 为 NULL）的员工无法匹配到经理行，内连接会自动过滤掉顶层管理者，符合题意。
#
# 【图示推演】
# Employee 表：[(1, Joe, 70000, mgr=3), (3, Sam, 60000, mgr=Null), (4, Max, 90000, mgr=Null)]
# 自连接 (e1.managerId = e2.id)：
#   e1=(1, Joe, 70000, 3) <==> e2=(3, Sam, 60000, Null)  -> 70000 > 60000 (保留 Joe)
#   e1=(2, Henry, 80000, 4) <==> e2=(4, Max, 90000, Null) -> 80000 <= 90000 (淘汰)
#
# 【复杂度分析】
# - 时间复杂度：O(n)，在 id 主键索引支持下连接与过滤均可在近线性时间内完成（n 为员工行数）。
# - 空间复杂度：O(n)，连接中间结果或输出表占用线性空间。
#
# 【语言实现说明】
# Python 实现基于 Pandas DataFrame，通过 merge 自连接将员工行与经理行对齐后按薪资过滤。
# ============================================================================

import pandas as pd


def find_employees(employee: pd.DataFrame) -> pd.DataFrame:
    # 以 managerId = id 进行内连接，将每名员工与其直属经理的薪资拼到同一行
    merged = employee.merge(
        employee, left_on="managerId", right_on="id", suffixes=("", "_manager")
    )
    # 筛选员工薪资严格高于经理薪资的记录，并仅保留员工姓名列
    result = merged[merged["salary"] > merged["salary_manager"]][["name"]]
    # 按题目要求将输出列名重命名为 Employee
    result.columns = ["Employee"]
    return result
