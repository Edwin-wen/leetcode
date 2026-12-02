# ============================================================================
# 1757. 可回收且低脂的产品 - 方法一：条件筛选
#
# 【算法思路】
# 题目要求找出同时满足「低脂」和「可回收」两个条件的产品编号。
# 直接对 Products 表按 low_fats = 'Y' 且 recyclable = 'Y' 进行布尔过滤，最后投影输出 product_id 列即可。
#
# 【图示推演】
# 输入 Products：
#   product_id=0: low_fats='Y', recyclable='N' -> 过滤掉
#   product_id=1: low_fats='Y', recyclable='Y' -> 保留
#   product_id=3: low_fats='Y', recyclable='Y' -> 保留
# 最终输出 product_id: [1, 3]
#
# 【复杂度分析】
# 时间复杂度：O(n)，全表扫描一次所有记录（若有复合索引可进一步加速）。
# 空间复杂度：O(1) 额外空间（不计返回结果集）。
# ============================================================================

import pandas as pd


def find_products(products: pd.DataFrame) -> pd.DataFrame:
    # 使用布尔索引筛选同时满足低脂且可回收的行
    rs = products[(products["low_fats"] == "Y") & (products["recyclable"] == "Y")]
    # 仅投影保留 product_id 列作为返回 DataFrame
    rs = rs[["product_id"]]
    return rs
