// clang-format off
// ============================================================================
// 1443. 收集树上所有苹果的最少时间 - 方法二：显式栈后序遍历
// 【算法思路】
// 当树退化为长度为 10^5 的链时，递归 DFS 可能导致栈溢出，因此改用显式栈模拟后序遍历。
// 栈中存储三元组 (u, fa, state)：state=0 表示首次访问，先压入 (u, fa, 1) 再压入所有非父邻居；state=1 表示子树已处理完毕，汇总子节点代价 nxt，若当前节点有苹果或 nxt > 0，则 cost[u] = nxt + (u == 0 ? 0 : 2)。
// 【图示推演】
// 树：0 - 1 - 4(苹果), 0 - 2(苹果)
// 后序弹出顺序：4 -> 1 -> 2 -> 0
// cost[4] = 2 -> cost[1] = 2 + 2 = 4; cost[2] = 2 -> cost[0] = 4 + 2 = 6
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，避免递归爆栈。
// ============================================================================
// clang-format on

class Solution {
public:
    int minTime(int n, vector<vector<int>>& edges, vector<bool>& hasApple) {
        vector<vector<int>> g(n);
        for (auto& e : edges) {
            int u = e[0], v = e[1];
            g[u].push_back(v);
            g[v].push_back(u);
        }
        vector<int> cost(n);
        vector<array<int, 3>> stk{{0, -1, 0}};
        while (!stk.empty()) {
            auto [u, fa, state] = stk.back();
            stk.pop_back();
            if (state == 0) {
                // 首次访问：压入后序结算状态 state=1，再压入所有子节点
                stk.push_back({u, fa, 1});
                for (int v : g[u]) {
                    if (v != fa) {
                        stk.push_back({v, u, 0});
                    }
                }
            } else {
                int nxt = 0;
                for (int v : g[u]) {
                    if (v != fa) {
                        // 后序结算：汇总所有子树的往返耗时
                        nxt += cost[v];
                    }
                }
                if (hasApple[u] || nxt) {
                    // 有苹果或子树有耗时时，非根节点需额外加上往返父节点的 2 秒
                    cost[u] = u == 0 ? nxt : nxt + 2;
                }
            }
        }
        return cost[0];
    }
};
