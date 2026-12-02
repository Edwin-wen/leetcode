// clang-format off
// ============================================================================
// 2368. 受限条件下可到达节点的数目 - 方法三：显式栈 DFS
//
// 【算法思路】
// 当树退化为长度为 n = 10^5 的链时，递归 DFS 可能导致栈溢出，因此改用显式栈模拟深度优先遍历。
// 同样先将受限节点标记在 vis 中，初始将 0 压栈；循环弹栈，若未访问则标记已访问、答案加一，并将所有未访问邻居压栈。
//
// 【图示推演】
// 示例：n = 7, restricted = [4, 5]
//   初始 vis={4, 5}, stk=[0], ans=0
//   弹 0 -> 标访 ans=1, 压 1 | 弹 1 -> 标访 ans=2, 压 2, 3
//   弹 3 -> 标访 ans=3 | 弹 2 -> 标访 ans=4 -> 栈空返回 4
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点与边至多处理一次。
// 空间复杂度：O(n)，用于邻接表、访问数组和显式栈。
// ============================================================================
// clang-format on

class Solution {
public:
    int reachableNodes(int n, vector<vector<int>>& edges, vector<int>& restricted) {
        vector<vector<int>> g(n);
        vector<int> vis(n);
        for (auto& e : edges) {
            int a = e[0], b = e[1];
            g[a].emplace_back(b);
            g[b].emplace_back(a);
        }
        for (int i : restricted) {
            // 将受限节点预先标记为已访问
            vis[i] = true;
        }
        int ans = 0;
        vector<int> stk{0};
        while (!stk.empty()) {
            int i = stk.back();
            // 使用显式栈弹出节点，避免链状树递归爆栈
            stk.pop_back();
            if (vis[i]) {
                continue;
            }
            vis[i] = true;
            ++ans;
            for (int j : g[i]) {
                // 将未访问邻居压栈继续深度遍历
                if (!vis[j]) {
                    stk.emplace_back(j);
                }
            }
        }
        return ans;
    }
};
