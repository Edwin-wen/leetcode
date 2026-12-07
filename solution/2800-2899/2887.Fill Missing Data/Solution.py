# ============================================================================
# 2887. 填充缺失值 - 方法一：指定列填充
#
# 【题目描述】
# DataFrame products
# +-------------+--------+
# | Column Name | Type |
# +-------------+--------+
# | name | object |
# | quantity | int |
# | price | int |
# +-------------+--------+
#
# 编写一个解决方案，在 quantity 列中将缺失的值填充为 0。
#
# 返回结果如下示例所示。
#
# 示例 1：
#
# 输入：
# +-----------------+----------+-------+
# | name | quantity | price |
# +-----------------+----------+-------+
# | Wristwatch | 32 | 135 |
# | WirelessEarbuds | None | 821 |
# | GolfClubs | None | 9319 |
# | Printer | 849 | 3051 |
# +-----------------+----------+-------+
# 输出：
# +-----------------+----------+-------+
# | name | quantity | price |
# +-----------------+----------+-------+
# | Wristwatch | 32 | 135 |
# | WirelessEarbuds | 0 | 821 |
# | GolfClubs | 0 | 9319 |
# | Printer | 849 | 3051 |
# +-----------------+----------+-------+
# 解释：
# Toaster 和 Headphones 的数量被填充为 0。
#
# 【算法思路】
# 题目要求仅将 products 表中 quantity 列的缺失值填充为 0，其余列保持不变。
# 对 quantity 列调用 fillna(0) 并将结果赋回原列即可。
#
# 【图示推演】
# 输入：quantity = [32, None, None, 849]
# 执行 products['quantity'].fillna(0)
# 输出：quantity = [32, 0, 0, 849]
#
# 【复杂度分析】
# - 时间复杂度：O(n)，n 为商品表行数，扫描 quantity 列并替换缺失值。
# - 空间复杂度：O(n)，生成填充后的新列。
# ============================================================================

import pandas as pd


def fillMissingValues(products: pd.DataFrame) -> pd.DataFrame:
    # 仅对 quantity 列调用 fillna(0)，将缺失值替换为 0
    products['quantity'] = products['quantity'].fillna(0)
    return products
