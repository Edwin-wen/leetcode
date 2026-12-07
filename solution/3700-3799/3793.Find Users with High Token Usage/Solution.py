# ============================================================================
# 3793. 查找高 tokens 使用量的用户 - 方法一：分组统计
# 【算法思路】
# 按 user_id 对 prompts 表进行分组聚合，分别统计每个用户的提示词总数 prompt_count、平均 token 数 avg_tokens 和最大 token 数 max_tokens。
# 条件「至少有一条提示词的 tokens 严格超过个人平均值」等价于 max_tokens > avg_tokens。
# 筛选出满足 prompt_count >= 3 且 max_tokens > avg_tokens 的用户，将 avg_tokens 四舍五入保留 2 位小数，最后按 avg_tokens 降序、user_id 升序排序输出。
# 【图示推演】
# 以 user_id = 1 的 tokens = [120, 80, 100] 为例：
# 分组聚合 -> prompt_count = 3, avg_tokens = 100.00, max_tokens = 120
# 过滤判断 -> 3 >= 3 且 120 > 100.00（满足条件，保留）
# 若某用户所有 tokens 相等，则 max_tokens == avg_tokens（不满足，剔除）
# 【复杂度分析】
# 时间复杂度：O(n log n)，分组聚合为 O(n)，结果排序为 O(u log u)，其中 n 为记录数、u 为用户数。
# 空间复杂度：O(u)，用于存储各用户的聚合统计结果。
# ============================================================================

import pandas as pd


def find_users_with_high_tokens(prompts: pd.DataFrame) -> pd.DataFrame:
    # 按 user_id 分组计算提示词数量、平均 token 和最大 token
    df = prompts.groupby("user_id", as_index=False).agg(
        prompt_count=("user_id", "size"),
        avg_tokens=("tokens", "mean"),
        max_tokens=("tokens", "max"),
    )

    # 筛选至少 3 条记录且最大 token 严格大于平均值的用户
    df = df[(df["prompt_count"] >= 3) & (df["max_tokens"] > df["avg_tokens"])]
    df["avg_tokens"] = df["avg_tokens"].round(2)

    df = (
        # 按 avg_tokens 降序、user_id 升序排列并输出指定列
        df.sort_values(["avg_tokens", "user_id"], ascending=[False, True])
        .loc[:, ["user_id", "prompt_count", "avg_tokens"]]
        .reset_index(drop=True)
    )

    return df
