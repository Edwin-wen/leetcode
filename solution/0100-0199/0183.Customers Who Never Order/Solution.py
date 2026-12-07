# ============================================================================
# 183. 从不订购的客户 - 方法一：NOT IN
#
# 【题目描述】
# Customers 表：
#
# +-------------+---------+
# | Column Name | Type |
# +-------------+---------+
# | id | int |
# | name | varchar |
# +-------------+---------+
# 在 SQL 中，id 是该表的主键。
# 该表的每一行都表示客户的 ID 和名称。
#
# Orders 表：
#
# +-------------+------+
# | Column Name | Type |
# +-------------+------+
# | id | int |
# | customerId | int |
# +-------------+------+
# 在 SQL 中，id 是该表的主键。
# customerId 是 Customers 表中 ID 的外键( Pandas 中的连接键)。
# 该表的每一行都表示订单的 ID 和订购该订单的客户的 ID。
#
# 找出所有从不点任何东西的顾客。
#
# 以 任意顺序 返回结果表。
#
# 结果格式如下所示。
#
# 示例 1：
#
# 输入：
# Customers table:
# +----+-------+
# | id | name |
# +----+-------+
# | 1 | Joe |
# | 2 | Henry |
# | 3 | Sam |
# | 4 | Max |
# +----+-------+
# Orders table:
# +----+------------+
# | id | customerId |
# +----+------------+
# | 1 | 3 |
# | 2 | 1 |
# +----+------------+
# 输出：
# +-----------+
# | Customers |
# +-----------+
# | Henry |
# | Max |
# +-----------+
#
# 【算法思路】
# 「从不订购的客户」等价于客户 id 不在 Orders 表的 customerId 集合中的记录（集合差集）。
# 先通过子查询取出 Orders 表中的所有 customerId，再在 Customers 表中筛选 id NOT IN 该集合的行。
# 需注意：SQL 中若子查询结果含 NULL，NOT IN 会恒返回 UNKNOWN；本题外键列通常非空，且 Pandas 的 isin 可安全处理。
#
# 【图示推演】
# Customers id 集合：{1:Joe, 2:Henry, 3:Sam, 4:Max}
# Orders customerId 集合：{3, 1}
# 集合差：{1, 2, 3, 4} - {1, 3} = {2, 4}
# 对应输出姓名：[Henry, Max]
#
# 【复杂度分析】
# - 时间复杂度：O(n + m)，哈希半连接或集合查表完成过滤（n、m 分别为客户数与订单数）。
# - 空间复杂度：O(m)，存储订单客户集合。
#
# 【语言实现说明】
# Python 实现使用 Pandas 的 ~customers[「id」].isin(orders[「customerId」]) 计算集合差，天然不受 SQL 中 NOT IN 遇到 NaN╱NULL 的三值逻辑影响。
# ============================================================================

import pandas as pd


def find_customers(customers: pd.DataFrame, orders: pd.DataFrame) -> pd.DataFrame:
    # Select the customers whose 'id' is not present in the orders DataFrame's 'customerId' column.
    # 取反 isin 判断，筛选出 id 未出现在订单表 customerId 列中的客户
    df = customers[~customers["id"].isin(orders["customerId"])]

    # Build a DataFrame that only contains the 'name' column and rename it as 'Customers'.
    # 只保留 name 列并按题目要求重命名为 Customers
    df = df[["name"]].rename(columns={"name": "Customers"})

    return df
