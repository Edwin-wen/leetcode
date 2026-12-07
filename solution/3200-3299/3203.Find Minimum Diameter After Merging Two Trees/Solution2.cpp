// clang-format off
// ============================================================================
// 3203. 合并两棵树后的最小直径 - 方法二：两次显式栈
//
// 【算法思路】
// 与方法一数学结论相同：合并后的最小直径为 max(d1, d2, ceil(d1/2) + ceil(d2/2) + 1)。
// 为避免当树退化为长度为 10^5 的长链时递归 DFS 发生栈溢出，改用显式栈迭代实现求最远点函数 farthest(start)。
// 对每棵树调用两次 farthest：先从节点 0 找到最远端点 a，再从 a 出发找到最远距离即为直径。
//
// 【图示推演】
//   farthest(0): 栈中维护 (当前节点 i, 父节点 fa, 距离 t)，弹出并压入邻接点，记录最大 t 及端点 a
//   farthest(a): 从直径一端 a 出发再次迭代遍历，记录的最大距离即为树直径
//   合并答案: max(d1, d2, (d1 + 1) / 2 + (d2 + 1) / 2 + 1)
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，空间复杂度：O(n + m)，其中 n 和 m 分别为两棵树的节点数。
// ============================================================================
// clang-format on

class Solution {
public:
    int minimumDiameterAfterMerge(vector<vector<int>>& edges1, vector<vector<int>>& edges2) {
        int d1 = treeDiameter(edges1);
        int d2 = treeDiameter(edges2);
        // 取两原树直径与连接两树中心后跨树直径的最大值
        return max({d1, d2, (d1 + 1) / 2 + (d2 + 1) / 2 + 1});
    }

    int treeDiameter(vector<vector<int>>& edges) {
        int n = edges.size() + 1;
        vector<vector<int>> g(n);
        for (auto& e : edges) {
            int u = e[0], v = e[1];
            g[u].push_back(v);
            g[v].push_back(u);
        }
        auto farthest = [&](int start) {
            int ans = 0, node = start;
            vector<array<int, 3>> stk{{start, -1, 0}};
            // 使用显式栈迭代遍历树，避免长链递归栈溢出
            while (!stk.empty()) {
                auto [i, fa, t] = stk.back();
                stk.pop_back();
                if (ans < t) {
                    ans = t;
                    node = i;
                }
                for (int j : g[i]) {
                    if (j != fa) {
                        stk.push_back({j, i, t + 1});
                    }
                }
            }
            return pair<int, int>{ans, node};
        };
        // 两次显式栈搜索求出树的直径
        int a = farthest(0).second;
        return farthest(a).first;
    }
};
