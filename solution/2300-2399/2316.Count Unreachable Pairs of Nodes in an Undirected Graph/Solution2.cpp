// clang-format off
// ============================================================================
// 2316. 统计无向图中无法互相到达点对数 - 方法二：显式栈迭代 DFS
// 【算法思路】
// 当无向图退化为长链时，递归 DFS 可能导致调用栈溢出；改用显式栈迭代求每个连通分量的大小 t。
// 从每个未访问节点出发，入栈时立即标记 vis，弹栈时计数 cnt++，并将所有未访问邻居标记后压栈。
// 每求得一个连通分量大小 t，将 s * t 累加至不可达点对总数 ans，再更新前缀节点总数 s += t。
// 【图示推演】
// n = 7, 连通分量 {0,2,4,5}(t=4), {1,6}(t=2), {3}(t=1)
// 从 0 压栈 -> 弹出并扩展 2,5,4 -> 统计 t=4, ans=0, s=4
// 从 1 压栈 -> 弹出并扩展 6     -> 统计 t=2, ans=8, s=6
// 从 3 压栈 -> 弹出             -> 统计 t=1, ans=14, s=7
// 【复杂度分析】
// 时间复杂度：O(n + m)，每个节点入栈出栈各一次，每条边检查两次。
// 空间复杂度：O(n + m)，邻接表、访问数组与显式栈共占线性空间。
// ============================================================================
// clang-format on

class Solution {
public:
    long long countPairs(int n, vector<vector<int>>& edges) {
        vector<vector<int>> g(n);
        for (auto& e : edges) {
            int a = e[0], b = e[1];
            g[a].push_back(b);
            g[b].push_back(a);
        }
        vector<char> vis(n);
        auto dfs = [&](int i) {
            if (vis[i]) {
                return 0;
            }
            vis[i] = 1;
            int cnt = 0;
            // 使用显式栈替代递归，避免长链图栈溢出
            vector<int> stk{i};
            while (!stk.empty()) {
                int u = stk.back();
                stk.pop_back();
                ++cnt;
                for (int j : g[u]) {
                    if (!vis[j]) {
                        // 入栈前立即标记已访问，防止同一节点重复入栈
                        vis[j] = 1;
                        stk.push_back(j);
                    }
                }
            }
            return cnt;
        };
        long long ans = 0, s = 0;
        for (int i = 0; i < n; ++i) {
            int t = dfs(i);
            // 累加当前连通分量与此前所有节点组成的不可达点对
            ans += s * t;
            s += t;
        }
        return ans;
    }
};
