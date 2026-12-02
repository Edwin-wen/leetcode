# ============================================================================
# 196. 删除重复的电子邮箱 - 方法一：分组保留最小 id 后删除
#
# 【算法思路】
# 题目要求原地删除 Person 表中的重复邮箱，同一邮箱仅保留 id 最小的一行。
# 先按 email 分组求出每组应保留的 MIN(id)，再删除 id NOT IN 该集合的所有行。
# 注意在 MySQL 中不能直接在 DELETE 的子查询里查询目标表本身，因此需通过 (SELECT * FROM Person) AS p 派生表绕过同表更新限制。
#
# 【图示推演】
# Person：[(1, john@example.com), (2, bob@example.com), (3, john@example.com)]
# 按 email 分组求 MIN(id)：
#   john@example.com -> min_id = 1
#   bob@example.com  -> min_id = 2
# 删除 id NOT IN {1, 2} -> 删掉 (3, john@example.com)
#
# 【复杂度分析】
# - 时间复杂度：O(n) 或 O(n log n)，取决于分组聚合及排序╱哈希实现（n 为表行数）。
# - 空间复杂度：O(n)，派生表或分组去重缓存占用线性空间。
#
# 【语言实现说明】
# Python 实现基于 Pandas DataFrame，通过先按 id 升序排序再以 keep=「first」 原地去重，保留每个邮箱 id 最小的第一条记录。
# ============================================================================

import pandas as pd


# Modify Person in place
def delete_duplicate_emails(person: pd.DataFrame) -> None:
    # Sort the rows based on id (Ascending order)
    # 先按 id 升序原地排序，确保同一邮箱中 id 最小的行排在最前
    person.sort_values(by="id", ascending=True, inplace=True)
    # Drop the duplicates based on email.
    # 按 email 原地去重并保留首行（即最小 id 记录）
    person.drop_duplicates(subset="email", keep="first", inplace=True)
