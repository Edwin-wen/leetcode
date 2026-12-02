// clang-format off
// ============================================================================
// 1348. 推文计数 - 方法一：哈希表 + 有序列表
// 【算法思路】
// 使用哈希表 data 按 tweetName 分组存储推文时间戳，并用有序容器（multiset / TreeMap / SortedList）维护时间戳有序性，支持 O(log n) 插入。
// 查询时根据 freq 确定时间块长度 f（60/3600/86400），定位落在 [startTime, endTime] 内的时间戳并按 (t - startTime) / f 归入对应桶，或逐块二分统计区间内推文数。
// 【图示推演】
// recordTweet(「tweet3」, 0), (「tweet3」, 60), (「tweet3」, 10)
// 有序表 data[「tweet3」] = [0, 10, 60]
// 查询 freq=「minute」(f=60), [0, 60]:
// 时间块 [0, 59] 含 {0, 10} -> 2 条; 时间块 [60, 60] 含 {60} -> 1 条 -> 返回 [2, 1]
// 【复杂度分析】
// 时间复杂度：recordTweet 为 O(log n)；getTweetCountsPerFrequency 为 O(k log n) 或 O(log n + m)，k 为时间块数，m 为区间内推文数。
// 空间复杂度：O(n)，存储所有已记录的推文时间戳。
// ============================================================================
// clang-format on

class TweetCounts {
public:
    TweetCounts() {
    }

    void recordTweet(string tweetName, int time) {
        // 将推文时间插入对应用户的有序多重集合 multiset
        data[tweetName].insert(time);
    }

    vector<int> getTweetCountsPerFrequency(string freq, string tweetName, int startTime, int endTime) {
        int f = 60;
        if (freq == "hour")
            f = 3600;
        else if (freq == "day")
            f = 86400;
        vector<int> ans((endTime - startTime) / f + 1);
        // 二分定位 [startTime, endTime] 区间内的起止迭代器
        auto l = data[tweetName].lower_bound(startTime);
        auto r = data[tweetName].upper_bound(endTime);
        for (; l != r; ++l) {
            // 按偏移量除以时间块长度 f 将每条推文归入对应桶计数
            ++ans[(*l - startTime) / f];
        }
        return ans;
    }

private:
    unordered_map<string, multiset<int>> data;
};

/**
 * Your TweetCounts object will be instantiated and called as such:
 * TweetCounts* obj = new TweetCounts();
 * obj->recordTweet(tweetName,time);
 * vector<int> param_2 = obj->getTweetCountsPerFrequency(freq,tweetName,startTime,endTime);
 */