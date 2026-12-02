// clang-format off
// ============================================================================
// 1499. 满足不等式的最大值 - 方法二：单调队列
// 【算法思路】
// 将目标式变形为 (y_i - x_i) + (x_j + y_j) 后，问题转化为在滑动窗口 x_j - x_i <= k 内求 y_i - x_i 的最大值。
// 维护一个按 y_i - x_i 单调递减的双端队列：队首弹出超出距离 k 的过期点，用队首最优值更新答案，入队前从队尾弹出所有 y_i - x_i 不大于当前 y - x 的点。
// 【图示推演】
// points = [[1,3],[2,0],[5,10],[6,-10]], k = 1
// (1,3): y-x=2, q=[(1,3)]
// (2,0): 队首有效 ans=2+0+2=4; y-x=-2 < 2, q=[(1,3),(2,0)]
// (5,10): 队首全过期清空, q=[(5,10)]; (6,-10): ans=max(4, 6-10+5)=4
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为点的数量。
// ============================================================================
// clang-format on

class Solution {
public:
    int findMaxValueOfEquation(vector<vector<int>>& points, int k) {
        int ans = -(1 << 30);
        deque<pair<int, int>> q;
        for (auto& p : points) {
            int x = p[0], y = p[1];
            // 从队首弹出横坐标距离超过 k 的过期点
            while (!q.empty() && x - q.front().first > k) {
                q.pop_front();
            }
            if (!q.empty()) {
                // 队首即为窗口内 y_i - x_i 最大的点，用于更新答案
                ans = max(ans, x + y + q.front().second - q.front().first);
            }
            // 从队尾弹出 y_i - x_i 不优于当前点的元素，维护队列单调递减
            while (!q.empty() && y - x >= q.back().second - q.back().first) {
                q.pop_back();
            }
            q.emplace_back(x, y);
        }
        return ans;
    }
};