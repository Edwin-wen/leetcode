# ============================================================================
# 3580. 寻找持续进步的员工 - 方法一：窗口函数与聚合筛选
#
# 【算法思路】
# 按员工分组并按评估日期降序编号 rn，同时用移位函数取上一次（更新日期）的评分，计算相邻两次评分差 delta = 后次评分 - 前次评分。
# 只保留 rn 在 [2, 3] 的两行记录，按员工聚合：若记录数恰好为 2（说明至少有 3 次评估）且最小差值 min(delta) > 0（说明严格递增），则总进步分数为 sum(delta)。
# 最后关联员工表获取姓名，按进步分数降序、姓名升序排列输出。
#
# 【图示推演】
# 某员工按日期倒序的评估评分：[5, 4, 2, 3]
# rn=1: rating=5, lag=NULL, delta=NULL
# rn=2: rating=4, lag=5,    delta=+1
# rn=3: rating=2, lag=4,    delta=+2
# 筛选 rn in {2,3}: count=2, min(delta)=1 > 0, improvement_score = 1 + 2 = 3
#
# 【复杂度分析】
# 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为绩效评估记录数。
# ============================================================================

import pandas as pd


def find_consistently_improving_employees(
    employees: pd.DataFrame, performance_reviews: pd.DataFrame
) -> pd.DataFrame:
    # 按员工升序、评估日期降序排序，便于提取最近三次评估
    performance_reviews = performance_reviews.sort_values(
        ["employee_id", "review_date"], ascending=[True, False]
    )
    # 为每位员工的评估记录生成倒序行号 rn（从 1 开始）
    performance_reviews["rn"] = (
        performance_reviews.groupby("employee_id").cumcount() + 1
    )
    performance_reviews["lag_rating"] = performance_reviews.groupby("employee_id")[
        "rating"
    ].shift(1)
    # 计算相邻两次评估的评分增幅 delta（较新评分减去较旧评分）
    performance_reviews["delta"] = (
        performance_reviews["lag_rating"] - performance_reviews["rating"]
    )
    # 仅保留第 2、3 次记录，对应最近三次评估中的两次相邻差值
    recent = performance_reviews[
        (performance_reviews["rn"] > 1) & (performance_reviews["rn"] <= 3)
    ]
    improvement = (
        recent.groupby("employee_id")
        .agg(
            improvement_score=("delta", "sum"),
            count=("delta", "count"),
            min_delta=("delta", "min"),
        )
        .reset_index()
    )
    # 筛选至少有 3 次评估且两次差值均严格大于 0 的员工
    improvement = improvement[
        (improvement["count"] == 2) & (improvement["min_delta"] > 0)
    ]
    result = improvement.merge(employees[["employee_id", "name"]], on="employee_id")
    result = result.sort_values(
        by=["improvement_score", "name"], ascending=[False, True]
    )
    return result[["employee_id", "name", "improvement_score"]]
