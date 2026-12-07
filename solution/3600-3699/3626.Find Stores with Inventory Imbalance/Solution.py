# ============================================================================
# 3626. 查找库存不平衡的店铺 - 方法一：窗口函数 + 连接
# 【题目描述】
# 表：stores
#
# +-------------+---------+
# | Column Name | Type |
# +-------------+---------+
# | store_id | int |
# | store_name | varchar |
# | location | varchar |
# +-------------+---------+
# store_id 是这张表的唯一主键。
# 每一行包含有关商店及其位置的信息。
#
# 表：inventory
#
# +-------------+---------+
# | Column Name | Type |
# +-------------+---------+
# | inventory_id| int |
# | store_id | int |
# | product_name| varchar |
# | quantity | int |
# | price | decimal |
# +-------------+---------+
# inventory_id 是这张表的唯一主键。
# 每一行代表特定商店中某一特定产品的库存情况。
#
# 编写一个解决方案来查找库存不平衡的商店 - 即最贵商品的库存比最便宜商品少的商店。
#
# - 对于每个商店，识别 最贵的商品（最高价格）及其数量，如果有多个最贵的商品则选取数量最多的一个。
#
# - 对于每个商店，识别 最便宜的商品（最低价格）及其数量，如果有多个最便宜的物品则选取数量最多的一个。
#
# - 如果最贵商品的数量 少于 最便宜商品的数量，则商店存在库存不平衡。
#
# - 按（最便宜商品的数量/最贵商品的数量）计算 不平衡比。
#
# - 不平衡比 舍入到 2 位 小数
#
# - 结果只包含 至少有 3 个不同商品 的店铺
#
# 返回结果表以不平衡比率降序排列，然后按商店名称升序排列。
#
# 结果格式如下所示。
#
# 示例：
#
# 输入：
#
# stores 表：
#
# +----------+----------------+-------------+
# | store_id | store_name | location |
# +----------+----------------+-------------+
# | 1 | Downtown Tech | New York |
# | 2 | Suburb Mall | Chicago |
# | 3 | City Center | Los Angeles |
# | 4 | Corner Shop | Miami |
# | 5 | Plaza Store | Seattle |
# +----------+----------------+-------------+
#
# inventory 表：
#
# +--------------+----------+--------------+----------+--------+
# | inventory_id | store_id | product_name | quantity | price |
# +--------------+----------+--------------+----------+--------+
# | 1 | 1 | Laptop | 5 | 999.99 |
# | 2 | 1 | Mouse | 50 | 19.99 |
# | 3 | 1 | Keyboard | 25 | 79.99 |
# | 4 | 1 | Monitor | 15 | 299.99 |
# | 5 | 2 | Phone | 3 | 699.99 |
# | 6 | 2 | Charger | 100 | 25.99 |
# | 7 | 2 | Case | 75 | 15.99 |
# | 8 | 2 | Headphones | 20 | 149.99 |
# | 9 | 3 | Tablet | 2 | 499.99 |
# | 10 | 3 | Stylus | 80 | 29.99 |
# | 11 | 3 | Cover | 60 | 39.99 |
# | 12 | 4 | Watch | 10 | 299.99 |
# | 13 | 4 | Band | 25 | 49.99 |
# | 14 | 5 | Camera | 8 | 599.99 |
# | 15 | 5 | Lens | 12 | 199.99 |
# +--------------+----------+--------------+----------+--------+
#
# 输出：
#
# +----------+----------------+-------------+------------------+--------------------+------------------+
# | store_id | store_name | location | most_exp_product | cheapest_product | imbalance_ratio |
# +----------+----------------+-------------+------------------+--------------------+------------------+
# | 3 | City Center | Los Angeles | Tablet | Stylus | 40.00 |
# | 2 | Suburb Mall | Chicago | Phone | Case | 25.00 |
# | 1 | Downtown Tech | New York | Laptop | Mouse | 10.00 |
# +----------+----------------+-------------+------------------+--------------------+------------------+
#
# 解释：
#
# - Downtown Tech (store_id = 1)：
#
# - 最贵的商品：笔记本（$999.99）数量为 5
#
# - 最便宜的商品：鼠标（$19.99）数量为 50
#
# - 库存不平衡：5 < 50（贵的商品的库存更少）
#
# - 不平衡比：50 / 5 = 10.00
#
# - 有 4 件商品（≥ 3），所以满足要求
#
# - Suburb Mall (store_id = 2)：
#
# - 最贵的商品：手机（$699.99）数量为 3
#
# - 最便宜的商品：保护壳（$15.99）数量为75
#
# - 库存不平衡：3 < 75（贵的商品的库存更少）
#
# - 不平衡比：75 / 3 = 25.00
#
# - 有 4 件商品（≥ 3），所以满足要求
#
# - City Center (store_id = 3)：
#
# - 最贵的商品：平板电脑（$499.99）数量为 2
#
# - 最便宜的商品：触控笔（$29.99）数量为 80
#
# - 不平衡比：2 < 80（贵的商品的库存更少）
#
# - 不平衡比：80 / 2 = 40.00
#
# - 有 3 件商品（≥ 3），所以满足要求
#
# - 未包含的商店：
#
# - Corner Shop（store_id = 4）：只有两件商品（手表，手环）- 不满足最少 3 件商品的要求
#
# - Plaza Store（store_id = 5）：只有两件商品（相机，镜头）- 不满足最少 3 件商品的要求
#
# 结果表按不平衡比降序排序，然后以商店名升序排序。
#
# 【算法思路】
# 利用窗口函数按 store_id 分组：分别按价格降序、数量降序排名得到每店最贵商品（rk1 = 1），按价格升序、数量降序排名得到每店最便宜商品（rk2 = 1），并统计每店商品总数 cnt。
# 筛选 cnt >= 3 的店铺，将最贵商品表与最便宜商品表按 store_id 连接且满足最贵商品库存严格小于最便宜商品库存，计算四舍五入到两位小数的不平衡比，再连接 stores 表并按要求排序。
# 【图示推演】
# inventory 按 store_id 分区：
#   rk1 = RANK() OVER (PARTITION BY store_id ORDER BY price DESC, quantity DESC) -> 最贵商品 P1(cnt>=3)
#   rk2 = RANK() OVER (PARTITION BY store_id ORDER BY price ASC, quantity DESC)  -> 最便宜商品 P2
#   P1 JOIN P2 (p1.quantity < p2.quantity) JOIN stores -> 计算 ROUND(p2.quantity / p1.quantity, 2)
# 【复杂度分析】
# 时间复杂度：O(n log n)，主要由窗口函数排序和最终结果排序决定；空间复杂度：O(n)，用于存储中间结果集。
#
# 【语言实现说明】
# Pandas 实现：通过 value_counts 筛选商品数 >= 3 的店铺，再用 sort_values + groupby().first() 替代 SQL 窗口函数分别取出最贵与最便宜商品并合并计算。
# ============================================================================

