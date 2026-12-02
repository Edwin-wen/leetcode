// clang-format off
// ============================================================================
// 2368. 受限条件下可到达节点的数目 - 方法一：DFS
//
// 【算法思路】
// 根据无向边 edges 构建邻接表 g，并将所有受限节点预先标记在访问数组/集合 vis 中，使其在遍历时自动被跳过。
// 从节点 0 启动深度优先搜索 dfs(i)：标记 i 已访问，递归累加所有未访问邻居 j 的子树可达节点数，最终返回 dfs(0)。
//
// 【图示推演】
// 示例：n = 7, edges = [[0,1],[1,2],[3,1],[4,0],[0,5],[5,6]], restricted = [4,5]
//   初始 vis = {4, 5}
//   dfs(0): 邻居 1(未访), 4(受限), 5(受限) -> 递归 dfs(1)
//   dfs(1): 邻居 2(未访), 3(未访) -> 各自返回 1 -> dfs(1)=3 -> dfs(0)=4
//
// 【复杂度分析】
// 时间复杂度：O(n)，建图与 DFS 访问每个可达节点和边至多一次。
// 空间复杂度：O(n)，用于邻接表、访问标记及递归调用栈。
// ============================================================================
// clang-format on

class Solution {
public:
    int reachableNodes(int n, vector<vector<int>>& edges, vector<int>& restricted) {
        vector<int> g[n];
        vector<int> vis(n);
        for (auto& e : edges) {
            int a = e[0], b = e[1];
            g[a].emplace_back(b);
            g[b].emplace_back(a);
        }
        for (int i : restricted) {
            // 将受限节点预先标记为已访问，DFS 时自然跳过
            vis[i] = true;
        }
        function<int(int)> dfs = [&](int i) {
            vis[i] = true;
            int ans = 1;
            for (int j : g[i]) {
                // 仅向未访问且不受限的相邻节点递归
                if (!vis[j]) {
                    ans += dfs(j);
                }
            }
            return ans;
        };
        // 从节点 0 开始统计连通块大小
        return dfs(0);
    }
};
