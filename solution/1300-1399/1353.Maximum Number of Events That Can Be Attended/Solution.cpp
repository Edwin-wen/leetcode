// clang-format off
// ============================================================================
// 1353. 最多可以参加的会议数目 - 方法一：哈希表 + 贪心 + 优先队列
// 【算法思路】
// 用哈希表 g 按开始时间分组记录所有会议的结束时间，并统计最小开始日 l 与最大结束日 r。
// 按天 s 从 l 扫描到 r：先将小根堆中已过期（结束时间 < s）的会议弹出，再将第 s 天开始的会议结束时间入堆，最后贪心选择结束最早的会议参加。
// 【图示推演】
// events = [[1,2],[2,3],[3,4],[1,2]] -> g={1:[2,2], 2:[3], 3:[4]}
// s=1: 入堆 [2,2] -> 弹出 2, ans=1, 堆=[2]
// s=2: 入堆 [3]   -> 弹出 2, ans=2, 堆=[3]
// s=3: 入堆 [4]   -> 弹出 3, ans=3, 堆=[4]; s=4 -> 弹出 4, ans=4
// 【复杂度分析】
// 时间复杂度：O((M + n) log n)，空间复杂度：O(n)，其中 M 为最大结束时间，n 为会议数。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxEvents(vector<vector<int>>& events) {
        unordered_map<int, vector<int>> g;
        int l = INT_MAX, r = 0;
        for (auto& event : events) {
            int s = event[0], e = event[1];
            // 按开始时间将会议结束时间分组，并更新天数范围
            g[s].push_back(e);
            l = min(l, s);
            r = max(r, e);
        }
        priority_queue<int, vector<int>, greater<int>> pq;
        int ans = 0;
        for (int s = l; s <= r; ++s) {
            // 移除所有在第 s 天之前已经结束的会议
            while (!pq.empty() && pq.top() < s) {
                pq.pop();
            }
            for (int e : g[s]) {
                pq.push(e);
            }
            // 贪心参加当前可参加且结束最早的会议
            if (!pq.empty()) {
                pq.pop();
                ++ans;
            }
        }
        return ans;
    }
};
