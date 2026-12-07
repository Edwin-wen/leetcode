# ============================================================================
# 3150. 无效的推文 II - 方法一：字符串长度与字符计数过滤
#
# 【算法思路】
# 一条推文无效当且仅当满足三个独立条件之一：字符数超过 140、提及符号「@」超过 3 次、标签符号「#」超过 3 次。
# SQL 中使用 CHAR_LENGTH 统计字符数，用 LENGTH 与 REPLACE 的长度差计算「@」和「#」的出现次数；Pandas 中直接调用字符串向量化方法。
# 将满足任一条件的行过滤出来，仅保留 tweet_id 列并按升序排序返回。
#
# 【图示推演】
# 输入 Tweets 表中的每条记录 content：
#   条件 1: len(content) > 140        ──┐
#   条件 2: count('@') > 3            ──┼──> 任一成立即判定为无效推文
#   条件 3: count('#') > 3            ──┘
#   最终筛选出对应 tweet_id 并执行 ORDER BY tweet_id ASC。
#
# 【复杂度分析】
# 时间复杂度：O(L + k log k)，其中 L 为所有推文内容总长度，k 为无效推文条数（排序开销）。
# 空间复杂度：O(k)，用于存储过滤与排序后的结果集。
# ============================================================================

import pandas as pd


def find_invalid_tweets(tweets: pd.DataFrame) -> pd.DataFrame:
    invalid_tweets = tweets[
        # 通过向量化字符串操作检查长度超过 140 或 @、# 出现次数超过 3 的推文
        (tweets["content"].str.len() > 140)
        | (tweets["content"].str.count("@") > 3)
        | (tweets["content"].str.count("#") > 3)
    # 按 tweet_id 升序排列筛选结果
    ].sort_values(by="tweet_id")
    return invalid_tweets[["tweet_id"]]
