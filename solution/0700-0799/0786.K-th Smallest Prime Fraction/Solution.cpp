// clang-format off
// ============================================================================
// 786. 第 K 个最小的质数分数 - 方法一：多路归并（小根堆）
// 【算法思路】
// 固定分母 arr[j] 时，随着分子下标 i 增大，分数 arr[i]/arr[j] 严格递增，因此全体真分数可看作 n-1 条有序递增链。
// 使用小根堆维护每条链当前的最小分数，初始将所有 (0, j) 入堆；每次弹出堆顶最小分数，并将同一分母的下一个分数 (i+1, j)（若 i+1 < j）入堆。
// 重复弹出 k-1 次后，堆顶即为第 k 小的质数分数。比较分数时用交叉相乘避免浮点精度问题（Python 直接比较浮点比值）。
// 【图示推演】
// 以 arr = [1, 2, 3, 5], k = 3 为例，3 条有序链：
//   链 j=1: 1/2
//   链 j=2: 1/3 -> 2/3
//   链 j=3: 1/5 -> 2/5 -> 3/5
//   初态堆: [1/5, 1/3, 1/2]
//   第 1 次弹出 1/5，推入 2/5 -> 堆: [1/3, 2/5, 1/2]
//   第 2 次弹出 1/3，推入 2/3 -> 堆: [2/5, 1/2, 2/3]
//   弹出 k-1=2 次后堆顶为 2/5，返回 [2, 5]。
// 【复杂度分析】
// 时间复杂度：O((n + k) log n)，建堆 O(n) 或 O(n log n)，执行 k-1 次堆弹出与入堆操作。
// 空间复杂度：O(n)，小根堆最多同时保存 n-1 个分数元素。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> kthSmallestPrimeFraction(vector<int>& arr, int k) {
        using pii = pair<int, int>;
        int n = arr.size();
        auto cmp = [&](const pii& a, const pii& b) {
            // 交叉相乘比较分数大小，a > b 时返回 true 以构造小根堆
            return arr[a.first] * arr[b.second] > arr[b.first] * arr[a.second];
        };
        priority_queue<pii, vector<pii>, decltype(cmp)> pq(cmp);
        for (int i = 1; i < n; ++i) {
            // 将每条以 arr[i] 为分母的有序链首元素 (0, i) 入堆
            pq.push({0, i});
        }
        for (int i = 1; i < k; ++i) {
            pii f = pq.top();
            pq.pop();
            if (f.first + 1 < f.second) {
                // 弹出当前最小分数后，将同分母的下一个更大分数入堆
                pq.push({f.first + 1, f.second});
            }
        }
        return {arr[pq.top().first], arr[pq.top().second]};
    }
};