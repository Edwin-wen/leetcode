# ============================================================================
# 3554. 查找类别推荐对 - 方法一：连接 + 分组聚合
# 【算法思路】
# 先将 ProductPurchases 与 ProductInfo 按 product_id 内连接，并对 (user_id, category) 去重，得到每个用户购买过的所有不重复商品类别。
# 将该表按相同 user_id 自连接，并限定 category1 < category2，枚举出每位用户同时购买的所有有序类别对。
# 按 (category1, category2) 分组统计不同用户数 customer_count，筛选 customer_count >= 3 的记录，最后按 customer_count 降序、category1 升序、category2 升序排序输出。
# 【图示推演】
# 1. 连接去重：user_category = {(u1, A), (u1, B), (u2, A), (u2, B), (u3, A), (u3, B)}
# 2. 同用户自连接 (category1 < category2)：生成 (u1, A, B), (u2, A, B), (u3, A, B)
# 3. 分组聚合与筛选：(A, B) 对应 3 名不同用户 >= 3 -> 输出 (A, B, 3)
# 【复杂度分析】
# 时间复杂度：取决于表连接与分组排序，约为 O(U * C^2 + K log K)，其中 U 为用户数，C 为单用户购买类别数，K 为候选类别对数。
# 空间复杂度：O(U * C^2)，用于存储用户类别对中间结果。
# ============================================================================

import pandas as pd


def find_category_recommendation_pairs(
    product_purchases: pd.DataFrame, product_info: pd.DataFrame
) -> pd.DataFrame:
    # 连接购买记录与商品信息并按 (user_id, category) 去重
    df = product_purchases[["user_id", "product_id"]].merge(
        product_info[["product_id", "category"]], on="product_id", how="inner"
    )
    user_category = df.drop_duplicates(subset=["user_id", "category"])
    pair_per_user = (
        # 按 user_id 自连接并限定 category1 < category2 生成有序类别对
        user_category.merge(user_category, on="user_id")
        .query("category_x < category_y")
        .rename(columns={"category_x": "category1", "category_y": "category2"})
    )
    pair_counts = (
        # 按类别对分组统计去重用户数
        pair_per_user.groupby(["category1", "category2"])["user_id"]
        .nunique()
        .reset_index(name="customer_count")
    )
    result = (
        # 筛选用户数 >= 3 的推荐对并按要求多列排序
        pair_counts.query("customer_count >= 3")
        .sort_values(
            ["customer_count", "category1", "category2"], ascending=[False, True, True]
        )
        .reset_index(drop=True)
    )
    return result
