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