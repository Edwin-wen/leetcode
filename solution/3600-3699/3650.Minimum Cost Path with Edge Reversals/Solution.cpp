// clang-format off
// ============================================================================
// 3650. 边反转的最小路径总成本 - 方法一：Dijkstra 算法
// 【算法思路】
// 对于每条原边 (u, v, w)，正向通过代价为 w；若在节点 v 激活开关反转该边，则等价于从 v 到 u 走一条代价为 2w 的有向边。由于最优简单路径不会重复经过同一节点，每个节点的开关至多使用一次，因此可直接建图：对每条边同时添加正向边 (u -> v, w) 与反向边 (v -> u, 2w)。
// 建图后问题转化为非负权有向图单源最短路，使用小根堆优化的 Dijkstra 算法从节点 0 出发，首次从堆中弹出终点 n - 1 时的距离即为最小总成本；若堆空仍未到达则返回 -1。
// 【图示推演】
// 示例 n = 4, edges = [[0,1,3],[3,1,1],[2,3,4],[0,2,2]]：
//   建图：0->1(3), 1->3(2*1=2), 0->2(2), 2->3(4) 等
//   Dijkstra：0(0) -> 2(2), 1(3) -> 从 1 走反转边 1->3(2) 得 dist[3]=5
//   首次弹出节点 3 时距离为 5 -> 返回 5
// 【复杂度分析】
// 时间复杂度：O(n + m log m)，其中 n 为节点数、m 为边数；空间复杂度：O(n + m)。
// ============================================================================
// clang-format on

class Solution {
public:
    int minCost(int n, vector<vector<int>>& edges) {
        using pii = pair<int, int>;
        vector<vector<pii>> g(n);
        for (auto& e : edges) {
            int u = e[0], v = e[1], w = e[2];
            g[u].push_back({v, w});
            // 添加代价为 2w 的反向边，模拟在 v 处激活开关反转该边
            g[v].push_back({u, w * 2});
        }

        const int inf = INT_MAX / 2;
        vector<int> dist(n, inf);
        dist[0] = 0;

        priority_queue<pii, vector<pii>, greater<pii>> pq;
        pq.push({0, 0});

        while (!pq.empty()) {
            auto [d, u] = pq.top();
            pq.pop();
            // 跳过堆中已过时的较长路径记录
            if (d > dist[u]) {
                continue;
            }
            // 首次从最小堆弹出终点 n - 1，其距离即为最短路径成本
            if (u == n - 1) {
                return d;
            }

            for (auto& [v, w] : g[u]) {
                int nd = d + w;
                if (nd < dist[v]) {
                    dist[v] = nd;
                    pq.push({nd, v});
                }
            }
        }
        return -1;
    }
};
