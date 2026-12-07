# ============================================================================
# 1517. 查找拥有有效邮箱的用户 - 方法一：REGEXP 正则匹配
# 【题目描述】
# 表: Users
#
# +---------------+---------+
# | Column Name | Type |
# +---------------+---------+
# | user_id | int |
# | name | varchar |
# | mail | varchar |
# +---------------+---------+
# user_id 是该表的主键（具有唯一值的列）。
# 该表包含了网站已注册用户的信息。有一些电子邮件是无效的。
#
# 编写一个解决方案，以查找具有有效电子邮件的用户。
#
# 一个有效的电子邮件具有前缀名称和域，其中：
#
# - 前缀 名称是一个字符串，可以包含字母（大写或小写），数字，下划线 '_' ，点 '.' 和（或）破折号 '-' 。前缀名称 必须 以字母开头。
#
# - 域 必须是小写的 '@leetcode.com'。
#
# 以任何顺序返回结果表。
#
# 结果的格式如以下示例所示：
#
# 示例 1：
#
# 输入：
# Users 表:
# +---------+-----------+-------------------------+
# | user_id | name | mail |
# +---------+-----------+-------------------------+
# | 1 | Winston | winston@leetcode.com |
# | 2 | Jonathan | jonathanisgreat |
# | 3 | Annabelle | bella-@leetcode.com |
# | 4 | Sally | sally.come@leetcode.com |
# | 5 | Marwan | quarz#2020@leetcode.com |
# | 6 | David | david69@gmail.com |
# | 7 | Shapiro | .shapo@leetcode.com |
# +---------+-----------+-------------------------+
# 输出：
# +---------+-----------+-------------------------+
# | user_id | name | mail |
# +---------+-----------+-------------------------+
# | 1 | Winston | winston@leetcode.com |
# | 3 | Annabelle | bella-@leetcode.com |
# | 4 | Sally | sally.come@leetcode.com |
# +---------+-----------+-------------------------+
# 解释：
# 用户 2 的电子邮件没有域。
# 用户 5 的电子邮件带有不允许的 '#' 符号。
# 用户 6 的电子邮件没有 leetcode 域。
# 用户 7 的电子邮件以点开头。
#
# 【算法思路】
# 有效邮箱要求前缀以大小写字母开头，后续仅含字母、数字、下划线、点号或破折号，且域名严格为小写的 @leetcode.com。
# 构造整串正则表达式 ^[A-Za-z][A-Za-z0-9_.-]*@leetcode.com$ 进行匹配；在 MySQL 中额外用 BINARY LIKE 确保域名严格小写。
# 【图示推演】
# 正则规则拆解：
#   ^[A-Za-z]          -> 前缀首字符必须为字母
#   [A-Za-z0-9_.-]*    -> 前缀其余字符允许字母、数字、_、.、-
#   @leetcode.com$     -> 严格以小写 @leetcode.com 结尾
# 示例检查: 「winston@leetcode.com」 匹配；「.a@leetcode.com」 首字符非字母不匹配。
# 【复杂度分析】
# 时间复杂度：O(N * L)，N 为用户记录数，L 为邮箱平均长度。
# 空间复杂度：O(1)（Pandas 过滤掩码需 O(N) 额外空间）。
# ============================================================================

import pandas as pd


def valid_emails(users: pd.DataFrame) -> pd.DataFrame:
    # 定义有效邮箱的整串正则表达式（严格区分大小写）
    pattern = r"^[A-Za-z][A-Za-z0-9_.-]*@leetcode\.com$"
    # 对 mail 列执行正则匹配生成布尔过滤掩码
    mask = users["mail"].str.match(pattern, flags=0, na=False)
    return users.loc[mask, ["user_id", "name", "mail"]]
