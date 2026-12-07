// clang-format off
// ============================================================================
// 2714. 找到 K 次跨越的最短路径 - 方法一：分层图 Dijkstra 算法
//
// 【算法思路】
// 允许将最多 k 条边的权重免费置为 0，可以将状态扩展为 (节点 u, 已使用跨越次数 t)，记 dist[u][t] 为从起点 s 到达该状态的最短距离。
// 使用最小堆运行 Dijkstra：从 (u, t) 沿边 (u, v, w) 转移时，既可以付费走到 (v, t)（距离 dis + w），也可以在 t + 1 <= k 时免费跨越到 (v, t + 1)（距离 dis）。最终取 min(dist[d][0..k])。
//
// 【图示推演】
// 以 n=4, edges=[[0,1,4],[0,2,2],[2,3,6]], s=1, d=3, k=2 为例：
//   起点: (1, t=0, dis=0)
//   跨越 1->0 (权4免费): (0, t=1, dis=0)
//   付费 0->2 (权2):     (2, t=1, dis=2)
//   跨越 2->3 (权6免费): (3, t=2, dis=2) -> 最短路径 = 2
//
// 【复杂度分析】
// 时间复杂度：O((m * k) log(n * k))，其中 n 为节点数，m 为边数，k 为最大跨越次数。
// 空间复杂度：O(n * k + m)，邻接表与分层距离数组空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int shortestPathWithHops(int n, vector<vector<int>>& edges, int s, int d, int k) {
        vector<pair<int, int>> g[n];
        for (auto& e : edges) {
            int u = e[0], v = e[1], w = e[2];
            g[u].emplace_back(v, w);
            g[v].emplace_back(u, w);
        }
        priority_queue<tuple<int, int, int>, vector<tuple<int, int, int>>, greater<tuple<int, int, int>>> pq;
        pq.emplace(0, s, 0);
        // dist[u][t] 表示到达节点 u 且已跨越 t 次的最短路径
        int dist[n][k + 1];
        memset(dist, 0x3f, sizeof(dist));
        dist[s][0] = 0;
        while (!pq.empty()) {
            auto [dis, u, t] = pq.top();
            pq.pop();
            for (auto [v, w] : g[u]) {
                // 若跨越次数未超限，尝试免费跨越当前边到 (v, t+1)
                if (t + 1 <= k && dist[v][t + 1] > dis) {
                    dist[v][t + 1] = dis;
                    pq.emplace(dis, v, t + 1);
                }
                // 正常付费通过当前边到 (v, t)
                if (dist[v][t] > dis + w) {
                    dist[v][t] = dis + w;
                    pq.emplace(dis + w, v, t);
                }
            }
        }
        return *min_element(dist[d], dist[d] + k + 1);
    }
};