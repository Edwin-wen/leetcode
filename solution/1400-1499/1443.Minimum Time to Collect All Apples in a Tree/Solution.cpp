// clang-format off
// ============================================================================
// 1443. 收集树上所有苹果的最少时间 - 方法一：深度优先搜索（DFS）
// 【算法思路】
// 从节点 0 出发收集所有苹果并返回，每条必须经过的边恰好往返走 2 次（耗时 2 秒）。
// DFS 返回以 u 为根的子树收集完苹果并返回 u 父节点所需的总时间：先累加所有子树的耗时 nxt；若当前节点 u 有苹果或 nxt > 0，则返回进入 u 的往返代价 cost + nxt（根节点 cost = 0，其余节点 cost = 2），否则返回 0 表示无需进入该子树。
// 【图示推演】
// 树：0 - 1 - 4(苹果), 1 - 5(苹果), 0 - 2(苹果)
// dfs(4, 2) = 2, dfs(5, 2) = 2 -> dfs(1, 2): nxt = 4 > 0 -> 返回 2 + 4 = 6
// dfs(2, 2): hasApple[2]=true, nxt=0 -> 返回 2 + 0 = 2
// dfs(0, 0): nxt = 6 + 2 = 8 -> 返回 0 + 8 = 8
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为树节点数。
// ============================================================================
// clang-format on

class Solution {
public:
    int minTime(int n, vector<vector<int>>& edges, vector<bool>& hasApple) {
        vector<bool> vis(n);
        vector<vector<int>> g(n);
        for (auto& e : edges) {
            int u = e[0], v = e[1];
            g[u].push_back(v);
            g[v].push_back(u);
        }
        return dfs(0, 0, g, hasApple, vis);
    }

    int dfs(int u, int cost, vector<vector<int>>& g, vector<bool>& hasApple, vector<bool>& vis) {
        if (vis[u]) return 0;
        vis[u] = true;
        int nxt = 0;
        // 累加所有子树收集苹果的往返耗时（进入子节点边权为 2）
        for (int& v : g[u]) nxt += dfs(v, 2, g, hasApple, vis);
        // 当前节点及子树均无苹果，无需进入该分支，返回 0
        if (!hasApple[u] && !nxt) return 0;
        // 子树含苹果，加上进入当前节点的往返代价 cost
        return cost + nxt;
    }
};
