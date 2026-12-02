// clang-format off
// ============================================================================
// 1786. 从第一个节点出发到最后一个节点的受限路径数 - 方法一：堆优化 Dijkstra + 记忆化搜索
//
// 【算法思路】
// 受限路径要求沿途节点到终点 n 的最短距离 dist 严格递减。
// 第一阶段：以节点 n 为源点运行堆优化 Dijkstra 算法，求出所有节点到 n 的最短路 dist[1..n]。
// 第二阶段：在由「dist[u] > dist[v]」构成的有向无环图（DAG）上，用记忆化搜索 dfs(i) 统计从 i 到 n 的路径数，结果对 10^9 + 7 取模。
//
// 【图示推演】
// 以 n=5 的示例 1 为例，Dijkstra 求得 dist = [_, 4, 2, 1, 6, 0]：
//   从 1(dist=4) 出发可走向 2(dist=2) 或 3(dist=1)
//   从 2(dist=2) 可走向 3(dist=1) 或 5(dist=0) -> dfs(2) = dfs(3)+dfs(5) = 1+1 = 2
//   从 3(dist=1) 仅可走向 5(dist=0) -> dfs(3) = 1
//   故 dfs(1) = dfs(2) + dfs(3) = 2 + 1 = 3
//
// 【复杂度分析】
// 时间复杂度：O((n + m) log m)，Dijkstra 耗时 O(m log m)，DAG 记忆化搜索耗时 O(n + m)。
// 空间复杂度：O(n + m)，用于存储邻接表、最短路数组、堆与记忆化表。
// ============================================================================
// clang-format on

using pii = pair<int, int>;

class Solution {
public:
    const int inf = INT_MAX;
    const int mod = 1e9 + 7;
    vector<vector<pii>> g;
    vector<int> dist;
    vector<int> f;
    int n;

    int countRestrictedPaths(int n, vector<vector<int>>& edges) {
        this->n = n;
        g.resize(n + 1);
        dist.assign(n + 1, inf);
        f.assign(n + 1, -1);
        dist[n] = 0;
        for (auto& e : edges) {
            int u = e[0], v = e[1], w = e[2];
            g[u].emplace_back(v, w);
            g[v].emplace_back(u, w);
        }
        priority_queue<pii, vector<pii>, greater<pii>> q;
        q.emplace(0, n);
        while (!q.empty()) {
            auto [_, u] = q.top();
            q.pop();
            for (auto [v, w] : g[u]) {
                // 堆优化 Dijkstra 松弛边，计算各点到终点 n 的最短距离
                if (dist[v] > dist[u] + w) {
                    dist[v] = dist[u] + w;
                    q.emplace(dist[v], v);
                }
            }
        }
        return dfs(1);
    }

    int dfs(int i) {
        // 记忆化搜索：已计算过的节点直接返回缓存值
        if (f[i] != -1) return f[i];
        if (i == n) return 1;
        int ans = 0;
        for (auto [j, _] : g[i]) {
            // 仅沿 dist 严格递减的方向转移，累加受限路径数并取模
            if (dist[i] > dist[j]) {
                ans = (ans + dfs(j)) % mod;
            }
        }
        f[i] = ans;
        return ans;
    }
};