import pandas as pd


def find_inventory_imbalance(
    stores: pd.DataFrame, inventory: pd.DataFrame
) -> pd.DataFrame:
    # Step 1: Identify stores with at least 3 products
    store_counts = inventory["store_id"].value_counts()
    # 筛选商品种类不少于 3 种的有效店铺
    valid_stores = store_counts[store_counts >= 3].index

    # Step 2: Find most expensive product for each valid store
    # Sort by price (descending) then quantity (descending) and take first record per store
    most_expensive = (
        inventory[inventory["store_id"].isin(valid_stores)]
        # 按价格降序、数量降序排序后取每店首条，得到最贵商品
        .sort_values(["store_id", "price", "quantity"], ascending=[True, False, False])
        .groupby("store_id")
        .first()
        .reset_index()
    )

    # Step 3: Find cheapest product for each store
    # Sort by price (ascending) then quantity (descending) and take first record per store
    cheapest = (
        inventory.sort_values(
            # 按价格升序、数量降序排序后取每店首条，得到最便宜商品
            ["store_id", "price", "quantity"], ascending=[True, True, False]
        )
        .groupby("store_id")
        .first()
        .reset_index()
    )

    # Step 4: Merge the two datasets on store_id
    merged = pd.merge(
        most_expensive, cheapest, on="store_id", suffixes=("_most", "_cheap")
    )

    # Step 5: Filter for cases where cheapest product has higher quantity than most expensive
    # 过滤出最贵商品库存严格少于最便宜商品库存的店铺
    result = merged[merged["quantity_most"] < merged["quantity_cheap"]].copy()

    # Step 6: Calculate imbalance ratio (cheapest quantity / most expensive quantity)
    result["imbalance_ratio"] = (
        result["quantity_cheap"] / result["quantity_most"]
    ).round(2)

    # Step 7: Merge with store information to get store names and locations
    result = pd.merge(result, stores, on="store_id")

    # Step 8: Select and rename columns for final output
    result = result[
        [
            "store_id",
            "store_name",
            "location",
            "product_name_most",
            "product_name_cheap",
            "imbalance_ratio",
        ]
    ].rename(
        columns={
            "product_name_most": "most_exp_product",
            "product_name_cheap": "cheapest_product",
        }
    )

    # Step 9: Sort by imbalance ratio (descending) then store name (ascending)
    result = result.sort_values(
        ["imbalance_ratio", "store_name"], ascending=[False, True]
    ).reset_index(drop=True)

    return result
