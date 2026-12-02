// clang-format off
// ============================================================================
// 347. 前 K 个高频元素 - 方法一：哈希表计数 + 小根堆
//
// 【算法思路】
// 首先遍历数组 nums，用哈希表 cnt 统计每个不同元素出现的频次。
// 随后维护一个大小为 k 的小根堆（按频次升序排列）：依次将 (频次, 元素) 压入堆中，若堆大小超过 k，则弹出堆顶频次最小的元素。
// 遍历完哈希表后，小根堆中留下的恰好是频次最高的 k 个元素。
//
// 【图示推演】
// 以 nums = [1, 1, 1, 2, 2, 3], k = 2 为例：
//   计数表 cnt = {1: 3, 2: 2, 3: 1}
//   入堆 (3, 1) -> [(3,1)]
//   入堆 (2, 2) -> [(2,2), (3,1)]
//   入堆 (1, 3) -> 堆大小 3 > 2, 弹出堆顶 (1,3) -> 剩余 [(2,2), (3,1)]
//   输出堆中元素: [2, 1]
//
// 【复杂度分析】
// 时间复杂度：O(n log k)，其中 n 为数组长度，统计频次 O(n)，维护大小为 k 的堆耗时 O(n log k)。
// 空间复杂度：O(n)，哈希表最多存储 n 个元素，小根堆占用 O(k)。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> topKFrequent(vector<int>& nums, int k) {
        unordered_map<int, int> cnt;
        using pii = pair<int, int>;
        // 哈希表统计每个数字的出现频次
        for (int x : nums) {
            ++cnt[x];
        }
        priority_queue<pii, vector<pii>, greater<pii>> pq;
        for (auto& [x, c] : cnt) {
            // 将 (频次, 数值) 压入小根堆
            pq.push({c, x});
            // 堆大小超过 k 时弹出当前频次最小的堆顶
            if (pq.size() > k) {
                pq.pop();
            }
        }
        vector<int> ans;
        while (!pq.empty()) {
            // 收集堆中保留的前 k 个高频元素
            ans.push_back(pq.top().second);
            pq.pop();
        }
        return ans;
    }
};
