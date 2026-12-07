// clang-format off
// ============================================================================
// 981. 基于时间的键值存储 - 方法一：哈希表 + 二分查找 / 有序映射
//
// 【题目描述】
// 设计一个基于时间的键值数据结构，该结构可以在不同时间戳存储对应同一个键的多个值，并针对特定时间戳检索键对应的值。
//
// 实现 TimeMap 类：
//
// - TimeMap() 初始化数据结构对象
//
// - void set(String key, String value, int timestamp) 存储给定时间戳 timestamp 时的键 key 和值 value。
//
// - String get(String key, int timestamp) 返回一个值，该值在之前调用了 set，其中 timestamp_prev <= timestamp 。如果有多个这样的值，它将返回与最大 timestamp_prev 关联的值。如果没有值，则返回空字符串（""）。
//
// 示例 1：
//
// 输入：
// ["TimeMap", "set", "get", "get", "set", "get", "get"]
// [[], ["foo", "bar", 1], ["foo", 1], ["foo", 3], ["foo", "bar2", 4], ["foo", 4], ["foo", 5]]
// 输出：
// [null, null, "bar", "bar", null, "bar2", "bar2"]
//
// 解释：
// TimeMap timeMap = new TimeMap();
// timeMap.set("foo", "bar", 1); // 存储键 "foo" 和值 "bar" ，时间戳 timestamp = 1
// timeMap.get("foo", 1); // 返回 "bar"
// timeMap.get("foo", 3); // 返回 "bar", 因为在时间戳 3 和时间戳 2 处没有对应 "foo" 的值，所以唯一的值位于时间戳 1 处（即 "bar"） 。
// timeMap.set("foo", "bar2", 4); // 存储键 "foo" 和值 "bar2" ，时间戳 timestamp = 4
// timeMap.get("foo", 4); // 返回 "bar2"
// timeMap.get("foo", 5); // 返回 "bar2"
//
// 提示：
//
// - 1 <= key.length, value.length <= 100
//
// - key 和 value 由小写英文字母和数字组成
//
// - 1 <= timestamp <= 10^7
//
// - set 操作中的时间戳 timestamp 都是严格递增的
//
// - 最多调用 set 和 get 操作 2 * 10^5 次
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