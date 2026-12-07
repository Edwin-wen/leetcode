# ============================================================================
# 2882. 删去重复的行 - 方法一：按指定列去重
#
# 【题目描述】
# DataFrame customers
# +-------------+--------+
# | Column Name | Type |
# +-------------+--------+
# | customer_id | int |
# | name | object |
# | email | object |
# +-------------+--------+
#
# 在 DataFrame 中基于 email 列存在一些重复行。
#
# 编写一个解决方案，删除这些重复行，仅保留第一次出现的行。
#
# 返回结果格式如下例所示。
#
# 示例 1:
#
# 输入：
# +-------------+---------+---------------------+
# | customer_id | name | email |
# +-------------+---------+---------------------+
# | 1 | Ella | emily@example.com |
# | 2 | David | michael@example.com |
# | 3 | Zachary | sarah@example.com |
# | 4 | Alice | john@example.com |
# | 5 | Finn | john@example.com |
# | 6 | Violet | alice@example.com |
# +-------------+---------+---------------------+
# 输出：
# +-------------+---------+---------------------+
# | customer_id | name | email |
# +-------------+---------+---------------------+
# | 1 | Ella | emily@example.com |
# | 2 | David | michael@example.com |
# | 3 | Zachary | sarah@example.com |
# | 4 | Alice | john@example.com |
# | 6 | Violet | alice@example.com |
# +-------------+---------+---------------------+
# 解释：
# Alice (customer_id = 4) 和 Finn (customer_id = 5) 都使用 john@example.com，因此只保留该邮箱地址的第一次出现。
#
# 【算法思路】
# 题目要求根据 email 列删除重复行，并仅保留第一次出现的记录。
# 调用 pandas 的 drop_duplicates(subset=['email'])，其默认参数 keep='first' 恰好保留首次出现的行。
#
# 【图示推演】
# 输入：(4, Alice, john@example.com), (5, Finn, john@example.com)
# 按 subset=['email'] 检查重复，保留首次出现的 (4, Alice, john@example.com)
# 删除后续重复行 (5, Finn, john@example.com)
#
# 【复杂度分析】
# - 时间复杂度：O(n)，内部通过哈希表检测重复 email。
# - 空间复杂度：O(n)，存储已出现的 email 集合及去重后的 DataFrame。
# ============================================================================

import pandas as pd


def dropDuplicateEmails(customers: pd.DataFrame) -> pd.DataFrame:
    # 按 email 列去重，默认保留第一次出现的记录
    return customers.drop_duplicates(subset=['email'])
