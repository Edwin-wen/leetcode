# ============================================================================
# 3103. 查找热门话题标签 II - 方法一：正则匹配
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
