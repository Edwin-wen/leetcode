# ============================================================================
# 2878. 获取 DataFrame 的大小 - 方法一：使用 shape 属性
#
# 【题目描述】
# DataFrame players:
# +-------------+--------+
# | Column Name | Type |
# +-------------+--------+
# | player_id | int |
# | name | object |
# | age | int |
# | position | object |
# | ... | ... |
# +-------------+--------+
#
# 编写一个解决方案，计算并显示 players 的 行数和列数。
#
# 将结果返回为一个数组：
#
# [number of rows, number of columns]
#
# 返回结果格式如下示例所示。
#
# 示例 1：
#
# 输入：
# +-----------+----------+-----+-------------+--------------------+
# | player_id | name | age | position | team |
# +-----------+----------+-----+-------------+--------------------+
# | 846 | Mason | 21 | Forward | RealMadrid |
# | 749 | Riley | 30 | Winger | Barcelona |
# | 155 | Bob | 28 | Striker | ManchesterUnited |
# | 583 | Isabella | 32 | Goalkeeper | Liverpool |
# | 388 | Zachary | 24 | Midfielder | BayernMunich |
# | 883 | Ava | 23 | Defender | Chelsea |
# | 355 | Violet | 18 | Striker | Juventus |
# | 247 | Thomas | 27 | Striker | ParisSaint-Germain |
# | 761 | Jack | 33 | Midfielder | ManchesterCity |
# | 642 | Charlie | 36 | Center-back | Arsenal |
# +-----------+----------+-----+-------------+--------------------+
# 输出：
# [10, 5]
# 解释：
# 这个 DataFrame 包含 10 行和 5 列。
#
# 【算法思路】
# pandas DataFrame 的 shape 属性直接返回二元组 (行数, 列数)。
# 将其转换为 Python 列表 list(players.shape) 即可满足返回格式要求。
#
# 【图示推演】
# 输入 DataFrame players（假设 10 行 5 列）
# players.shape  -> (10, 5)
# list(...)      -> [10, 5]
#
# 【复杂度分析】
# - 时间复杂度：O(1)，shape 属性直接读取元数据。
# - 空间复杂度：O(1)，仅返回长度为 2 的列表。
# ============================================================================

import pandas as pd


def getDataframeSize(players: pd.DataFrame) -> list[int]:
    # 读取 DataFrame 的 shape 元组 (行数, 列数) 并转为列表返回
    return list(players.shape)
