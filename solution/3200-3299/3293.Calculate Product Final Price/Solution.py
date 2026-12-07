# ============================================================================
# 3293. 计算产品最终价格 - 方法一：左连接
# 【题目描述】
# 表：Products
#
# +------------+---------+
# | Column Name| Type |
# +------------+---------+
# | product_id | int |
# | category | varchar |
# | price | decimal |
# +------------+---------+
# product_id 是这张表的唯一主键。
# 每一行包含产品的 ID，分类以及价格。
#
# 表：Discounts
#
# +------------+---------+
# | Column Name| Type |
# +------------+---------+
# | category | varchar |
# | discount | int |
# +------------+---------+
# category 是这张表的主键。
# 每一行包含有一个产品分类和该分类的折扣百分比（值的范围从 0 到 100）。
#
# 编写一个解决方案来找到每个产品使用 分类折扣 后的 最终价格。如果一个产品分类 没有关联的折扣，它的价格保持 不变。
#
# 返回结果表以 product_id 升序 排序。
#
# 结果格式如下所示。
#
# 示例：
#
# 输入：
#
# Products 表：
#
# +------------+-------------+-------+
# | product_id | category | price |
# +------------+-------------+-------+
# | 1 | Electronics | 1000 |
# | 2 | Clothing | 50 |
# | 3 | Electronics | 1200 |
# | 4 | Home | 500 |
# +------------+-------------+-------+
#
# Discounts 表：
#
# +------------+----------+
# | category | discount |
# +------------+----------+
# | Electronics| 10 |
# | Clothing | 20 |
# +------------+----------+
#
# 输出：
#
# +------------+------------+-------------+
# | product_id | final_price| category |
# +------------+------------+-------------+
# | 1 | 900 | Electronics |
# | 2 | 40 | Clothing |
# | 3 | 1080 | Electronics |
# | 4 | 500 | Home |
# +------------+------------+-------------+
#
# 解释：
#
# - 对于产品 1，它属于电器分类，有 10% 的折扣，所以最终价格为 1000 - (10% of 1000) = 900。
#
# - 对于产品 2，它属于衣物分类，有 20% 的折扣，所以最终价格为 50 - (20% of 50) = 40。
#
# - 对于产品 3，它属于电器分类，有 10% 的折扣，所以最终价格为 1200 - (10% of 1200) = 1080。
#
# - 对于产品 4，它属于家具分类，没有可用的折扣，所以最终价格仍是 500。
#
# 结果表以 product_id 升序排序。
#
# 【算法思路】
# 每个产品的最终价格为 price * (100 - discount) / 100，若产品所属分类在 Discounts 表中无记录，则折扣视为 0。
# 以 category 为连接键对 Products 左连接（LEFT JOIN）Discounts，保留所有产品并将缺失折扣填充为 0，计算 final_price 后按 product_id 升序排列。
# 【图示推演】
# Products(product_id, category, price) LEFT JOIN Discounts(category, discount)
# id=1, Electronics, 1000 + discount=10  -> final_price = 1000 * 90 / 100 = 900
# id=2, Clothing,    50   + discount=NULL -> fillna(0) -> final_price = 50
# 最终按 product_id 升序输出 (product_id, final_price, category)
# 【复杂度分析】
# 时间复杂度：O(n log n + m)，其中 n、m 分别为 Products 和 Discounts 表的行数，排序占 O(n log n)。
# 空间复杂度：O(n + m)，用于连接结果表。
# ============================================================================

import pandas as pd


def calculate_final_prices(
    products: pd.DataFrame, discounts: pd.DataFrame
) -> pd.DataFrame:
    # Perform a left join on the 'category' column
    # 按 category 对两表执行左连接，保留无折扣分类的产品
    merged_df = pd.merge(products, discounts, on="category", how="left")

    # Calculate the final price
    # 将缺失折扣填充为 0 后按公式计算最终价格
    merged_df["final_price"] = (
        merged_df["price"] * (100 - merged_df["discount"].fillna(0)) / 100
    )

    # Select the necessary columns and sort by 'product_id'
    # 选取目标列并按 product_id 升序排序
    result_df = merged_df[["product_id", "final_price", "category"]].sort_values(
        "product_id"
    )

    return result_df
