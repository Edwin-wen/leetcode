// clang-format off
// ============================================================================
// 1348. 推文计数 - 方法一：哈希表 + 有序列表
// 【题目描述】
// 一家社交媒体公司正试图通过分析特定时间段内出现的推文数量来监控其网站上的活动。这些时间段可以根据特定的频率（ 每分钟 、每小时 或 每一天 ）划分为更小的 时间段 。
//
// 例如，周期 [10,10000] （以 秒 为单位）将被划分为以下频率的 时间块 :
//
// - 每 分钟 (60秒 块)： [10,69], [70,129], [130,189], ..., [9970,10000]
//
// - 每 小时 (3600秒 块)：[10,3609], [3610,7209], [7210,10000]
//
// - 每 天 (86400秒 块)： [10,10000]
//
// 注意，最后一个块可能比指定频率的块大小更短，并且总是以时间段的结束时间结束(在上面的示例中为 10000 )。
//
// 设计和实现一个API来帮助公司进行分析。
//
// 实现 TweetCounts 类:
//
// - TweetCounts() 初始化 TweetCounts 对象。
//
// - 存储记录时间的 tweetName (以秒为单位)。
//
// - List<integer> getTweetCountsPerFrequency(String freq, String tweetName, int startTime, int endTime) 返回一个整数列表，表示给定时间 [startTime, endTime] （单位秒）和频率频率中，每个 时间块 中带有 tweetName 的 tweet 的数量。
//
// - freq 是 “minute” 、 “hour” 或 “day” 中的一个，分别表示 每分钟 、 每小时 或 每一天 的频率。
//
// 示例：
//
// 输入：
// ["TweetCounts","recordTweet","recordTweet","recordTweet","getTweetCountsPerFrequency","getTweetCountsPerFrequency","recordTweet","getTweetCountsPerFrequency"]
// [[],["tweet3",0],["tweet3",60],["tweet3",10],["minute","tweet3",0,59],["minute","tweet3",0,60],["tweet3",120],["hour","tweet3",0,210]]
//
// 输出：
// [null,null,null,null,[2],[2,1],null,[4]]
//
// 解释：
// TweetCounts tweetCounts = new TweetCounts();
// tweetCounts.recordTweet("tweet3", 0);
// tweetCounts.recordTweet("tweet3", 60);
// tweetCounts.recordTweet("tweet3", 10); // "tweet3" 发布推文的时间分别是 0, 10 和 60 。
// tweetCounts.getTweetCountsPerFrequency("minute", "tweet3", 0, 59); // 返回 [2]。统计频率是每分钟（60 秒），因此只有一个有效时间间隔 [0,60> - > 2 条推文。
// tweetCounts.getTweetCountsPerFrequency("minute", "tweet3", 0, 60); // 返回 [2,1]。统计频率是每分钟（60 秒），因此有两个有效时间间隔 1) [0,60> - > 2 条推文，和 2) [60,61> - > 1 条推文。
// tweetCounts.recordTweet("tweet3", 120); // "tweet3" 发布推文的时间分别是 0, 10, 60 和 120 。
// tweetCounts.getTweetCountsPerFrequency("hour", "tweet3", 0, 210); // 返回 [4]。统计频率是每小时（3600 秒），因此只有一个有效时间间隔 [0,211> - > 4 条推文。
//
// 提示：
//
// - 0 <= time, startTime, endTime <= 10^9
//
// - 0 <= endTime - startTime <= 10^4
//
// - recordTweet 和 getTweetCountsPerFrequency，最多有 10^4 次操作。
//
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
    private Map<String, TreeMap<Integer, Integer>> data = new HashMap<>();

    public TweetCounts() {
    }

    public void recordTweet(String tweetName, int time) {
        data.putIfAbsent(tweetName, new TreeMap<>());
        var tm = data.get(tweetName);
        // 在 TreeMap 中记录对应时间戳的推文出现次数
        tm.put(time, tm.getOrDefault(time, 0) + 1);
    }

    public List<Integer> getTweetCountsPerFrequency(
        String freq, String tweetName, int startTime, int endTime) {
        int f = 60;
        if ("hour".equals(freq)) {
            f = 3600;
        } else if ("day".equals(freq)) {
            f = 86400;
        }
        var tm = data.get(tweetName);
        List<Integer> ans = new ArrayList<>();
        for (int i = startTime; i <= endTime; i += f) {
            int s = 0;
            // 计算当前时间块的右边界（不超过 endTime + 1）
            int end = Math.min(i + f, endTime + 1);
            // 利用 subMap 统计落在 [i, end) 区间内的推文总数
            for (int v : tm.subMap(i, end).values()) {
                s += v;
            }
            ans.add(s);
        }
        return ans;
    }
}

/**
 * Your TweetCounts object will be instantiated and called as such:
 * TweetCounts obj = new TweetCounts();
 * obj.recordTweet(tweetName,time);
 * List<Integer> param_2 = obj.getTweetCountsPerFrequency(freq,tweetName,startTime,endTime);
 */