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
// ============================================================================
// clang-format on

class TimeMap {
public:
    TimeMap() {
    }

    void set(string key, string value, int timestamp) {
        // 时间戳严格递增，直接尾插即可保持有序
        ktv[key].emplace_back(timestamp, value);
    }

    string get(string key, int timestamp) {
        auto& pairs = ktv[key];
        // 构造哨兵对 {timestamp, char(127)}，使 upper_bound 严格跳过所有 <= timestamp 的项
        pair<int, string> p = {timestamp, string({127})};
        // 二分首个大于目标时间戳的位置，若不为首元素则返回前一项的值
        auto i = upper_bound(pairs.begin(), pairs.end(), p);
        return i == pairs.begin() ? "" : (i - 1)->second;
    }

private:
    unordered_map<string, vector<pair<int, string>>> ktv;
};

/**
 * Your TimeMap object will be instantiated and called as such:
 * TimeMap* obj = new TimeMap();
 * obj->set(key,value,timestamp);
 * string param_2 = obj->get(key,timestamp);
 */