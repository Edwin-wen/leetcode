// clang-format off
// ============================================================================
// 3977. 有限电量到达目标节点的最少时间 - 方法一：堆优化 Dijkstra
// 【算法思路】
// 本题是带电量约束的最短路问题，将状态扩展为 (节点 u, 剩余电量 p)，定义 dist[u][p] 为到达节点 u 且剩余电量为 p 的最少时间。
// 使用最小堆维护三元组 (d, -p, u)：优先按时间 d 从小到大出队；当时间 d 相同时，按 -p 从小到大（即剩余电量 p 从大到小）出队。因此首次弹出 u == target 时，[d, p] 即为最短时间及对应的最大剩余电量。
// 【图示推演】
// 示例：n=5, power=4, cost=[2,3,1,1,1], source=0, target=4
// 初始入队：(d=0, -p=-4, u=0)
//   弹出 (0, -4, 0)：p=4 >= cost[0]=2，转发后剩电 p=2
//     -> 推入 (1, -2, 1) 与 (1, -2, 2)
//   弹出 (1, -2, 1)：p=2 < cost[1]=3，电量不足跳过
//   弹出 (1, -2, 2)：p=2 >= cost[2]=1，转发后剩电 p=1 -> 推入 (2, -1, 3)
//   弹出 (2, -1, 3)：p=1 >= cost[3]=1，转发后剩电 p=0 -> 推入 (3, 0, 4)
//   弹出 (3, 0, 4)：到达 target=4，返回 [3, 0]。
// 【复杂度分析】
// 时间复杂度 O((n + m) * power * log(n * power))，空间复杂度 O(n * power)，其中 n、m 分别为节点数与边数。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<long long> minTimeMaxPower(
        int n,
        vector<vector<int>>& edges,
        int power,
        vector<int>& cost,
        int source,
        int target) {
        using ll = long long;
        const ll inf = LLONG_MAX / 4;

        // 构建有向图邻接表，存储 (邻接点 v, 耗时 t)
        vector<vector<pair<int, int>>> g(n);
        for (auto& e : edges) {
            g[e[0]].push_back({e[1], e[2]});
        }

        // dist[u][p] 记录到达节点 u 且剩余电量 p 的最少时间
        vector<vector<ll>> dist(n, vector<ll>(power + 1, inf));

        using T = tuple<ll, int, int>;
        priority_queue<T, vector<T>, greater<T>> pq;

        dist[source][power] = 0;
        // 剩余电量取负入小根堆，保证时间相同时优先弹出电量更多者
        pq.push({0, -power, source});

        while (!pq.empty()) {
            auto [d, negp, u] = pq.top();
            pq.pop();

            int p = -negp;

            // 首次弹出目标节点即得到最短时间下的最大剩余电量
            if (u == target) return {d, p};
            // 跳过过期状态或剩余电量不足以从 u 转发的状态
            if (d > dist[u][p] || p < cost[u]) continue;

            p -= cost[u];

            for (auto& [v, t] : g[u]) {
                ll nd = d + t;

                // 松弛出边，更新到达 v 且剩余电量 p 的最短时间
                if (nd < dist[v][p]) {
                    dist[v][p] = nd;
                    pq.push({nd, -p, v});
                }
            }
        }

        return {-1, -1};
    }
};