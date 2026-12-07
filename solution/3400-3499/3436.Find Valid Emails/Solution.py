# ============================================================================
# 3436. 查找合法邮箱 - 方法一：正则表达式
#
# 【题目描述】
# 表：Users
#
# +-----------------+---------+
# | Column Name | Type |
# +-----------------+---------+
# | user_id | int |
# | email | varchar |
# +-----------------+---------+
# (user_id) 是这张表的唯一主键。
# 每一行包含用户的唯一 ID 和邮箱地址。
#
# 编写一个解决方案来查找所有 合法邮箱地址。一个合法的邮箱地址符合下述条件：
#
# - 只包含一个 @ 符号。
#
# - 以 .com 结尾。
#
# - @ 符号前面的部分只包含 字母数字 字符和 下划线。
#
# - @ 符号后面与 .com 前面的部分 包含 只有字母 的域名。
#
# 返回结果表以 user_id 升序 排序。
#
# 示例：
#
# 输入：
#
# Users 表：
#
# +---------+---------------------+
# | user_id | email |
# +---------+---------------------+
# | 1 | alice@example.com |
# | 2 | bob_at_example.com |
# | 3 | charlie@example.net |
# | 4 | david@domain.com |
# | 5 | eve@invalid |
# +---------+---------------------+
#
# 输出：
#
# +---------+-------------------+
# | user_id | email |
# +---------+-------------------+
# | 1 | alice@example.com |
# | 4 | david@domain.com |
# +---------+-------------------+
#
# 解释：
#
# - alice@example.com 是合法的因为它包含一个 @，alice 是只有字母数字的，并且 example.com 以字母开始并以 .com 结束。
#
# - bob_at_example.com 是不合法的因为它包含下划线但没有 @。
#
# - charlie@example.net 是不合法的因为域名没有以 .com 结尾。
#
# - david@domain.com 是合法的因为它满足所有条件。
#
# - eve@invalid 是不合法的因为域名没有以 .com 结尾。
#
# 结果表以 user_id 升序排序。
#
# 【算法思路】
# 根据题意，合法邮箱必须整体满足：本地部分仅含字母、数字与下划线，紧接唯一一个 '@'，域名部分仅含英文字母，且以 「.com」 结尾。
# 使用起止锚定的正则表达式 ^[A-Za-z0-9_]+@[A-Za-z]+.com$（点号转义）过滤所有记录，最后按 user_id 升序返回。
#
# 【图示推演】
# 正则匹配示例:
#   「alice@example.com」   -> 符合本地+域名+.com -> 保留
#   「bob_at_example.com」  -> 缺少 '@' -> 过滤
#   「charlie@example.net」 -> 非 .com 结尾 -> 过滤
#   「david@domain.com」    -> 符合 -> 保留
#
# 【复杂度分析】
# 时间复杂度：O(N * L + N log N)，其中 N 为记录数，L 为邮箱平均长度。
# 空间复杂度：O(N)，用于存储过滤和排序后的结果。
# ============================================================================

import pandas as pd


def find_valid_emails(users: pd.DataFrame) -> pd.DataFrame:
    # 构造锚定整串的邮箱正则表达式，筛选合法记录
    email_pattern = r"^[A-Za-z0-9_]+@[A-Za-z]+\.com$"
    valid_emails = users[users["email"].str.match(email_pattern)]
    # 按 user_id 升序排序并返回
    valid_emails = valid_emails.sort_values(by="user_id")
    return valid_emails
