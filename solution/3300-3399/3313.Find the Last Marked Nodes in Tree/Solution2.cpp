// clang-format off
// ============================================================================
// 3313. 查找树中最后标记的节点 - 方法二：求树的直径 + 显式栈
// 【算法思路】
// 树上任意节点的最远点必为树直径的两个端点 a、b 之一。当树退化为链且 n = 10^5 时，递归 DFS 可能触发栈溢出，因此将三次遍历全部改为显式栈迭代实现。
// 三次显式栈遍历依次求出直径端点 a、各点到 a 的距离 dist2 及另一端点 b、各点到 b 的距离 dist3，最后对每个点 i 比较 dist2[i] 与 dist3[i] 取更远端点。
// 【图示推演】
// 显式栈保存 (当前节点 i, 父节点 fa)，避免重复回走
// 遍历 1 (起点 0) -> 最远点 a; 遍历 2 (起点 a) -> dist2 与最远点 b
// 遍历 3 (起点 b) -> dist3; 对每个 i 取 dist2[i] > dist3[i] ? a : b
// 【复杂度分析】
// 时间复杂度：O(n)，三次线性遍历。
// 空间复杂度：O(n)，用于邻接表、距离数组和显式栈。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> lastMarkedNodes(vector<vector<int>>& edges) {
        int n = edges.size() + 1;
        vector<vector<int>> g(n);
        for (const auto& e : edges) {
            int u = e[0], v = e[1];
            g[u].push_back(v);
            g[v].push_back(u);
        }
        auto dfs = [&](int start, vector<int>& dist) {
            // 用显式栈 (节点, 父节点) 迭代求单源树上距离，避免递归栈溢出
            vector<pair<int, int>> stk{{start, -1}};
            while (!stk.empty()) {
                auto [i, fa] = stk.back();
                stk.pop_back();
                for (int j : g[i]) {
                    if (j != fa) {
                        dist[j] = dist[i] + 1;
                        stk.emplace_back(j, i);
                    }
                }
            }
        };

        vector<int> dist1(n);
        // 前两次遍历依次确定树的直径两端 a 与 b 及 dist2
        dfs(0, dist1);
        int a = max_element(dist1.begin(), dist1.end()) - dist1.begin();

        vector<int> dist2(n);
        dfs(a, dist2);
        int b = max_element(dist2.begin(), dist2.end()) - dist2.begin();

        vector<int> dist3(n);
        dfs(b, dist3);

        vector<int> ans;
        for (int i = 0; i < n; ++i) {
            // 比较 dist2[i] 与 dist3[i] 选出距离最远的端点
            ans.push_back(dist2[i] > dist3[i] ? a : b);
        }
        return ans;
    }
};
