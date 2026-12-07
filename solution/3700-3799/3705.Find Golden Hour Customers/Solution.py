# ============================================================================
# 3705. 寻找黄金时段客户 - 方法一：分组统计
#
# 【算法思路】
# 1. 先标记每笔订单是否落在高峰时段（11:00-14:00 或 18:00-21:00），再按 customer_id 分组聚合，统计总订单数、高峰时段订单数、非空评分数与平均评分。
# 2. 按题目要求筛选同时满足四个条件的客户：总订单数 >= 3、高峰时段占比 >= 60%、平均评分 >= 4.0、已评价订单占比 >= 50%。
# 3. 最后按 average_rating 降序、customer_id 降序排列并输出指定列。
#
# 【图示推演】
# 按 customer_id 聚合示例：
#   C1: total=5, peak=4 (80%>=60%), rated=3 (60%>=50%), avg=4.33 (>=4.0) -> 保留
#   C2: total=2 (<3) -> 过滤
#   C3: total=4, peak=2 (50%<60%) -> 过滤
# 排序输出: 按 average_rating DESC, customer_id DESC -> [C1]
#
# 【复杂度分析】
# 时间复杂度：O(n log n)，分组聚合耗时 O(n)，结果排序耗时 O(k log k)。
# 空间复杂度：O(n)，用于存储分组聚合后的中间结果。
# ============================================================================

import pandas as pd
import numpy as np


def find_golden_hour_customers(restaurant_orders: pd.DataFrame) -> pd.DataFrame:
    df = restaurant_orders.copy()
    df["order_timestamp"] = pd.to_datetime(df["order_timestamp"])
    # 判断订单时间是否处于午间或晚间高峰时段
    df["is_peak_hour"] = df["order_timestamp"].dt.time.between(
        pd.to_datetime("11:00:00").time(), pd.to_datetime("14:00:00").time()
    ) | df["order_timestamp"].dt.time.between(
        pd.to_datetime("18:00:00").time(), pd.to_datetime("21:00:00").time()
    )
    grouped = (
        # 按客户 ID 分组统计订单数、高峰订单数、平均评分及有效评分数
        df.groupby("customer_id")
        .agg(
            total_orders=("order_timestamp", "count"),
            peak_hour_count=("is_peak_hour", "sum"),
            average_rating=("order_rating", lambda x: x.dropna().mean()),
            non_null_rating_count=("order_rating", lambda x: x.notna().sum()),
        )
        .reset_index()
    )
    grouped["average_rating"] = grouped["average_rating"].round(2)
    grouped["peak_hour_percentage"] = (
        grouped["peak_hour_count"] / grouped["total_orders"] * 100
    ).round()
    # 按四项黄金时段客户条件进行过滤
    filtered = grouped[
        (grouped["total_orders"] >= 3)
        & (5 * grouped["peak_hour_count"] >= 3 * grouped["total_orders"])
        & (grouped["average_rating"] >= 4.0)
        & (grouped["non_null_rating_count"] / grouped["total_orders"] >= 0.5)
    ]
    # 按平均评分降序、客户 ID 降序排列
    filtered = filtered.sort_values(
        by=["average_rating", "customer_id"], ascending=[False, False]
    )
    return filtered[
        ["customer_id", "total_orders", "peak_hour_percentage", "average_rating"]
    ]
