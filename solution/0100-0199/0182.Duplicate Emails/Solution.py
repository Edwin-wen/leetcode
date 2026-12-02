# ============================================================================
# 182. 查找重复的电子邮箱 - 方法一：分组统计
#
# 【算法思路】
# 题目要求找出在 Person 表中出现次数超过 1 次的所有电子邮箱，且同一重复邮箱只返回一次。
# 按 email 字段分组（GROUP BY email）后，每个分组代表一个唯一邮箱，使用 HAVING COUNT(1) > 1 即可过滤出出现次数至少为 2 的邮箱。
#
# 【图示推演】
# Person：[(1, a@b.com), (2, c@d.com), (3, a@b.com)]
# 按 email 分组计数：
#   组「a@b.com」-> count = 2 (> 1，保留)
#   组「c@d.com」-> count = 1 (<= 1，过滤)
# 最终输出：[a@b.com]
#
# 【复杂度分析】
# - 时间复杂度：O(n)，分组哈希或排序聚合扫描全表一次（n 为表行数）。
# - 空间复杂度：O(n)，用于存储分组计数哈希表。
#
# 【语言实现说明】
# Python 实现借助 Pandas 的 duplicated(subset=「email」) 识别重复出现的邮箱行，再使用 drop_duplicates() 去重，语义等价于统计出现次数大于 1。
# ============================================================================

import pandas as pd


def duplicate_emails(person: pd.DataFrame) -> pd.DataFrame:
    results = pd.DataFrame()

    # 利用 duplicated 筛选出非首次出现的重复邮箱行，并只保留 email 列
    results = person.loc[person.duplicated(subset=["email"]), ["email"]]

    # 若某邮箱出现 3 次及以上会产生多条重复标记，需再去重保证每个邮箱只返回一次
    return results.drop_duplicates()
