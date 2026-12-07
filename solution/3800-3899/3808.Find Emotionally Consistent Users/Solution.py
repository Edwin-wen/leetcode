# ============================================================================
# 3808. 寻找情绪一致的用户 - 方法一：分组统计 + 连接查询
# 【题目描述】
# 表：reactions
#
# +--------------+---------+
# | Column Name | Type |
# +--------------+---------+
# | user_id | int |
# | content_id | int |
# | reaction | varchar |
# +--------------+---------+
# (user_id, content_id) 是这张表的主键（值互不相同）。
# 每一行代表用户对某条内容的反应。
#
# 根据以下要求编写一个解决方案，以识别 情绪一致的用户：
#
# - 为每个用户统计他们发送的总反应次数。
#
# - 仅包含 至少对 5 个不同内容项 作出反应的用户。
#
# - 如果用户 至少 60% 的反应属于 同一种类型，则认为其 情绪一致。
#
# 返回结果表按 reaction_ratio 降序 排序，然后按 user_id 升序 排序。
#
# 注意：
#
# - reaction_ratio 应该舍入到 2 位小数
#
# 结果格式如下所示。
#
# 示例：
#
# 输入：
#
# reactions 表：
#
# +---------+------------+----------+
# | user_id | content_id | reaction |
# +---------+------------+----------+
# | 1 | 101 | like |
# | 1 | 102 | like |
# | 1 | 103 | like |
# | 1 | 104 | wow |
# | 1 | 105 | like |
# | 2 | 201 | like |
# | 2 | 202 | wow |
# | 2 | 203 | sad |
# | 2 | 204 | like |
# | 2 | 205 | wow |
# | 3 | 301 | love |
# | 3 | 302 | love |
# | 3 | 303 | love |
# | 3 | 304 | love |
# | 3 | 305 | love |
# +---------+------------+----------+
#
# 输出：
#
# +---------+-------------------+----------------+
# | user_id | dominant_reaction | reaction_ratio |
# +---------+-------------------+----------------+
# | 3 | love | 1.00 |
# | 1 | like | 0.80 |
# +---------+-------------------+----------------+
#
# 解释：
#
# - 用户 1：
#
# - 总反应数 = 5
#
# - 'like' 出现了 4 次
#
# - reaction_ratio = 4 / 5 = 0.80
#
# - 满足 60% 一致的要求
#
# - 用户 2：
#
# - 总反应数 = 5
#
# - 出现最多的反应只出现了 2 次
#
# - reaction_ratio = 2 / 5 = 0.40
#
# - 不满足一致的要求
#
# - 用户 3：
#
# - 总反应数 = 5
#
# - 'love' 出现了 5 次
#
# - reaction_ratio = 5 / 5 = 1.00
#
# - 满足一致的要求
#
# 结果表按 reaction_ratio 降序排序，然后按 user_id 升序排序。
#
# 【算法思路】
# 先按 (user_id, reaction) 分组，得到每个用户在每种反应类型上的出现次数表 t。
# 在 t 上按 user_id 聚合出最大单一反应次数 mx_cnt 与总反应次数 total_cnt，并筛选 total_cnt >= 5 且 5 * mx_cnt >= 3 * total_cnt（即占比 >= 0.60）的用户构成表 s。
# 将 s 与 t 按 user_id 且 cnt = mx_cnt 连接，取回主导反应类型，最后按 reaction_ratio 降序、user_id 升序输出。
# 【图示推演】
# reactions 明细表 -> 按 (user_id, reaction) 分组得表 t：
#   user 1: (like, 4), (wow, 1)  -> 聚合得 mx_cnt=4, total_cnt=5, ratio=0.80 (>=0.60, >=5 保留)
#   user 2: (like, 2), (wow, 3)  -> 聚合得 mx_cnt=3, total_cnt=5, ratio=0.60 (>=0.60, >=5 保留)
#   user 3: (like, 3)            -> 聚合得 mx_cnt=3, total_cnt=3 (<5 过滤)
# s 与 t 按 (user_id, mx_cnt=cnt) 连接回填 dominant_reaction，再按 (ratio DESC, user_id ASC) 排序
# 【复杂度分析】
# 时间复杂度：O(n log n)，空间复杂度：O(n)，其中 n 为 reactions 表的记录数。
# ============================================================================

import pandas as pd
from decimal import Decimal, ROUND_HALF_UP


def find_emotionally_consistent_users(reactions: pd.DataFrame) -> pd.DataFrame:
    # 按用户与反应类型分组统计各自的出现次数 cnt
    t = reactions.groupby(["user_id", "reaction"]).size().reset_index(name="cnt")

    s = (
        # 按用户聚合最大单一反应次数 mx_cnt 与总反应次数 total_cnt
        t.groupby("user_id")
        .agg(mx_cnt=("cnt", "max"), total_cnt=("cnt", "sum"))
        .reset_index()
    )

    s["reaction_ratio"] = (
        s["mx_cnt"]
        .div(s["total_cnt"])
        .apply(
            # 使用 Decimal 四舍五入保留两位小数，避免浮点银行家舍入误差
            lambda x: float(
                Decimal(str(x)).quantize(Decimal("0.00"), rounding=ROUND_HALF_UP)
            )
        )
    )

    # 用整数不等式过滤占比不少于 60% 且总反应数不少于 5 的用户
    s = s[(5 * s["mx_cnt"] >= 3 * s["total_cnt"]) & (s["total_cnt"] >= 5)]

    # 将达标用户表与计数表连接，匹配出次数等于 mx_cnt 的主导反应
    merged = pd.merge(
        s[["user_id", "mx_cnt", "reaction_ratio"]],
        t,
        left_on=["user_id", "mx_cnt"],
        right_on=["user_id", "cnt"],
    )

    result = (
        merged[["user_id", "reaction", "reaction_ratio"]]
        .rename(columns={"reaction": "dominant_reaction"})
        # 按 reaction_ratio 降序、user_id 升序排列最终结果
        .sort_values(by=["reaction_ratio", "user_id"], ascending=[False, True])
        .reset_index(drop=True)
    )

    return result
