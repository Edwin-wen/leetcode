# ============================================================================
# 3564. 季节性销售分析 - 方法一：等值连接 + 分组聚合 + 窗口函数
# 【算法思路】
# 将 sales 与 products 按 product_id 内连接，根据 sale_date 的月份将每条记录映射到四个季节（Winter/Spring/Summer/Fall）。
# 按 (season, category) 分组聚合，计算每个季节各分类的总销量 total_quantity 与总收入 total_revenue = SUM(quantity * price)。
# 在每个季节分区内，按 total_quantity 降序、total_revenue 降序、category 升序排名，筛选排名第一的分类，最后按 season 升序返回。
# 【图示推演】
# 1. 连接并映射季节：2023-01-15 -> Winter, category='Apparel', qty=10, rev=200
# 2. 按 (season, category) 聚合：得到每个季节各分类的 (total_quantity, total_revenue)
# 3. 窗口排名 RANK() OVER (PARTITION BY season ORDER BY qty DESC, rev DESC, category ASC) 取 rk = 1
# 【复杂度分析】
# 时间复杂度：O(N log N)，其中 N 为销售记录数，主要开销在分组聚合与窗口排序。
# 空间复杂度：O(N)，用于存储连接与聚合后的中间表。
# ============================================================================

import pandas as pd


def seasonal_sales_analysis(
    products: pd.DataFrame, sales: pd.DataFrame
) -> pd.DataFrame:
    # 连接销售表与商品表，并按月份映射所属季节
    df = sales.merge(products, on="product_id")
    month_to_season = {
        12: "Winter",
        1: "Winter",
        2: "Winter",
        3: "Spring",
        4: "Spring",
        5: "Spring",
        6: "Summer",
        7: "Summer",
        8: "Summer",
        9: "Fall",
        10: "Fall",
        11: "Fall",
    }
    df["season"] = df["sale_date"].dt.month.map(month_to_season)
    # 按 (season, category) 分组计算总销量与总收入
    seasonal_sales = df.groupby(["season", "category"], as_index=False).agg(
        total_quantity=("quantity", "sum"),
        total_revenue=("quantity", lambda x: (x * df.loc[x.index, "price"]).sum()),
    )
    # 按销量降序、收入降序、类别升序排序后在各季节内编号取第 1 名
    seasonal_sales["rk"] = (
        seasonal_sales.sort_values(
            ["season", "total_quantity", "total_revenue", "category"],
            ascending=[True, False, False, True],
        )
        .groupby("season")
        .cumcount()
        + 1
    )
    result = seasonal_sales[seasonal_sales["rk"] == 1].copy()
    return result[
        ["season", "category", "total_quantity", "total_revenue"]
    ].sort_values("season")
