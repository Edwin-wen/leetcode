// clang-format off
// ============================================================================
// 2378. 选择边来最大化树的得分 - 方法二：树形 DP + 显式栈
//
// 【算法思路】
// 与方法一状态定义完全相同：down[i] = (a, b) 分别记录节点 i 的父边被选/不被选时的子树最大边权和。
// 为避免链状树（n <= 10^5）导致递归栈溢出，使用显式栈按 (节点, 状态) 模拟后序遍历：首次出栈（state=0）时重新压入 (i, 1) 再压入所有子节点 (j, 0)；二次出栈（state=1）时所有子节点已计算完毕，汇总更新 down[i]。
//
// 【图示推演】
// 后序栈过程：初始 stk = [(0, 0)]
// 1. 弹 (0,0) -> 压 (0,1), (1,0), (2,0) -> 先处理子树 2、子树 1
// 2. 弹 (2,1) -> 汇总子节点 3, 4 得 down[2] = (0, 6)
// 3. 弹 (0,1) -> 汇总子节点 1, 2 得 down[0] = (6, 11) -> 返回 11
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点入栈出栈各两次。
// 空间复杂度：O(n)，用于邻接表、down 状态数组和显式栈。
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
        vector<pair<ll, ll>> down(n);
        vector<array<int, 2>> stk{{0, 0}};
        while (!stk.empty()) {
            auto [i, state] = stk.back();
            stk.pop_back();
            if (state == 0) {
                // 首次访问压入退出标记 (i, 1) 与子节点，实现非递归后序遍历
                stk.push_back({i, 1});
                for (auto& [j, w] : g[i]) {
                    stk.push_back({j, 0});
                }
            } else {
                ll a = 0, b = 0, t = 0;
                for (auto& [j, w] : g[i]) {
                    auto [x, y] = down[j];
                    a += y;
                    b += y;
                    // 所有子节点就绪后，计算至多选一条子边的最大增益
                    t = max(t, x - y + w);
                }
                b += t;
                down[i] = {a, b};
            }
        }
        // 返回根节点不选父边时的最大边权和
        return down[0].second;
    }
};
