// clang-format off
// ============================================================================
// 1466. 重新规划路线 - 方法三：显式栈
// 【算法思路】
// 当树退化为长度为 50000 的链时，递归 DFS 可能导致调用栈溢出；而每条边的翻转代价在离开父节点时即可直接累加。
// 使用显式栈保存 (当前节点, 父节点) 二元组，从 (0, -1) 出发迭代遍历整棵树，对非父节点的邻点累加边权并压栈。
// 【图示推演】
// 初始栈 stk = [(0, -1)], ans = 0
// 弹出 (0, -1): 邻点 1(权1) 和 4(权0) 入栈, ans = 1
// 弹出 (4, 0): 邻点 5(权1) 入栈, ans = 2; 弹出 (5, 4): 无新邻点
// 弹出 (1, 0) -> 3(权1, ans=3) -> 2(权0, ans=3), 栈空返回 3
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为城市数量。
// ============================================================================
// clang-format on

class Solution {
public:
    int minReorder(int n, vector<vector<int>>& connections) {
        vector<vector<pair<int, int>>> g(n);
        for (auto& e : connections) {
            int a = e[0], b = e[1];
            // 正向边权 1（需反转），反向边权 0（无需反转）
            g[a].emplace_back(b, 1);
            g[b].emplace_back(a, 0);
        }
        int ans = 0;
        // 显式栈存储 (当前节点, 父节点)，避免链状树递归爆栈
        vector<pair<int, int>> stk{{0, -1}};
        while (!stk.empty()) {
            auto cur = stk.back();
            stk.pop_back();
            int a = cur.first, fa = cur.second;
            for (auto& [b, c] : g[a]) {
                if (b != fa) {
                    // 累加边权并将子节点压栈继续遍历
                    ans += c;
                    stk.emplace_back(b, a);
                }
            }
        }
        return ans;
    }
};
