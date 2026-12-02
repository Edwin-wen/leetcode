// clang-format off
// ============================================================================
// 834. 树中距离之和 - 方法一：换根 DP（递归 DFS）
// 【算法思路】
// 对每个节点单独 DFS 求距离和需 O(n^2)，利用换根 DP 只需两遍 DFS 即可在线性时间求出所有节点的答案。
// 第一遍 dfs1(0, -1, 0)：以节点 0 为根，累加每个节点到 0 的深度 d 得到 ans[0]，并自底向上计算每个节点的子树节点数 size[i]。
// 第二遍 dfs2(i, fa, t)：已知当前根 i 的距离和为 t，将根从 i 换到子节点 j 时，j 子树内的 size[j] 个节点距离均减 1，其余 n - size[j] 个节点距离均加 1，故 ans[j] = t - size[j] + (n - size[j])。
// 【图示推演】
// 以 n = 6, edges = [[0,1],[0,2],[2,3],[2,4],[2,5]] 为例：
//   dfs1 后: ans[0] = 1+1+2+2+2 = 8，size = [6, 1, 4, 1, 1, 1]
//   dfs2 换根:
//     0 -> 1: ans[1] = 8 - 1 + (6 - 1) = 12
//     0 -> 2: ans[2] = 8 - 4 + (6 - 4) = 6
//     2 -> 3/4/5: ans[3]=ans[4]=ans[5] = 6 - 1 + (6 - 1) = 10。
// 【复杂度分析】
// 时间复杂度：O(n)，两遍 DFS 各访问每个节点与每条边一次。
// 空间复杂度：O(n)，用于存储邻接表、size 数组及递归栈。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> sumOfDistancesInTree(int n, vector<vector<int>>& edges) {
        vector<vector<int>> g(n);
        for (auto& e : edges) {
            int a = e[0], b = e[1];
            g[a].push_back(b);
            g[b].push_back(a);
        }
        vector<int> ans(n);
        vector<int> size(n);

        function<void(int, int, int)> dfs1 = [&](int i, int fa, int d) {
            // 第一遍 DFS：累加节点深度得到 ans[0]，并自底向上统计子树大小 size
            ans[0] += d;
            size[i] = 1;
            for (int& j : g[i]) {
                if (j != fa) {
                    dfs1(j, i, d + 1);
                    size[i] += size[j];
                }
            }
        };

        function<void(int, int, int)> dfs2 = [&](int i, int fa, int t) {
            ans[i] = t;
            for (int& j : g[i]) {
                if (j != fa) {
                    // 换根转移：j 子树内距离各减 1，树外节点距离各加 1
                    dfs2(j, i, t - size[j] + n - size[j]);
                }
            }
        };

        // 先以 0 为根求 ans[0] 与 size，再换根推出全部节点答案
        dfs1(0, -1, 0);
        dfs2(0, -1, ans[0]);
        return ans;
    }
};
