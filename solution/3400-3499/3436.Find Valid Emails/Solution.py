# ============================================================================
# 3436. 查找合法邮箱 - 方法一：正则表达式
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
