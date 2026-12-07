# ============================================================================
# 184. 部门工资最高的员工 - 方法一：等值连接 + 子查询
#
# 【题目描述】
# 表： Employee
#
# +--------------+---------+
# | 列名 | 类型 |
# +--------------+---------+
# | id | int |
# | name | varchar |
# | salary | int |
# | departmentId | int |
# +--------------+---------+
# 在 SQL 中，id是此表的主键。
# departmentId 是 Department 表中 id 的外键（在 Pandas 中称为 join key）。
# 此表的每一行都表示员工的 id、姓名和工资。它还包含他们所在部门的 id。
#
# 表： Department
#
# +-------------+---------+
# | 列名 | 类型 |
# +-------------+---------+
# | id | int |
# | name | varchar |
# +-------------+---------+
# 在 SQL 中，id 是此表的主键列。
# 此表的每一行都表示一个部门的 id 及其名称。
#
# 查找出每个部门中薪资最高的员工。
#
# 按 任意顺序 返回结果表。
#
# 查询结果格式如下例所示。
#
# 示例 1:
#
# 输入：
# Employee 表:
# +----+-------+--------+--------------+
# | id | name | salary | departmentId |
# +----+-------+--------+--------------+
# | 1 | Joe | 70000 | 1 |
# | 2 | Jim | 90000 | 1 |
# | 3 | Henry | 80000 | 2 |
# | 4 | Sam | 60000 | 2 |
# | 5 | Max | 90000 | 1 |
# +----+-------+--------+--------------+
# Department 表:
# +----+-------+
# | id | name |
# +----+-------+
# | 1 | IT |
# | 2 | Sales |
# +----+-------+
# 输出：
# +------------+----------+--------+
# | Department | Employee | Salary |
# +------------+----------+--------+
# | IT | Jim | 90000 |
# | Sales | Henry | 80000 |
# | IT | Max | 90000 |
# +------------+----------+--------+
# 解释：Max 和 Jim 在 IT 部门的工资都是最高的，Henry 在销售部的工资最高。
#
# 【算法思路】
# 每个部门中工资最高的员工可能存在并列，因此不能只按部门分组后取单个员工，而应先求各部门的最高薪资。
# 子查询按 departmentId 分组计算 MAX(salary)，再将 Employee 与 Department 等值连接，筛选 (d.id, salary) 命中该部门最高薪资的所有员工。
#
# 【图示推演】
# Employee 按 departmentId 分组求 MAX(salary)：
#   部门 1 (IT)：MAX = 90000；部门 2 (Sales)：MAX = 80000
# 连接 Department 后校验 (d.id, e.salary) IN {(1, 90000), (2, 80000)}：
#   (1, Joe, 70000) -> 不匹配；(2, Jim, 90000) -> 命中 (1, 90000)；(5, Max, 90000) -> 命中 (1, 90000)
#   (3, Henry, 80000) -> 命中 (2, 80000)
#
# 【复杂度分析】
# - 时间复杂度：O(n + d)，分组聚合与等值连接均在线性时间内完成（n 为员工数，d 为部门数）。
# - 空间复杂度：O(d + n)，用于存储部门最高薪资映射及连接结果。
#
# 【语言实现说明】
# Python 实现使用 Pandas 的 groupby(「departmentId」)[「salary」].transform(「max」) 将各部门最高薪资广播对齐到每一行，无需额外二次归并即可直接向量化过滤。
# ============================================================================

import pandas as pd


def department_highest_salary(
    employee: pd.DataFrame, department: pd.DataFrame
) -> pd.DataFrame:
    # Merge the two tables on departmentId and department id
    # 按 departmentId = id 内连接员工表与部门表以获取部门名称
    merged = employee.merge(department, left_on='departmentId', right_on='id')

    # Find the maximum salary for each department
    # 利用 transform(「max」) 计算每个部门的最高薪资并保持与原表等长索引对齐
    max_salaries = merged.groupby('departmentId')['salary'].transform('max')

    # Filter employees who have the highest salary in their department
    # 筛出薪资等于所属部门最高薪资的员工，自动保留并列第一名
    top_earners = merged[merged['salary'] == max_salaries]

    # Select required columns and rename them
    # 提取部门名、员工名与薪资列并按要求重命名表头
    result = top_earners[['name_y', 'name_x', 'salary']].copy()
    result.columns = ['Department', 'Employee', 'Salary']

    return result
