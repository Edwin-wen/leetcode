// clang-format off
// ============================================================================
// 2685. 统计完全连通分量的数量 - 方法一：DFS 统计点数与度数和
//
// 【算法思路】
// 一个包含 a 个顶点的无向连通分量是完全图，当且仅当其中任意两点间都有边，即边数为 a*(a-1)/2。
// 由于无向图中每条边会被两个端点的邻接表各统计一次，DFS 遍历每个连通分量时累加顶点数 x 和邻接表长度之和（总度数）y，只需判断 a*(a-1) == b 即可确认该分量是否为完全连通分量。
//
// 【图示推演】
// 示例：n = 6, edges = [[0,1],[0,2],[1,2],[3,4]]
// 1. 分量 {0,1,2}: DFS 得 x=3, y=2+2+2=6 -> 3*2 == 6，是完全连通分量 (ans=1)
// 2. 分量 {3,4}:   DFS 得 x=2, y=1+1=2   -> 2*1 == 2，是完全连通分量 (ans=2)
// 3. 分量 {5}:     DFS 得 x=1, y=0       -> 1*0 == 0，是完全连通分量 (ans=3)
//
// 【复杂度分析】
// - 时间复杂度：O(n + m)，n 为顶点数，m 为边数，每个点与每条边各访问一次。
// - 空间复杂度：O(n + m)，用于存储邻接表 g、访问数组 vis 及递归栈。
// ============================================================================
// clang-format on

class Solution {
public:
    int countCompleteComponents(int n, vector<vector<int>>& edges) {
        vector<vector<int>> g(n);
        bool vis[n];
        memset(vis, false, sizeof(vis));
        for (auto& e : edges) {
            int a = e[0], b = e[1];
            g[a].push_back(b);
            g[b].push_back(a);
        }
        function<pair<int, int>(int)> dfs = [&](int i) -> pair<int, int> {
            vis[i] = true;
            // DFS 返回当前连通分量的顶点数 x 与总度数（边数的 2 倍）y
            int x = 1, y = g[i].size();
            for (int j : g[i]) {
                if (!vis[j]) {
                    auto [a, b] = dfs(j);
                    x += a;
                    y += b;
                }
            }
            return make_pair(x, y);
        };
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            if (!vis[i]) {
                auto [a, b] = dfs(i);
                // 完全无向图满足 顶点数 * (顶点数 - 1) == 总度数
                if (a * (a - 1) == b) {
                    // 确认为完全连通分量，计数加 1
                    ++ans;
                }
            }
        }
        return ans;
    }
};