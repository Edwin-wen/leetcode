# ============================================================================
# 3465. 查找具有有效序列号的产品 - 方法一：正则匹配
# 【题目描述】
# 表：products
#
# +--------------+------------+
# | Column Name | Type |
# +--------------+------------+
# | product_id | int |
# | product_name | varchar |
# | description | varchar |
# +--------------+------------+
# (product_id) 是这张表的唯一主键。
# 这张表的每一行表示一个产品的唯一 ID，名字和描述。
#
# 编写一个解决方案来找到所有描述中 包含一个有效序列号 模式的产品。一个有效序列号符合下述规则：
#
# - 以 SN 字母开头（区分大小写）。
#
# - 后面有恰好 4 位数字。
#
# - 接着是一个短横（-）， 短横后面还有另一组 4 位数字
#
# - 序列号必须在描述内（可能不在描述的开头）
#
# 返回结果表以 product_id 升序 排序。
#
# 结果格式如下所示。
#
# 示例：
#
# 输入：
#
# products 表：
#
# +------------+--------------+------------------------------------------------------+
# | product_id | product_name | description |
# +------------+--------------+------------------------------------------------------+
# | 1 | Widget A | This is a sample product with SN1234-5678 |
# | 2 | Widget B | A product with serial SN9876-1234 in the description |
# | 3 | Widget C | Product SN1234-56789 is available now |
# | 4 | Widget D | No serial number here |
# | 5 | Widget E | Check out SN4321-8765 in this description |
# +------------+--------------+------------------------------------------------------+
#
# 输出：
#
# +------------+--------------+------------------------------------------------------+
# | product_id | product_name | description |
# +------------+--------------+------------------------------------------------------+
# | 1 | Widget A | This is a sample product with SN1234-5678 |
# | 2 | Widget B | A product with serial SN9876-1234 in the description |
# | 5 | Widget E | Check out SN4321-8765 in this description |
# +------------+--------------+------------------------------------------------------+
#
# 解释：
#
# - 产品 1：有效的序列号 SN1234-5678
#
# - 产品 2：有效的序列号 SN9876-1234
#
# - 产品 3：无效的序列号 SN1234-56789（短横后包含 5 位数字）
#
# - 产品 4：描述中没有序列号
#
# - 产品 5：有效的序列号 SN4321-8765
#
# 结果表以 product_id 升序排序。
#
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
