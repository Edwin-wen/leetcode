# ============================================================================
# 3465. 查找具有有效序列号的产品 - 方法一：正则匹配
# 【算法思路】
# 1. 有效序列号需区分大小写以 SN 开头，紧跟 4 位数字、连字符「-」以及另外 4 位数字，且作为独立词元出现。
# 2. 使用带词边界的正则表达式匹配 description 字段，筛选出符合条件的记录后按 product_id 升序排列。
# 【图示推演】
# 正则模式：词边界 + SN + [0-9]{4} + - + [0-9]{4} + 词边界
#   「...with SN1234-5678 inside」 -> 匹配成功
#   「...with sn1234-5678 inside」 -> 大小写不符，过滤
#   「...with SN1234-56789 inside」-> 末尾多一位无词边界，过滤
# 【复杂度分析】
# 时间复杂度：O(N * L + N log N)，N 为行数、L 为描述平均长度；空间复杂度：O(N)。
# ============================================================================

import pandas as pd


def find_valid_serial_products(products: pd.DataFrame) -> pd.DataFrame:
    # 定义区分大小写且带词边界的有效序列号正则
    valid_pattern = r"\bSN[0-9]{4}-[0-9]{4}\b"
    valid_products = products[
        # 使用正则筛选描述中包含有效序列号的产品行
        products["description"].str.contains(valid_pattern, regex=True)
    ]
    # 按 product_id 升序排序返回结果
    valid_products = valid_products.sort_values(by="product_id")
    return valid_products
