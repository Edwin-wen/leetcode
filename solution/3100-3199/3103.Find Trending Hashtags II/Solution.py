# ============================================================================
# 3103. 查找热门话题标签 II - 方法一：正则匹配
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
# 题目保证所有 tweet_date 都是 2024 年 2 月的合法日期。
#
# 编写一个解决方案来找到 2024 年 二月 的 前 3 热门话题 标签。一条推文可能含有 多个标签。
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
# +---------+----------+------------------------------------------------------------+------------+
# | user_id | tweet_id | tweet | tweet_date |
# +---------+----------+------------------------------------------------------------+------------+
# | 135 | 13 | Enjoying a great start to the day. #HappyDay #MorningVibes | 2024-02-01 |
# | 136 | 14 | Another #HappyDay with good vibes! #FeelGood | 2024-02-03 |
# | 137 | 15 | Productivity peaks! #WorkLife #ProductiveDay | 2024-02-04 |
# | 138 | 16 | Exploring new tech frontiers. #TechLife #Innovation | 2024-02-04 |
# | 139 | 17 | Gratitude for today's moments. #HappyDay #Thankful | 2024-02-05 |
# | 140 | 18 | Innovation drives us. #TechLife #FutureTech | 2024-02-07 |
# | 141 | 19 | Connecting with nature's serenity. #Nature #Peaceful | 2024-02-09 |
# +---------+----------+------------------------------------------------------------+------------+
#
# 输出：
#
# +-----------+-------+
# | hashtag | count |
# +-----------+-------+
# | #HappyDay | 3 |
# | #TechLife | 2 |
# | #WorkLife | 1 |
# +-----------+-------+
#
# 解释：
#
# - #HappyDay：在 ID 为 13，14，17 的推文中出现，总共提及 3 次。
#
# - #TechLife：在 ID 为 16，18 的推文中出现，总共提及 2 次。
#
# - #WorkLife：在 ID 为 15 的推文中出现，总共提及 1 次。
#
# 注意：输出表分别按 count 和 hashtag 降序排序。
#
# 【算法思路】
# 1. 筛选出 2024 年 2 月（2024-02-01 至 2024-02-29）的推文记录。
# 2. 每条推文可能包含多个话题标签，使用正则表达式 #\w+ 配合 str.findall 提取每条推文中的所有标签，再将二维列表摊平为一维列表。
# 3. 使用 value_counts 统计各标签频次，按 (count DESC, hashtag DESC) 排序后取前 3 行返回。
#
# 【图示推演】
# 以推文列表为例：
# findall(r'#\w+') -> [['#HappyDay', '#TechLife'], ['#HappyDay'], ['#TechLife', '#WorkLife']]
# 摊平计数 -> #HappyDay: 2, #TechLife: 2, #WorkLife: 1
# 按次数降序、标签名降序排序并取前 3 名输出。
#
# 【复杂度分析】
# 时间复杂度：O(L + m log m)，其中 L 为所有推文总字符数，m 为不同标签数量。
# 空间复杂度：O(T)，其中 T 为提取出的标签总出现次数。
# ============================================================================

import pandas as pd


def find_trending_hashtags(tweets: pd.DataFrame) -> pd.DataFrame:
    # Filter tweets for February 2024
    # 过滤出 2024 年 2 月的推文记录
    tweets_feb_2024 = tweets[tweets["tweet_date"].between("2024-02-01", "2024-02-29")]

    # Extract hashtags from tweets
    # 用正则提取每条推文中出现的全部 #标签
    hashtags = tweets_feb_2024["tweet"].str.findall(r"#\w+")

    # Flatten list of hashtags
    # 将嵌套标签列表摊平为一维列表以便统一计数
    all_hashtags = [tag for sublist in hashtags for tag in sublist]

    # Count occurrences of each hashtag
    hashtag_counts = pd.Series(all_hashtags).value_counts().reset_index()
    hashtag_counts.columns = ["hashtag", "count"]

    # Sort by count of hashtag in descending order
    # 按出现次数降序、标签字典序降序排列并取前 3 名
    hashtag_counts = hashtag_counts.sort_values(
        by=["count", "hashtag"], ascending=[False, False]
    )

    # Get top 3 trending hashtags
    top_3_hashtags = hashtag_counts.head(3)

    return top_3_hashtags
