# ============================================================================
# 355. 设计推特 - 方法一：哈希表 + 优先队列（全局时间戳排序）
#
# 【算法思路】
# 为每个用户维护其按发送顺序追加的推文列表 userTweets 和关注集合 userFollowing，并用全局自增时间戳 time 记录每条推文的发布时间 tweets[tweetId]。
# 由于每位用户自身的推文列表天然按时间升序排列，检索 getNewsFeed(userId) 时只需收集自己及所有关注者各自最新的最多 10 条推文（更早的推文不可能进入前 10），再利用按时间戳降序的大根堆或 top-10 选择取出最近的 10 条推文即可。
# follow 与 unfollow 直接在关注集合上执行增删操作。
#
# 【图示推演】
#   postTweet(1, 5): time=1, userTweets[1]=[5], tweets[5]=1
#   follow(1, 2)   : userFollowing[1]={2}
#   postTweet(2, 6): time=2, userTweets[2]=[6], tweets[6]=2
#   getNewsFeed(1) : 候选用户 {1, 2} -> 收集各自最近推文 [5], [6]
#                    按时间降序取前 10 条 -> [6, 5]
#
# 【复杂度分析】
# 时间复杂度：postTweet / follow / unfollow 均为 O(1)；getNewsFeed 为 O(F * log(F))，其中 F 为该用户关注人数（每位用户至多取 10 条，Python 版使用 nlargest 为 O(F log 10) = O(F)）。
# 空间复杂度：O(U + T)，其中 U 为用户数，T 为总推文数。
# ============================================================================

class Twitter:
    def __init__(self):
        """
        Initialize your data structure here.
        """
        self.user_tweets = defaultdict(list)
        self.user_following = defaultdict(set)
        self.tweets = defaultdict()
        self.time = 0

    def postTweet(self, userId: int, tweetId: int) -> None:
        """
        Compose a new tweet.
        """
        # 递增全局时间戳并记录推文归属与时间
        self.time += 1
        self.user_tweets[userId].append(tweetId)
        self.tweets[tweetId] = self.time

    def getNewsFeed(self, userId: int) -> list[int]:
        """
        Retrieve the 10 most recent tweet ids in the user's news feed. Each item in the news feed must be posted by users who the user followed or by the user herself. Tweets must be ordered from most recent to least recent.
        """
        following = self.user_following[userId]
        users = set(following)
        # 将自己加入用户查询集合
        users.add(userId)
        # 每位用户仅切片取逆序最近 10 条推文作为候选集
        tweets = [self.user_tweets[u][::-1][:10] for u in users]
        tweets = sum(tweets, [])
        # 按发布时间倒序筛选出全局最近的 10 条推文
        return nlargest(10, tweets, key=lambda tweet: self.tweets[tweet])

    def follow(self, followerId: int, followeeId: int) -> None:
        """
        Follower follows a followee. If the operation is invalid, it should be a no-op.
        """
        # 将 followeeId 加入关注集合
        self.user_following[followerId].add(followeeId)

    def unfollow(self, followerId: int, followeeId: int) -> None:
        """
        Follower unfollows a followee. If the operation is invalid, it should be a no-op.
        """
        following = self.user_following[followerId]
        # 若存在关注关系则从集合移除
        if followeeId in following:
            following.remove(followeeId)


# Your Twitter object will be instantiated and called as such:
# obj = Twitter()
# obj.postTweet(userId,tweetId)
# param_2 = obj.getNewsFeed(userId)
# obj.follow(followerId,followeeId)
# obj.unfollow(followerId,followeeId)
