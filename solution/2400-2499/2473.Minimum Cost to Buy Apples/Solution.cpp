// clang-format off
// ============================================================================
// 2473. 购买苹果的最低成本 - 方法一：堆优化版 Dijkstra 算法
// 【算法思路】
// 从起点 s 出发到城市 u 购买苹果并原路返回 s，去程每条边耗费 w，返程每条边耗费 k * w，因此总路费为 (k + 1) * dist(s, u)。
// 于是从起点 s 购买苹果的最低总成本为 min_u { appleCost[u] + (k + 1) * dist(s, u) }。
// 枚举每个城市作为起点，运行一次堆优化版 Dijkstra 求出到所有城市的最短距离 dist，并在出堆时更新最小总成本。
// 【图示推演】
// 示例: n = 4, k = 2, appleCost = [56, 42, 102, 301]
// 从城市 1 (下标 0) 跑 Dijkstra:
//   u=0 (d=0): 56 + 0*3 = 56 -> ans=56
//   u=1 (d=4): 42 + 4*3 = 54 -> ans=54
//   u=2 (d=4): 102 + 4*3 = 114
//   u=3 (d=5): 301 + 5*3 = 316
// 城市 1 的最低成本为 54。
// 【复杂度分析】
// 时间复杂度：O(n * m log m)，其中 n 为城市数，m 为道路数，共执行 n 次堆优化 Dijkstra。
// 空间复杂度：O(n + m)，邻接表、距离数组与优先队列占用 O(n + m) 空间。
// ============================================================================
// clang-format on

using ll = long long;
using pii = pair<int, int>;

class Solution {
public:
    const int inf = 0x3f3f3f3f;

    vector<long long> minCost(int n, vector<vector<int>>& roads, vector<int>& appleCost, int k) {
        vector<vector<pii>> g(n);
        for (auto& e : roads) {
            int a = e[0] - 1, b = e[1] - 1, c = e[2];
            g[a].push_back({b, c});
            g[b].push_back({a, c});
        }
        int dist[n];
        auto dijkstra = [&](int u) {
            memset(dist, 63, sizeof dist);
            priority_queue<pii, vector<pii>, greater<pii>> q;
            q.push({0, u});
            dist[u] = 0;
            ll ans = LONG_MAX;
            while (!q.empty()) {
                auto p = q.top();
                q.pop();
                int d = p.first;
                u = p.second;
                // 在城市 u 买苹果的往返总成本：苹果价 + (k+1) 倍去程路费
                ans = min(ans, appleCost[u] + 1ll * d * (k + 1));
                for (auto& ne : g[u]) {
                    auto [v, w] = ne;
                    // 松弛邻接边，更新到达城市 v 的最短去程距离
                    if (dist[v] > dist[u] + w) {
                        dist[v] = dist[u] + w;
                        q.push({dist[v], v});
                    }
                }
            }
            return ans;
        };
        vector<ll> ans(n);
        // 对每个城市分别执行一次 Dijkstra 求最低总成本
        for (int i = 0; i < n; ++i) ans[i] = dijkstra(i);
        return ans;
    }
};