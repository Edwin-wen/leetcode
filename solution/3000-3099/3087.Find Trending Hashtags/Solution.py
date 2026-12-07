# ============================================================================
# 3087. 查找热门话题标签 - 方法一：提取子串 + 分组
#
# 【题目描述】
# 表：Tweets
#
# +-------------+---------+
# | Column Name | Type |
# +-------------+---------+
# | user_id | int |
# | tweet_id | int |
# | tweet_date | date |
# | tweet | varchar |
# +-------------+---------+
# tweet_id 是这张表的主键 (值互不相同的列)。
# 这张表的每一行都包含 user_id, tweet_id, tweet_date 和 tweet。
#
# 编写一个解决方案来找到 2024 年 二月 的 前 3 热门话题 标签。每条推文只包含一个标签。
#
# 返回结果表，根据标签的数量和名称 降序 排序。
#
# 结果格式如下所示。
#
# 示例 1：
#
# 输入：
#
# Tweets 表：
#
# +---------+----------+----------------------------------------------+------------+
# | user_id | tweet_id | tweet | tweet_date |
# +---------+----------+----------------------------------------------+------------+
# | 135 | 13 | Enjoying a great start to the day! #HappyDay | 2024-02-01 |
# | 136 | 14 | Another #HappyDay with good vibes! | 2024-02-03 |
# | 137 | 15 | Productivity peaks! #WorkLife | 2024-02-04 |
# | 138 | 16 | Exploring new tech frontiers. #TechLife | 2024-02-04 |
# | 139 | 17 | Gratitude for today's moments. #HappyDay | 2024-02-05 |
# | 140 | 18 | Innovation drives us. #TechLife | 2024-02-07 |
# | 141 | 19 | Connecting with nature's serenity. #Nature | 2024-02-09 |
# +---------+----------+----------------------------------------------+------------+
#
# 输出：
#
# +-----------+--------------+
# | hashtag | hashtag_count|
# +-----------+--------------+
# | #HappyDay | 3 |
# | #TechLife | 2 |
# | #WorkLife | 1 |
# +-----------+--------------+
#
# 解释：
#
# - #HappyDay：在 ID 为 13，14，17 的推文中出现，总共提及 3 次。
#
# - #TechLife：在 ID 为 16，18 的推文中出现，总共提及 2 次。
#
# - #WorkLife：在 ID 为 15 的推文中出现，总共提及 1 次。
#
# 注意：输出表分别按 hashtag_count 和 hashtag 降序排序。
#
# 【算法思路】
# 1. 先按发帖日期过滤出 2024 年 2 月（202402）的所有推文记录。
# 2. 从每条推文文本中提取以 # 开头的话题标签（Pandas 用正则匹配，SQL 用 SUBSTRING_INDEX 截取）。
# 3. 按话题标签分组统计出现次数，最后按出现次数降序、标签字典序降序排列，取前 3 条记录。
#
# 【图示推演】
# 以 2024-02 的推文为例：
# 提取标签 -> [#HappyDay, #HappyDay, #TechLife, #TechLife, #WorkLife, ...]
# 分组计数 -> (#HappyDay, 3), (#TechLife, 2), (#WorkLife, 1)
# 按 (hashtag_count DESC, hashtag DESC) 排序取前 3 行输出。
#
# 【复杂度分析】
# 时间复杂度：O(n log n)，其中 n 为推文行数，主要开销在分组计数与排序。
# 空间复杂度：O(n)，用于存储过滤后的推文及标签计数表。
# ============================================================================

import pandas as pd


def find_trending_hashtags(tweets: pd.DataFrame) -> pd.DataFrame:
    # 过滤出 2024 年 2 月的推文记录
    tweets = tweets[tweets["tweet_date"].dt.strftime("%Y%m") == "202402"]
    # 用正则提取每条推文中的 #标签
    tweets["hashtag"] = "#" + tweets["tweet"].str.extract(r"#(\w+)")
    hashtag_counts = tweets["hashtag"].value_counts().reset_index()
    hashtag_counts.columns = ["hashtag", "hashtag_count"]
    # 按出现次数降序、标签名降序排序并取前 3 名
    hashtag_counts = hashtag_counts.sort_values(
        by=["hashtag_count", "hashtag"], ascending=[False, False]
    )
    top_3_hashtags = hashtag_counts.head(3)
    return top_3_hashtags
