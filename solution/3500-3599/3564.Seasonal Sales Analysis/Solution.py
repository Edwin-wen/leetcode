# ============================================================================
# 3564. 季节性销售分析 - 方法一：等值连接 + 分组聚合 + 窗口函数
# 【题目描述】
# 表：sales
#
# +---------------+---------+
# | Column Name | Type |
# +---------------+---------+
# | sale_id | int |
# | product_id | int |
# | sale_date | date |
# | quantity | int |
# | price | decimal |
# +---------------+---------+
# sale_id 是这张表的唯一主键。
# 每一行包含一件产品的销售信息，包括 product_id，销售日期，销售数量，以及单价。
#
# 表：products
#
# +---------------+---------+
# | Column Name | Type |
# +---------------+---------+
# | product_id | int |
# | product_name | varchar |
# | category | varchar |
# +---------------+---------+
# product_id 是这张表的唯一主键。
# 每一行包含一件产品的信息，包括它的名字和分类。
#
# 编写一个解决方案来找到每个季节最受欢迎的产品分类。季节定义如下：
#
# - 冬季：十二月，一月，二月
#
# - 春季：三月，四月，五月
#
# - 夏季：六月，七月，八月
#
# - 秋季：九月，十月，十一月
#
# 一个 分类 的 受欢迎度 由某个 季节 的 总销售量 决定。如果有并列，选择总收入最高的类别 (quantity × price)。如果依然并列，返回字典序更小的分类。
#
# 返回结果表以季节 升序 排序。
#
# 结果格式如下所示。
#
# 示例：
#
# 输入：
#
# sales 表：
#
# +---------+------------+------------+----------+-------+
# | sale_id | product_id | sale_date | quantity | price |
# +---------+------------+------------+----------+-------+
# | 1 | 1 | 2023-01-15 | 5 | 10.00 |
# | 2 | 2 | 2023-01-20 | 4 | 15.00 |
# | 3 | 3 | 2023-03-10 | 3 | 18.00 |
# | 4 | 4 | 2023-04-05 | 1 | 20.00 |
# | 5 | 1 | 2023-05-20 | 2 | 10.00 |
# | 6 | 2 | 2023-06-12 | 4 | 15.00 |
# | 7 | 5 | 2023-06-15 | 5 | 12.00 |
# | 8 | 3 | 2023-07-24 | 2 | 18.00 |
# | 9 | 4 | 2023-08-01 | 5 | 20.00 |
# | 10 | 5 | 2023-09-03 | 3 | 12.00 |
# | 11 | 1 | 2023-09-25 | 6 | 10.00 |
# | 12 | 2 | 2023-11-10 | 4 | 15.00 |
# | 13 | 3 | 2023-12-05 | 6 | 18.00 |
# | 14 | 4 | 2023-12-22 | 3 | 20.00 |
# | 15 | 5 | 2024-02-14 | 2 | 12.00 |
# +---------+------------+------------+----------+-------+
#
# products 表：
#
# +------------+-----------------+----------+
# | product_id | product_name | category |
# +------------+-----------------+----------+
# | 1 | Warm Jacket | Apparel |
# | 2 | Designer Jeans | Apparel |
# | 3 | Cutting Board | Kitchen |
# | 4 | Smart Speaker | Tech |
# | 5 | Yoga Mat | Fitness |
# +------------+-----------------+----------+
#
# 输出：
#
# +---------+----------+----------------+---------------+
# | season | category | total_quantity | total_revenue |
# +---------+----------+----------------+---------------+
# | Fall | Apparel | 10 | 120.00 |
# | Spring | Kitchen | 3 | 54.00 |
# | Summer | Tech | 5 | 100.00 |
# | Winter | Apparel | 9 | 110.00 |
# +---------+----------+----------------+---------------+
#
# 解释：
#
# - 秋季（九月，十月，十一月）：
#
# - 服装：售出 10 件商品（在 9 月有 6 件夹克，在 11 月 有 4 条牛仔裤），收入 $120.00（6×$10.00 + 4×$15.00）
#
# - 健身: 9 月售出 3 张瑜伽垫，收入 $36.00
#
# - 最受欢迎：服装总数量最多（10）
#
# - 春季（三月，四月，五月）：
#
# - 厨房：5 月 售出 3 张菜板，收入 $54.00
#
# - 科技：4 月 售出 1 台智能音箱，收入 $20.00
#
# - 服装: 五月售出 2 件保暖夹克，收入 $20.00
#
# - 最受欢迎：厨房总数量最多（3）且收入最多（$54.00）
#
# - 夏季（六月，七月，八月）：
#
# - 服装：六月售出 4 件名牌牛仔裤，收入 $60.00
#
# - 健身：六月售出 5 张瑜伽垫，收入 $60.00
#
# - 厨房：七月售出 2 张菜板，收入 $36.00
#
# - 科技：八月售出 5 台智能音箱，收入 $100.00
#
# - 最受欢迎：科技和健身都有 5 件商品，但科技收入更多（$100.00 vs $60.00）
#
# - 冬季（十二月，一月，二月）：
#
# - 服装：售出 9 件商品（一月有 5 件夹克和 4 条牛仔裤），收入 $110.00
#
# - 厨房：十二月售出 6 张菜板，收入 $108.00
#
# - 科技：十二月售出 3 台智能音箱，收入 $60.00
#
# - 健身：二月售出 2 张瑜伽垫，收入 $24.00
#
# - 最受欢迎：服装总数量最多（9）且收入最多（$110.00）
#
# 结果表以季节升序排序。
#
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
