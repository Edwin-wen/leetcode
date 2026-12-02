# ============================================================================
# 1715. 苹果和橘子的个数 - 方法一：左连接 + 空值处理求和
#
# 【算法思路】
# 每个大箱子 (Boxes) 可能装有一个小盒子 (Chests)，也可能 chest_id 为空；总果数等于所有大箱子与对应小盒子果数之和。
# 以 Boxes 为左表、Chests 为右表，按 chest_id 执行左连接（LEFT JOIN），保留所有大箱子记录。
# 将连接后可能出现的空值（NULL / NaN）填充为 0，分别对苹果列和橘子列求和即可得到单行汇总结果。
#
# 【图示推演】
# Boxes 左连接 Chests (ON chest_id)：
#   box_id | chest_id | b.apple | c.apple | 合计苹果
#   -------+----------+---------+---------+---------
#     1    |   NULL   |    6    |  NULL->0|    6
#     2    |    14    |    4    |    5    |    9
#   最终汇总：SUM(合计苹果) = 15，橘子同理求和
#
# 【复杂度分析】
# - 时间复杂度：O(N + M)，其中 N、M 分别为 Boxes 表和 Chests 表的行数。
# - 空间复杂度：O(N + M)，用于连接结果表的存储与聚合计算。
# ============================================================================

import pandas as pd


def count_apples_and_oranges(boxes: pd.DataFrame, chests: pd.DataFrame) -> pd.DataFrame:
    # 按 chest_id 左连接 Boxes 与 Chests，区分同名列后缀
    merged_df = boxes.merge(
        chests, on="chest_id", how="left", suffixes=("_box", "_chest")
    )
    apple_count = (
        # 将空值填 0 后累加箱子与盒子的苹果总数
        merged_df["apple_count_box"].fillna(0)
        + merged_df["apple_count_chest"].fillna(0)
    ).sum()
    orange_count = (
        # 将空值填 0 后累加箱子与盒子的橘子总数
        merged_df["orange_count_box"].fillna(0)
        + merged_df["orange_count_chest"].fillna(0)
    ).sum()
    # 构造包含汇总结果的单行 DataFrame 返回
    return pd.DataFrame({"apple_count": [apple_count], "orange_count": [orange_count]})
