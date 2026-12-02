// clang-format off
// ============================================================================
// 2316. 统计无向图中无法互相到达点对数 - 方法一：DFS
// 【算法思路】
// 无向图中两个节点无法互相到达，当且仅当它们分属不同的连通分量。
// 构建邻接表后，通过递归 DFS 遍历每个未访问节点，求出其所在连通分量的大小 t。
// 维护此前已遍历连通分量的总节点数 s，当前连通分量与之前所有节点构成的不可达点对数为 s * t，累加到 ans 后令 s += t。
// 【图示推演】
// n = 7, edges = [[0,2],[0,5],[2,4],[1,6],[5,4]]
// 连通分量大小依次为: {0,2,4,5}(t=4), {1,6}(t=2), {3}(t=1)
//   t=4: ans += 0*4 = 0,  s = 4
//   t=2: ans += 4*2 = 8,  s = 6
//   t=1: ans += 6*1 = 14, s = 7 => 答案 14
// 【复杂度分析】
// 时间复杂度：O(n + m)，n 为节点数，m 为边数，每个点与每条边各访问常数次。
// 空间复杂度：O(n + m)，邻接表、访问数组及递归栈共占用 O(n + m) 空间。
// ============================================================================
// clang-format on

class Solution {
public:
    long long countPairs(int n, vector<vector<int>>& edges) {
        vector<int> g[n];
        for (auto& e : edges) {
            int a = e[0], b = e[1];
            // 构建无向图邻接表
            g[a].push_back(b);
            g[b].push_back(a);
        }
        bool vis[n];
        memset(vis, 0, sizeof(vis));
        function<int(int)> dfs = [&](int i) {
            if (vis[i]) {
                return 0;
            }
            vis[i] = true;
            int cnt = 1;
            for (int j : g[i]) {
                // 递归遍历相邻节点累加当前连通分量大小
                cnt += dfs(j);
            }
            return cnt;
        };
        long long ans = 0, s = 0;
        for (int i = 0; i < n; ++i) {
            int t = dfs(i);
            // 当前连通分量与此前所有连通分量两两不可达，累加 s * t
            ans += s * t;
            s += t;
        }
        return ans;
    }
};
