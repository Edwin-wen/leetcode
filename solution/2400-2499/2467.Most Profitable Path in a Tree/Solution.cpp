// clang-format off
// ============================================================================
// 2467. 树上最大得分和路径 - 方法一：两次 DFS
// 【算法思路】
// 树上任意两点间路径唯一，因此 Bob 从 bob 到根节点 0 的路径是固定的。先通过第一次 DFS 找出该路径，并记录 Bob 到达各节点的时间 ts[i]（未经过的节点设为哨兵 n）。
// 再通过第二次 DFS 模拟 Alice 从节点 0 向所有叶子节点移动，携带当前到达时间 t 与累计得分 v。
// 在节点 i 处：若 t < ts[i] 则 Alice 独得 amount[i]；若 t == ts[i] 则与 Bob 平分 amount[i]/2；若 t > ts[i] 则门已被打开得 0 分。到达叶子节点时更新最大净得分。
// 【图示推演】
// 树结构: 0 - 1 - 3 - 4 (bob=3), 1 - 2
// 第一次 DFS (Bob 路线 3->1->0):
//   ts[3]=0, ts[1]=1, ts[0]=2, 其余 ts[2]=ts[4]=n
// 第二次 DFS (Alice 从 0 出发):
//   0 (t=0 < ts[0]=2): 独得 amount[0]
//   1 (t=1 == ts[1]=1): 平分 amount[1]/2
//   ├─ 2 (t=2 < n, 叶子): 独得 amount[2] -> 更新 ans
//   └─ 3 (t=2 > ts[3]=0): 门已开(+0) -> 4 (t=3 < n, 叶子): 独得 amount[4] -> 更新 ans
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为树中节点数，建图与两次 DFS 各访问每个节点至多一次。
// 空间复杂度：O(n)，邻接表、时间数组及递归栈空间均为 O(n)。
// ============================================================================
// clang-format on

class Solution {
public:
    int mostProfitablePath(vector<vector<int>>& edges, int bob, vector<int>& amount) {
        int n = edges.size() + 1;
        vector<vector<int>> g(n);
        for (auto& e : edges) {
            int a = e[0], b = e[1];
            g[a].emplace_back(b);
            g[b].emplace_back(a);
        }
        // 初始化 Bob 到达时间为哨兵 n，表示未经过该节点
        vector<int> ts(n, n);
        function<bool(int i, int fa, int t)> dfs1 = [&](int i, int fa, int t) -> bool {
            if (i == 0) {
                ts[i] = t;
                return true;
            }
            for (int j : g[i]) {
                // 若子树能到达节点 0，说明 j 在 Bob 的唯一路径上，记录其到达时间
                if (j != fa && dfs1(j, i, t + 1)) {
                    ts[j] = min(ts[j], t + 1);
                    return true;
                }
            }
            return false;
        };
        dfs1(bob, -1, 0);
        ts[bob] = 0;
        int ans = INT_MIN;
        function<void(int i, int fa, int t, int v)> dfs2 = [&](int i, int fa, int t, int v) {
            // Alice 与 Bob 同时到达，平分当前节点得分
            if (t == ts[i])
                v += amount[i] >> 1;
            // Alice 先于 Bob 到达，独享当前节点得分
            else if (t < ts[i])
                v += amount[i];
            // 仅与父节点相连，说明 i 为叶子节点，更新最大得分
            if (g[i].size() == 1 && g[i][0] == fa) {
                ans = max(ans, v);
                return;
            }
            for (int j : g[i])
                if (j != fa) dfs2(j, i, t + 1, v);
        };
        dfs2(0, -1, 0, 0);
        return ans;
    }
};
