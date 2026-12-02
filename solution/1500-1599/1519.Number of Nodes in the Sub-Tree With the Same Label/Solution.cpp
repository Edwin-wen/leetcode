// clang-format off
// ============================================================================
// 1519. 子树中标签相同的节点数 - 方法一：DFS
// 【算法思路】
// 将树边建为无向邻接表，从根节点 0 进行一次 DFS，并维护全局数组 cnt 统计各字母的累计出现次数。
// 进入节点 i 时先令 ans[i] -= cnt[k] 记录进入前的快照，再将 cnt[k] 加 1 并递归遍历所有子节点；离开节点 i 时再令 ans[i] += cnt[k]。
// 离开与进入时的计数差值即为以 i 为根的子树中与 labels[i] 相同标签的节点总数。
// 【图示推演】
// 以树 0(a)-1(b), 0(a)-2(a) 为例：
//   进入 0(a): ans[0] = -0, cnt[a] = 1
//     进入 1(b): ans[1] = -0, cnt[b] = 1 -> 离开 1(b): ans[1] += 1 -> ans[1] = 1
//     进入 2(a): ans[2] = -1, cnt[a] = 2 -> 离开 2(a): ans[2] += 2 -> ans[2] = 1
//   离开 0(a): ans[0] += 2 -> ans[0] = 2 -> 返回 [2, 1, 1]。
// 【复杂度分析】
// 时间复杂度：O(n)，n 为节点数，每个节点与每条边仅访问一次。
// 空间复杂度：O(n)，邻接表与递归栈开销 O(n)，计数数组仅 O(26)。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> countSubTrees(int n, vector<vector<int>>& edges, string labels) {
        vector<vector<int>> g(n);
        for (auto& e : edges) {
            int a = e[0], b = e[1];
            g[a].push_back(b);
            g[b].push_back(a);
        }
        vector<int> ans(n);
        int cnt[26]{};
        function<void(int, int)> dfs = [&](int i, int fa) {
            int k = labels[i] - 'a';
            // 进入子树前减去当前计数，作为进入快照
            ans[i] -= cnt[k];
            // 将当前节点的标签计入全局频次
            cnt[k]++;
            for (int& j : g[i]) {
                if (j != fa) {
                    dfs(j, i);
                }
            }
            // 离开子树时加上最新计数，差值即为子树内同标签数
            ans[i] += cnt[k];
        };
        dfs(0, -1);
        return ans;
    }
};
