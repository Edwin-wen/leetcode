# ============================================================================
# 3657. 寻找忠实客户 - 方法一：分组聚合
# 【算法思路】
# 按 customer_id 分组聚合，一次统计每位客户的总交易笔数、退款交易笔数以及最早和最晚交易日期。
# 在 HAVING 中筛选满足总交易笔数 >= 3、退款率（退款数 / 总笔数）< 0.2 且活跃跨度（最晚日期减最早日期）>= 30 天的客户，最后按 customer_id 升序输出。
# 【图示推演】
# customer_transactions 按 customer_id 分组：
#   统计：COUNT(1) 总笔数、SUM(type='refund') 退款数、DATEDIFF(MAX, MIN) 活跃天数
#   过滤：总笔数>=3 且 退款数/总笔数<0.2 且 活跃天数>=30 -> ORDER BY customer_id
# 【复杂度分析】
# 时间复杂度：O(n log n)，主要由分组聚合与排序决定；空间复杂度：O(n)。
#
# 【语言实现说明】
# Pandas 实现：将交易日期转为 datetime 后按 customer_id 分组聚合，再计算活跃天数与退款率并过滤排序。
# ============================================================================

import pandas as pd


def find_loyal_customers(customer_transactions: pd.DataFrame) -> pd.DataFrame:
    customer_transactions["transaction_date"] = pd.to_datetime(
        customer_transactions["transaction_date"]
    )
    # 按 customer_id 分组聚合总笔数、退款数及最早/最晚交易日期
    grouped = customer_transactions.groupby("customer_id")
    agg_df = grouped.agg(
        total_transactions=("transaction_type", "size"),
        refund_count=("transaction_type", lambda x: (x == "refund").sum()),
        min_date=("transaction_date", "min"),
        max_date=("transaction_date", "max"),
    ).reset_index()
    # 计算活跃天数跨度与退款比例
    agg_df["date_diff"] = (agg_df["max_date"] - agg_df["min_date"]).dt.days
    agg_df["refund_ratio"] = agg_df["refund_count"] / agg_df["total_transactions"]
    result = (
        # 筛选满足交易次数、退款率与活跃天数条件的忠实客户并升序排列
        agg_df[
            (agg_df["total_transactions"] >= 3)
            & (agg_df["refund_ratio"] < 0.2)
            & (agg_df["date_diff"] >= 30)
        ][["customer_id"]]
        .sort_values("customer_id")
        .reset_index(drop=True)
    )
    return result
