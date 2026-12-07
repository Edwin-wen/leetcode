# ============================================================================
# 2888. 重塑数据：连结 - 方法一：纵向拼接 DataFrame
#
# 【题目描述】
# DataFrame df1
# +-------------+--------+
# | Column Name | Type |
# +-------------+--------+
# | student_id | int |
# | name | object |
# | age | int |
# +-------------+--------+
#
# DataFrame df2
# +-------------+--------+
# | Column Name | Type |
# +-------------+--------+
# | student_id | int |
# | name | object |
# | age | int |
# +-------------+--------+
#
# 编写一个解决方案，将两个 DataFrames 垂直 连接成一个 DataFrame。
#
# 结果格式如下示例所示。
#
# 示例 1：
#
# 输入：
# df1
# +------------+---------+-----+
# | student_id | name | age |
# +------------+---------+-----+
# | 1 | Mason | 8 |
# | 2 | Ava | 6 |
# | 3 | Taylor | 15 |
# | 4 | Georgia | 17 |
# +------------+---------+-----+
# df2
# +------------+------+-----+
# | student_id | name | age |
# +------------+------+-----+
# | 5 | Leo | 7 |
# | 6 | Alex | 7 |
# +------------+------+-----+
# 输出：
# +------------+---------+-----+
# | student_id | name | age |
# +------------+---------+-----+
# | 1 | Mason | 8 |
# | 2 | Ava | 6 |
# | 3 | Taylor | 15 |
# | 4 | Georgia | 17 |
# | 5 | Leo | 7 |
# | 6 | Alex | 7 |
# +------------+---------+-----+
# 解释：
# 两个 DataFrame 被垂直堆叠，它们的行被合并。
#
# 【算法思路】
# 两张表 df1 和 df2 具有完全相同的列结构，需要垂直（按行）拼接成一张表。
# 调用 pd.concat([df1, df2], ignore_index=True) 纵向合并，并重新生成连续行索引。
#
# 【图示推演】
# df1: 4 行 (student_id 1..4)
# df2: 2 行 (student_id 5..6)
# pd.concat([df1, df2], ignore_index=True) -> 6 行连续索引 0..5
#
# 【复杂度分析】
# - 时间复杂度：O(n1 + n2)，n1、n2 分别为两表行数。
# - 空间复杂度：O(n1 + n2)，存储拼接后的新 DataFrame。
# ============================================================================

import pandas as pd


def concatenateTables(df1: pd.DataFrame, df2: pd.DataFrame) -> pd.DataFrame:
    # 纵向拼接 df1 与 df2，并通过 ignore_index=True 重置行索引
    return pd.concat([df1, df2], ignore_index=True)
