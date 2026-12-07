# ============================================================================
# 178. 分数排名 - 方法一：使用窗口函数 DENSE_RANK()
#
# 【题目描述】
# 表: Scores
#
# +-------------+---------+
# | Column Name | Type |
# +-------------+---------+
# | id | int |
# | score | decimal |
# +-------------+---------+
# id 是该表的主键（有不同值的列）。
# 该表的每一行都包含了一场比赛的分数。Score 是一个有两位小数点的浮点值。
#
# 编写一个解决方案来查询分数的排名。排名按以下规则计算:
#
# - 分数应按从高到低排列。
#
# - 如果两个分数相等，那么两个分数的排名应该相同。
#
# - 在排名相同的分数后，排名数应该是下一个连续的整数。换句话说，排名之间不应该有空缺的数字。
#
# 按 score 降序返回结果表。
#
# 查询结果格式如下所示。
#
# 示例 1:
#
# 输入:
# Scores 表:
# +----+-------+
# | id | score |
# +----+-------+
# | 1 | 3.50 |
# | 2 | 3.65 |
# | 3 | 4.00 |
# | 4 | 3.85 |
# | 5 | 4.00 |
# | 6 | 3.65 |
# +----+-------+
# 输出:
# +-------+------+
# | score | rank |
# +-------+------+
# | 4.00 | 1 |
# | 4.00 | 1 |
# | 3.85 | 2 |
# | 3.65 | 3 |
# | 3.65 | 3 |
# | 3.50 | 4 |
# +-------+------+
#
# 【算法思路】
# 题目要求按分数从高到低排名，相同分数获得相同名次，且相邻不同分数的名次必须连续不跳号。
# 这正是稠密排名函数 DENSE_RANK() 的定义（区别于会跳号的 RANK() 和拆散并列的 ROW_NUMBER()）。
# 直接使用 DENSE_RANK() OVER (ORDER BY score DESC) 即可同时完成降序排列与连续并列排名。
#
# 【图示推演】
# Scores = [4.00, 4.00, 3.85, 3.65, 3.65, 3.50]
#   score=4.00 -> rank=1 | score=4.00 -> rank=1
#   score=3.85 -> rank=2 | score=3.65 -> rank=3
#   score=3.65 -> rank=3 | score=3.50 -> rank=4
#
# 【复杂度分析】
# 时间复杂度：O(n log n)，按 score 降序排序计算窗口排名。
# 空间复杂度：O(n)，窗口排序所需的缓冲空间。
#
# 【语言实现说明】
# Pandas 使用 rank(method='dense', ascending=False) 计算稠密降序排名，并显式按 score 降序输出。
# ============================================================================

import pandas as pd


def order_scores(scores: pd.DataFrame) -> pd.DataFrame:
    # Use the rank method to assign ranks to the scores in descending order with no gaps
    # 使用 method='dense' 实现相同分数同名且名次不跳号的降序排名
    scores["rank"] = scores["score"].rank(method="dense", ascending=False)

    # Drop id column & Sort the DataFrame by score in descending order
    # 删去 id 列并确保输出按 score 降序排列
    result_df = scores.drop("id", axis=1).sort_values(by="score", ascending=False)

    return result_df
