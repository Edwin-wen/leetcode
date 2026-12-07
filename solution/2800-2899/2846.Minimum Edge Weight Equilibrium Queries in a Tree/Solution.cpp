// clang-format off
// ============================================================================
// 2846. 边权重均等查询 - 方法一：倍增法求 LCA
//
// 【算法思路】
// 将路径 u -> v 上所有边改为同一权重，最少操作次数 = 路径总边数 - 路径上出现次数最多的边权频次。
// 由于边权范围仅 1..26，通过 BFS 从根 0 出发预处理：每个节点的深度 depth、倍增祖先表 f[i][j]、以及从根到节点 i 各边权的频次数组 cnt[i][26]。
// 对每次查询 (u, v)，用倍增法在 O(log n) 时间内求出最近公共祖先 x = LCA(u, v)；
// 路径总边数为 depth[u] + depth[v] - 2 * depth[x]，各边权 j 在路径上的频次为 cnt[u][j] + cnt[v][j] - 2 * cnt[x][j]。
//
// 【图示推演】
// 以路径 0 --(1)-- 1 --(1)-- 2 --(1)-- 3 --(2)-- 4 为例，查询 (2, 4)：
//   LCA(2, 4) = 2，depth[2]=2, depth[4]=4 -> 路径边数 = 2 + 4 - 4 = 2
//   边权 1 频次 = cnt[2][0] + cnt[4][0] - 2*cnt[2][0] = 1
//   边权 2 频次 = cnt[2][1] + cnt[4][1] - 2*cnt[2][1] = 1
//   最大频次 mx = 1 -> 最少操作 = 2 - 1 = 1
//
// 【复杂度分析】
// 时间复杂度：O((n + q) * (C + log n))，其中 C = 26 为边权种类数，q 为查询次数。
// 空间复杂度：O(n * (C + log n))，用于存储倍增表 f 与根到各点的权值计数 cnt。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> minOperationsQueries(int n, vector<vector<int>>& edges, vector<vector<int>>& queries) {
        int m = 32 - __builtin_clz(n);
        vector<pair<int, int>> g[n];
        int f[n][m];
        int p[n];
        int cnt[n][26];
        int depth[n];
        memset(f, 0, sizeof(f));
        memset(cnt, 0, sizeof(cnt));
        memset(depth, 0, sizeof(depth));
        memset(p, 0, sizeof(p));
        for (auto& e : edges) {
            int u = e[0], v = e[1], w = e[2] - 1;
            g[u].emplace_back(v, w);
            g[v].emplace_back(u, w);
        }
        queue<int> q;
        q.push(0);
        while (!q.empty()) {
            int i = q.front();
            q.pop();
            f[i][0] = p[i];
            // BFS 预处理每个节点的倍增祖先表 f[i][j]
            for (int j = 1; j < m; ++j) {
                f[i][j] = f[f[i][j - 1]][j - 1];
            }
            for (auto& [j, w] : g[i]) {
                if (j != p[i]) {
                    p[j] = i;
                    // 继承父节点边权计数并累加当前边权 w
                    memcpy(cnt[j], cnt[i], sizeof(cnt[i]));
                    cnt[j][w]++;
                    depth[j] = depth[i] + 1;
                    q.push(j);
                }
            }
        }
        vector<int> ans;
        for (auto& qq : queries) {
            int u = qq[0], v = qq[1];
            int x = u, y = v;
            if (depth[x] < depth[y]) {
                swap(x, y);
            }
            // 将较深节点 x 向上提升至与 y 同深度
            for (int j = m - 1; ~j; --j) {
                if (depth[x] - depth[y] >= (1 << j)) {
                    x = f[x][j];
                }
            }
            // x 与 y 同时倍增上跳，直至 LCA 的直接子节点
            for (int j = m - 1; ~j; --j) {
                if (f[x][j] != f[y][j]) {
                    x = f[x][j];
                    y = f[y][j];
                }
            }
            if (x != y) {
                x = p[x];
            }
            int mx = 0;
            for (int j = 0; j < 26; ++j) {
                mx = max(mx, cnt[u][j] + cnt[v][j] - 2 * cnt[x][j]);
            }
            // 路径总边数减去路径上出现最多的边权频次
            ans.push_back(depth[u] + depth[v] - 2 * depth[x] - mx);
        }
        return ans;
    }
};