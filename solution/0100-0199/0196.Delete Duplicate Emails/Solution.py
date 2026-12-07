# ============================================================================
# 196. 删除重复的电子邮箱 - 方法一：分组保留最小 id 后删除
#
# 【题目描述】
# 表: Person
#
# +-------------+---------+
# | Column Name | Type |
# +-------------+---------+
# | id | int |
# | email | varchar |
# +-------------+---------+
# id 是该表的主键列(具有唯一值的列)。
# 该表的每一行包含一封电子邮件。电子邮件将不包含大写字母。
#
# 编写解决方案 删除 所有重复的电子邮件，只保留一个具有最小 id 的唯一电子邮件。
#
# （对于 SQL 用户，请注意你应该编写一个 DELETE 语句而不是 SELECT 语句。）
#
# （对于 Pandas 用户，请注意你应该直接修改 Person 表。）
#
# 运行脚本后，显示的答案是 Person 表。驱动程序将首先编译并运行您的代码片段，然后再显示 Person 表。Person 表的最终顺序 无关紧要 。
#
# 返回结果格式如下示例所示。
#
# 示例 1:
#
# 输入:
# Person 表:
# +----+------------------+
# | id | email |
# +----+------------------+
# | 1 | john@example.com |
# | 2 | bob@example.com |
# | 3 | john@example.com |
# +----+------------------+
# 输出:
# +----+------------------+
# | id | email |
# +----+------------------+
# | 1 | john@example.com |
# | 2 | bob@example.com |
# +----+------------------+
# 解释: john@example.com重复两次。我们保留最小的Id = 1。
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
