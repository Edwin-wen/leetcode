// clang-format off
// ============================================================================
// 1786. 从第一个节点出发到最后一个节点的受限路径数 - 方法三：堆优化 Dijkstra + 迭代动态规划
//
// 【算法思路】
// 当图退化为长达 2*10^4 的链时，递归记忆化可能触发栈溢出；利用受限边沿 dist 严格递减构成 DAG 的性质，改用迭代 DP。
// 先从节点 n 做堆优化 Dijkstra 得到最短距离 dist，再将节点 1..n 按 dist 升序排列作为拓扑序。
// 令 f[n] = 1，依次枚举每个节点 i，将所有 dist[j] < dist[i] 的邻居 f[j] 累加进 f[i] 并对 10^9 + 7 取模，最终返回 f[1]。
//
// 【图示推演】
// 按 dist 升序拓扑递推：
//   dist[5]=0 -> f[5]=1
//   dist[3]=1 -> f[3]+=f[5] -> 1
//   dist[2]=2 -> f[2]+=f[3]+f[5] -> 2
//   dist[1]=4 -> f[1]+=f[2]+f[3] -> 3
//
// 【复杂度分析】
// 时间复杂度：O((n + m) log m + n log n)，Dijkstra 与节点排序决定复杂度。
// 空间复杂度：O(n + m)，无递归栈溢出风险。
// ============================================================================
// clang-format on

using pii = pair<int, int>;

class Solution {
public:
    int countRestrictedPaths(int n, vector<vector<int>>& edges) {
        const int inf = INT_MAX;
        const int mod = 1e9 + 7;
        vector<vector<pii>> g(n + 1);
        for (auto& e : edges) {
            int u = e[0], v = e[1], w = e[2];
            g[u].emplace_back(v, w);
            g[v].emplace_back(u, w);
        }
        vector<int> dist(n + 1, inf);
        dist[n] = 0;
        priority_queue<pii, vector<pii>, greater<pii>> q;
        q.emplace(0, n);
        while (!q.empty()) {
            auto [_, u] = q.top();
            q.pop();
            for (auto [v, w] : g[u]) {
                // 堆优化 Dijkstra 计算各点到终点 n 的最短距离
                if (dist[v] > dist[u] + w) {
                    dist[v] = dist[u] + w;
                    q.emplace(dist[v], v);
                }
            }
        }
        vector<int> order(n);
        iota(order.begin(), order.end(), 1);
        // 按 dist 升序对节点排序，构建无环图的拓扑递推顺序
        sort(order.begin(), order.end(), [&](int a, int b) { return dist[a] < dist[b]; });
        vector<int> f(n + 1);
        f[n] = 1;
        for (int i : order) {
            for (auto [j, _] : g[i]) {
                // 累加所有距离严格更小邻居的方案数并取模
                if (dist[i] > dist[j]) {
                    f[i] = (f[i] + f[j]) % mod;
                }
            }
        }
        return f[1];
    }
};
