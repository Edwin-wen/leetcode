// clang-format off
// ============================================================================
// 3778. 排除一个最大权重边的最小距离 - 方法一：Dijkstra 算法
// 【算法思路】
// 路径代价为边权和减去其中一条最大边，等价于从 0 到 n-1 的路径中，恰好有一次机会将某条经过的边权免费视为 0（因为免费删去任意边中，删最大边一定最优）。
// 采用分层图 Dijkstra：定义 dist[u][used] 表示到达节点 u 且免费机会使用状态为 used（0 未使用，1 已使用）的最小开销。
// 使用小根堆维护三元组 (cur, u, used)，每次取出最小代价状态并松弛邻边：既可以正常支付边权 w，也可以在 used == 0 时消耗免费机会以 0 代价转移到 (v, 1)。
// 【图示推演】
// 以 n = 3, edges = [[0,1,1], [1,2,1], [0,2,50000]] 为例：
// 初始入队: (0, u=0, used=0)
// 从 u=0 松弛边 (0,2,50000): 正常 -> (50000, 2, 0)；免费 -> (0, 2, 1)
// 从 u=0 松弛边 (0,1,1): 正常 -> (1, 1, 0)；免费 -> (0, 1, 1)
// 堆顶弹出 (0, u=2, used=1)，已到达终点且用过免费机会 -> 返回 0
// 【复杂度分析】
// 时间复杂度：O((n + m) log n)，分层图有 2n 个状态与 3m 条有向转移，其中 m 为边数。
// 空间复杂度：O(n + m)，用于存储邻接表、距离数组和优先队列。
// ============================================================================
// clang-format on

class Solution {
public:
    long long minCostExcludingMax(int n, vector<vector<int>>& edges) {
        vector<vector<pair<int, int>>> g(n);
        for (auto& e : edges) {
            int u = e[0], v = e[1], w = e[2];
            g[u].push_back({v, w});
            g[v].push_back({u, w});
        }

        long long inf = LLONG_MAX / 4;
        // dist[u][0/1] 分别表示到达 u 时未用/已用免费机会的最小开销
        vector<array<long long, 2>> dist(n, {inf, inf});
        dist[0][0] = 0;

        priority_queue<array<long long, 3>, vector<array<long long, 3>>, greater<array<long long, 3>>> pq;
        pq.push({0, 0, 0});

        while (!pq.empty()) {
            auto t = pq.top();
            pq.pop();
            long long cur = t[0];
            int u = t[1];
            int used = t[2];

            if (cur > dist[u][used]) {
                continue;
            }
            // 首次弹出终点且已使用免费机会的状态，直接返回最小开销
            if (u == n - 1 && used == 1) {
                return cur;
            }

            for (auto [v, w] : g[u]) {
                long long nxt = cur + w;
                // 不消耗免费机会，正常支付边权 w 进行松弛
                if (nxt < dist[v][used]) {
                    dist[v][used] = nxt;
                    pq.push({nxt, v, used});
                }

                // 若尚未使用免费机会，尝试将当前边权视为 0 转移到 used = 1
                if (used == 0) {
                    nxt = cur;
                    if (nxt < dist[v][1]) {
                        dist[v][1] = nxt;
                        pq.push({nxt, v, 1});
                    }
                }
            }
        }

        return dist[n - 1][1];
    }
};
