// clang-format off
// ============================================================================
// 2378. 选择边来最大化树的得分 - 方法一：树形 DP
//
// 【算法思路】
// 定义 dfs(i) 返回二元组 (a, b)：a 表示节点 i 连向父节点的边被选中时，以 i 为根的子树内部能取得的最大边权和；b 表示节点 i 连向父节点的边不被选中时的最大边权和。
// 若选父边，则所有子边均不能选，故 a = sum(y_j)；若不选父边，则至多选一条子边 (i, j)，选中该子边带来的净增益为 x_j - y_j + w，故 b = sum(y_j) + max(0, max_j(x_j - y_j + w))。根节点无父边，答案为 dfs(0) 的第二项 b。
//
// 【图示推演】
// 示例：edges = [[-1,-1], [0,5], [0,10], [2,6], [2,4]]
//   叶节点 1, 3, 4 -> (0, 0)
//   节点 2 (子边 3:6, 4:4): a=0, b=max(0, 6, 4)=6 -> (0, 6)
//   节点 0 (子边 1:5, 2:10): sum(y)=6，增益 t=max(0, 0-0+5, 0-6+10)=5 -> b=6+5=11
//
// 【复杂度分析】
// 时间复杂度：O(n)，建树与树形 DFS 遍历每个节点一次。
// 空间复杂度：O(n)，用于邻接表及递归调用栈。
// ============================================================================
// clang-format on

class Solution {
public:
    long long maxScore(vector<vector<int>>& edges) {
        int n = edges.size();
        vector<vector<pair<int, int>>> g(n);
        for (int i = 1; i < n; ++i) {
            int p = edges[i][0], w = edges[i][1];
            g[p].emplace_back(i, w);
        }
        using ll = long long;
        using pll = pair<ll, ll>;
        function<pll(int)> dfs = [&](int i) -> pll {
            ll a = 0, b = 0, t = 0;
            for (auto& [j, w] : g[i]) {
                auto [x, y] = dfs(j);
                // 若选父边，所有子边都不能选，故累加子节点不选父边的值 y
                a += y;
                b += y;
                // 若不选父边，维护改选某条子边 (i, j) 带来的最大正增益 x - y + w
                t = max(t, x - y + w);
            }
            b += t;
            return make_pair(a, b);
        };
        // 根节点 0 没有父边，返回不选父边时的最大得分 b
        return dfs(0).second;
    }
};
