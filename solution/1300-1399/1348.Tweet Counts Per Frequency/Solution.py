# ============================================================================
# 1348. 推文计数 - 方法一：哈希表 + 有序列表
# 【算法思路】
# 使用哈希表 data 按 tweetName 分组存储推文时间戳，并用有序容器（multiset / TreeMap / SortedList）维护时间戳有序性，支持 O(log n) 插入。
# 查询时根据 freq 确定时间块长度 f（60/3600/86400），定位落在 [startTime, endTime] 内的时间戳并按 (t - startTime) / f 归入对应桶，或逐块二分统计区间内推文数。
# 【图示推演】
# recordTweet(「tweet3」, 0), (「tweet3」, 60), (「tweet3」, 10)
# 有序表 data[「tweet3」] = [0, 10, 60]
# 查询 freq=「minute」(f=60), [0, 60]:
# 时间块 [0, 59] 含 {0, 10} -> 2 条; 时间块 [60, 60] 含 {60} -> 1 条 -> 返回 [2, 1]
# 【复杂度分析】
# 时间复杂度：recordTweet 为 O(log n)；getTweetCountsPerFrequency 为 O(k log n) 或 O(log n + m)，k 为时间块数，m 为区间内推文数。
# 空间复杂度：O(n)，存储所有已记录的推文时间戳。
# ============================================================================

class TweetCounts:
    def __init__(self):
        self.d = {"minute": 60, "hour": 3600, "day": 86400}
        self.data = defaultdict(SortedList)

    def recordTweet(self, tweetName: str, time: int) -> None:
        # 将推文时间戳插入有序列表 SortedList
        self.data[tweetName].add(time)

    def getTweetCountsPerFrequency(
        self, freq: str, tweetName: str, startTime: int, endTime: int
    ) -> list[int]:
        f = self.d[freq]
        tweets = self.data[tweetName]
        t = startTime
        ans = []
        while t <= endTime:
            # 两次二分定位当前时间块 [t, min(t+f, endTime+1)) 的左右边界
            l = tweets.bisect_left(t)
            r = tweets.bisect_left(min(t + f, endTime + 1))
            # 区间内推文数量即为右界减左界
            ans.append(r - l)
            t += f
        return ans


# Your TweetCounts object will be instantiated and called as such:
# obj = TweetCounts()
# obj.recordTweet(tweetName,time)
# param_2 = obj.getTweetCountsPerFrequency(freq,tweetName,startTime,endTime)
