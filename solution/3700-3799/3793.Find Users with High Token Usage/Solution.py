# ============================================================================
# 3793. 查找高 tokens 使用量的用户 - 方法一：分组统计
# 【题目描述】
# 表：prompts
#
# +-------------+---------+
# | Column Name | Type |
# +-------------+---------+
# | user_id | int |
# | prompt | varchar |
# | tokens | int |
# +-------------+---------+
# (user_id, prompt) 是这张表的主键（值互不相同）。
# 每一行表示一个用户提交给 AI 系统的提示词以及所消耗的 token 数量。
#
# 根据下列要求编写一个解决方案来分析 AI 提示词的使用模式：
#
# - 对每一个用户，计算他们提交的 提示词的总数。
#
# - 对每个用户，计算 每个提示词所使用的平均 token 数（舍入到 2 位小数）。
#
# - 仅包含 至少提交了 3 个提示词 的用户。
#
# - 仅包含那些 至少提交过一个提示词 且该提示词的 tokens 数量 超过 自己平均 token 使用量的用户。
#
# 返回结果表按 平均 token 数 降序 排序，然后按 user_id 升序 排序。
#
# 结果格式如下所示。
#
# 示例：
#
# 输入：
#
# prompts 表：
#
# +---------+--------------------------+--------+
# | user_id | prompt | tokens |
# +---------+--------------------------+--------+
# | 1 | Write a blog outline | 120 |
# | 1 | Generate SQL query | 80 |
# | 1 | Summarize an article | 200 |
# | 2 | Create resume bullet | 60 |
# | 2 | Improve LinkedIn bio | 70 |
# | 3 | Explain neural networks | 300 |
# | 3 | Generate interview Q&A | 250 |
# | 3 | Write cover letter | 180 |
# | 3 | Optimize Python code | 220 |
# +---------+--------------------------+--------+
#
# 输出：
#
# +---------+---------------+------------+
# | user_id | prompt_count | avg_tokens |
# +---------+---------------+------------+
# | 3 | 4 | 237.5 |
# | 1 | 3 | 133.33 |
# +---------+---------------+------------+
#
# 解释：
#
# - 用户 1：
#
# - 总提示词数 = 3
#
# - 平均 token 数 = (120 + 80 + 200) / 3 = 133.33
#
# - 有一个提示词为 200 个 token，这超过了平均值
#
# - 包含在结果中
#
# - 用户 2:
#
# - 总提示词数 = 2（少于所需的最小值）
#
# - 从结果中排除
#
# - 用户 3:
#
# - 总提示词数 = 4
#
# - 平均 token 数 = (300 + 250 + 180 + 220) / 4 = 237.5
#
# - 有包含 300 和 250 个 token 的提示词，都大于平均数
#
# - 包含在结果中
#
# 结果表按 avg_tokens 降序排序，然后按 user_id 升序排序。
#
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
