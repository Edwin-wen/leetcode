// clang-format off
// ============================================================================
// 1499. 满足不等式的最大值 - 方法一：优先队列（大根堆）
// 【算法思路】
// 由于横坐标 x 严格递增，当 i < j 时目标式可拆分为 (y_i - x_i) + (x_j + y_j)，且约束为 x_j - x_i <= k。
// 使用大根堆维护窗口内的 (y_i - x_i, x_i)（Python 用最小堆存相反数）：遍历到 (x, y) 时先弹出堆顶所有 x - x_i > k 的过期点，再用堆顶最大 y_i - x_i 与 x + y 相加更新答案。
// 【图示推演】
// points = [[1,3],[2,0],[5,10],[6,-10]], k = 1
// (1,3): 堆空, 入堆 (2, 1)
// (2,0): 2-1<=1 合法, ans = max(-inf, 2+0+2) = 4, 入堆 (-2, 2)
// (5,10): 弹出过期点 1,2, 入堆 (5, 5); (6,-10): ans = max(4, 6-10+5) = 4
// 【复杂度分析】
// 时间复杂度：O(n log n)，空间复杂度：O(n)，其中 n 为点的数量。
// ============================================================================
// clang-format on

class Solution {
public:
    int findMaxValueOfEquation(vector<vector<int>>& points, int k) {
        int ans = -(1 << 30);
        priority_queue<pair<int, int>> pq;
        for (auto& p : points) {
            int x = p[0], y = p[1];
            // 弹出堆顶中横坐标距离超过 k 的过期点
            while (pq.size() && x - pq.top().second > k) {
                pq.pop();
            }
            if (pq.size()) {
                // 用当前最大合法 y_i - x_i 加上 x + y 更新答案
                ans = max(ans, x + y + pq.top().first);
            }
            // 将当前点的 (y - x, x) 压入大根堆
            pq.emplace(y - x, x);
        }
        return ans;
    }
};