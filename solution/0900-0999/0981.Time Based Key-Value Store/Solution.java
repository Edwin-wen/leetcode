// clang-format off
// ============================================================================
// 981. 基于时间的键值存储 - 方法一：哈希表 + 二分查找 / 有序映射
//
// 【算法思路】
// 题目保证每次 set 操作的时间戳严格递增，因此同一个 key 对应的 (timestamp, value) 历史记录列表天然按时间戳升序排列。
// set(key, value, timestamp)：直接以 O(1) 均摊时间将 (timestamp, value) 追加到 ktv[key] 末尾。
// get(key, timestamp)：在 ktv[key] 中二分查找最后一个时间戳 <= timestamp 的记录（等价于查找第一个时间戳 > timestamp 的上界位置 i，取其前驱 i - 1）；若 i == 0 或 key 不存在则返回空串。
//
// 【图示推演】
// 操作序列：set(foo, bar, 1) -> get(foo, 1) -> get(foo, 3) -> set(foo, bar2, 4) -> get(foo, 4)：
//   set(foo, bar, 1):   ktv[foo] = [(1, bar)]
//   get(foo, 1):        upper_bound(>1) 下标 i=1 -> 取 i-1=(1, bar) -> 返回 bar
//   get(foo, 3):        upper_bound(>3) 下标 i=1 -> 取 i-1=(1, bar) -> 返回 bar
//   set(foo, bar2, 4):  ktv[foo] = [(1, bar), (4, bar2)]
//   get(foo, 4):        upper_bound(>4) 下标 i=2 -> 取 i-1=(4, bar2) -> 返回 bar2。
//
// 【复杂度分析】
// set 时间复杂度 O(1)（使用有序树映射则为 O(log n)）；get 时间复杂度 O(log n)；总空间复杂度 O(n)，n 为 set 调用次数。
//
// 【语言实现说明】
// Java 版内部采用 TreeMap<Integer, String> 存储每个 key 的时间序列，直接调用 floorKey(timestamp) 完成 O(log n) 前驱查询（set 也为 O(log n)）。
// ============================================================================
// clang-format on

class TimeMap {
    private Map<String, TreeMap<Integer, String>> ktv = new HashMap<>();

    public TimeMap() {
    }

    public void set(String key, String value, int timestamp) {
        // 将 (timestamp, value) 写入该 key 对应的红黑树 TreeMap
        ktv.computeIfAbsent(key, k -> new TreeMap<>()).put(timestamp, value);
    }

    public String get(String key, int timestamp) {
        if (!ktv.containsKey(key)) {
            return "";
        }
        var tv = ktv.get(key);
        // 借助 TreeMap.floorKey 直接查找 <= timestamp 的最大时间戳
        Integer t = tv.floorKey(timestamp);
        // 未找到合适时间戳返回空串，否则返回对应值
        return t == null ? "" : tv.get(t);
    }
}

/**
 * Your TimeMap object will be instantiated and called as such:
 * TimeMap obj = new TimeMap();
 * obj.set(key,value,timestamp);
 * String param_2 = obj.get(key,timestamp);
 */