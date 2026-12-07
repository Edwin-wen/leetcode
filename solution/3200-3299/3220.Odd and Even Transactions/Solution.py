# ============================================================================
# 3220. 奇数和偶数交易 - 方法一：分组求和
# 【算法思路】
# 按交易日期 transaction_date 分组，对每笔交易根据 amount % 2 的奇偶性分别保留到奇数金额列或偶数金额列（不满足条件则置 0）。
# 随后对两列分别求和，即可在某天缺失奇数或偶数交易时自动得到 0，最后按 transaction_date 升序排列输出。
# 【图示推演】
# 2024-07-01 交易金额 [150, 200, 75]：
# 奇数列 -> [0, 0, 75] -> SUM = 75
# 偶数列 -> [150, 200, 0] -> SUM = 350
# 2024-07-02 交易金额 [300, 50] -> odd_sum=0, even_sum=350。
# 【复杂度分析】
# 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为交易记录条数。
# ============================================================================

import pandas as pd


def sum_daily_odd_even(transactions: pd.DataFrame) -> pd.DataFrame:
    # 仅保留奇数交易金额，其余位置填 0
    transactions["odd_sum"] = transactions["amount"].where(
        transactions["amount"] % 2 == 1, 0
    )
    # 仅保留偶数交易金额，其余位置填 0
    transactions["even_sum"] = transactions["amount"].where(
        transactions["amount"] % 2 == 0, 0
    )

    result = (
        # 按交易日期分组分别汇总奇偶金额并升序输出
        transactions.groupby("transaction_date")
        .agg(odd_sum=("odd_sum", "sum"), even_sum=("even_sum", "sum"))
        .reset_index()
    )

    result = result.sort_values("transaction_date")

    return result
