// clang-format off
// ============================================================================
// 1207. 独一无二的出现次数 - 方法一：哈希表 + 集合判重
// 【算法思路】
// 1. 遍历数组 arr，使用哈希表 cnt 统计每个不同数值出现的次数。
// 2. 将所有频次存入哈希集合 vis（或逐个检查是否已出现），当且仅当不同频次的个数等于不同数值的个数时返回 true。
// 【图示推演】
// arr = [1, 2, 2, 1, 1, 3]
// 频次统计 cnt: {1: 3, 2: 2, 3: 1}
// 频次集合 vis: {3, 2, 1}, 大小 3 == cnt 大小 3 -> 返回 true
// 【复杂度分析】
// 时间复杂度：O(n)，n 为数组 arr 的长度；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
public:
    bool uniqueOccurrences(vector<int>& arr) {
        // 统计数组中每个元素的出现频次
        unordered_map<int, int> cnt;
        for (int& x : arr) {
            ++cnt[x];
        }
        unordered_set<int> vis;
        for (auto& [_, v] : cnt) {
            // 若某个频次已在集合中出现，说明不唯一直接返回 false
            if (vis.count(v)) {
                return false;
            }
            // 记录当前频次到已访问集合
            vis.insert(v);
        }
        return true;
    }
};