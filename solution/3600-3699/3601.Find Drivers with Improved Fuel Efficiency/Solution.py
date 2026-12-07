# ============================================================================
# 3601. 寻找燃油效率提升的驾驶员 - 方法一：分组统计 + 连接查询
#
# 【算法思路】
# 根据行程日期的月份将每条记录划分为上半年（1-6 月，half = 1）和下半年（7-12 月，half = 2），并计算每次行程的燃油效率 distance_km / fuel_consumed。
# 按 (driver_id, half) 分组求平均燃油效率，再通过自连接或透视表将同一司机的上半年与下半年均值对齐，仅保留两半年均有记录且下半年均值严格高于上半年的司机。
# 最后关联 drivers 表获取姓名，将均值与提升幅度四舍五入至 2 位小数，按提升幅度降序、姓名升序输出。
#
# 【图示推演】
# 司机 1 行程：上半年均值 = 10.00，下半年均值 = 12.50
# 对齐两半年：12.50 > 10.00 -> 保留，efficiency_improvement = 2.50
# 司机 2 仅有上半年行程 -> 透视/内连接后过滤掉
# 最终按 efficiency_improvement DESC, driver_name ASC 排序输出
#
# 【复杂度分析】
# 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为行程记录数。
# ============================================================================

import pandas as pd


def find_improved_efficiency_drivers(
    drivers: pd.DataFrame, trips: pd.DataFrame
) -> pd.DataFrame:
    trips = trips.copy()
    trips["trip_date"] = pd.to_datetime(trips["trip_date"])
    # 根据月份将行程划分为上半年 (1) 与下半年 (2)
    trips["half"] = trips["trip_date"].dt.month.apply(lambda m: 1 if m <= 6 else 2)
    trips["efficiency"] = trips["distance_km"] / trips["fuel_consumed"]
    half_avg = (
        # 按司机与半年分组计算平均单次燃油效率
        trips.groupby(["driver_id", "half"])["efficiency"]
        .mean()
        .reset_index(name="half_avg")
    )
    pivot = half_avg.pivot(index="driver_id", columns="half", values="half_avg").rename(
        columns={1: "first_half_avg", 2: "second_half_avg"}
    )
    # 丢弃缺失上半年或下半年记录的司机，仅保留两半年均有行程者
    pivot = pivot.dropna()
    # 筛选下半年平均燃油效率严格高于上半年的司机
    pivot = pivot[pivot["second_half_avg"] > pivot["first_half_avg"]]
    pivot["efficiency_improvement"] = (
        pivot["second_half_avg"] - pivot["first_half_avg"]
    ).round(2)
    pivot["first_half_avg"] = pivot["first_half_avg"].round(2)
    pivot["second_half_avg"] = pivot["second_half_avg"].round(2)
    result = pivot.reset_index().merge(drivers, on="driver_id")
    result = result.sort_values(
        by=["efficiency_improvement", "driver_name"], ascending=[False, True]
    )
    return result[
        [
            "driver_id",
            "driver_name",
            "first_half_avg",
            "second_half_avg",
            "efficiency_improvement",
        ]
    ]
