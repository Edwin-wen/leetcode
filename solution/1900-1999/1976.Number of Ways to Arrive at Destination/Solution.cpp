// clang-format off
// ============================================================================
// 1976. 到达目的地的方案数 - 方法一：朴素 Dijkstra 算法 + 路径计数
//
// 【算法思路】
// 1. 顶点数 n <= 200 且边权均为正整数，使用邻接矩阵 g 存图并运行 O(n²) 的朴素 Dijkstra 算法即可。
// 2. 维护 dist[i] 表示从 0 到 i 的最短时间，f[i] 表示以最短时间到达 i 的方案数，初始化 dist[0] = 0, f[0] = 1。
// 3. 每轮选取未访问且 dist[t] 最小的节点 t 标记已确定，用 t 松弛其余节点 j：
//    - 若 dist[t] + g[t][j] < dist[j]，更新最短路 dist[j]，并重置方案数 f[j] = f[t]；
//    - 若 dist[t] + g[t][j] == dist[j]，说明找到等长最短路，累加方案数 f[j] = (f[j] + f[t]) % mod。
//
// 【图示推演】
// 示例：0--(2)-->1--(3)-->2--(1)-->5--(1)-->6 (总长 7)
//   到达节点 5 时，经由 2 和 3 均耗时 6 -> f[5] = f[2] + f[3] = 2
//   到达终点 6 时，经由 0(直达)、4、5 均耗时 7 -> f[6] = 1 + 1 + 2 = 4
//
// 【复杂度分析】
// 时间复杂度：O(n²)，其中 n 为路口数量，朴素 Dijkstra 共 n 轮，每轮扫描 n 个节点。
// 空间复杂度：O(n²)，用于存储邻接矩阵 g。
// ============================================================================
// clang-format on

class Solution {
public:
    int countPaths(int n, vector<vector<int>>& roads) {
        const long long inf = LLONG_MAX / 2;
        const int mod = 1e9 + 7;

        vector<vector<long long>> g(n, vector<long long>(n, inf));
        for (auto& e : g) {
            fill(e.begin(), e.end(), inf);
        }

        for (auto& r : roads) {
            int u = r[0], v = r[1], t = r[2];
            g[u][v] = t;
            g[v][u] = t;
        }

        g[0][0] = 0;

        vector<long long> dist(n, inf);
        fill(dist.begin(), dist.end(), inf);
        dist[0] = 0;

        vector<long long> f(n);
        f[0] = 1;

        vector<bool> vis(n);
        for (int i = 0; i < n; ++i) {
            int t = -1;
            // 在未确定节点中选取当前最短路 dist[t] 最小的节点
            for (int j = 0; j < n; ++j) {
                if (!vis[j] && (t == -1 || dist[j] < dist[t])) {
                    t = j;
                }
            }
            vis[t] = true;
            for (int j = 0; j < n; ++j) {
                if (j == t) {
                    continue;
                }
                long long ne = dist[t] + g[t][j];
                // 发现更短路径，更新 dist[j] 并重置方案数
                if (dist[j] > ne) {
                    dist[j] = ne;
                    f[j] = f[t];
                // 发现等长最短路径，累加到达 j 的方案数并取模
                } else if (dist[j] == ne) {
                    f[j] = (f[j] + f[t]) % mod;
                }
            }
        }
        return (int) f[n - 1];
    }
};