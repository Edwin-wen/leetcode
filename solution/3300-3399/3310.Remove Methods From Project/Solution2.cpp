// clang-format off
// ============================================================================
// 3310. 移除可疑的方法 - 方法二：两次显式栈
// 【算法思路】
// 当调用链长度达到 n = 10^5 时，递归 DFS 可能导致调用栈溢出，因此改用显式栈实现两次图遍历。
// 第一次用显式栈从 k 沿有向图 g 标记可疑集合 suspicious；第二次从所有非可疑节点出发，用显式栈沿无向图 f 将可达节点撤销可疑标记，最后收集所有非可疑节点。
// 【图示推演】
// n = 5, k = 0, invocations = [[1,2],[0,2],[0,1],[3,4]]
// 显式栈 1 (有向图 g, 起点 0): 标记 suspicious = {0, 1, 2}
// 显式栈 2 (无向图 f, 非可疑起点 3): 仅访问 {3, 4}，未触及 {0, 1, 2}
// 最终移除 {0, 1, 2}，返回 [3, 4]
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n 为方法数，m 为调用关系数。
// 空间复杂度：O(n + m)，用于邻接表与显式栈。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> remainingMethods(int n, int k, vector<vector<int>>& invocations) {
        vector<vector<int>> f(n), g(n);
        for (const auto& e : invocations) {
            int a = e[0], b = e[1];
            f[a].push_back(b);
            f[b].push_back(a);
            g[a].push_back(b);
        }
        vector<char> suspicious(n), vis(n);
        suspicious[k] = 1;
        vector<int> stk{k};
        // 第一次显式栈遍历：沿有向图 g 标记从 k 可达的所有可疑方法
        while (!stk.empty()) {
            int i = stk.back();
            stk.pop_back();
            for (int j : g[i]) {
                if (!suspicious[j]) {
                    suspicious[j] = 1;
                    stk.push_back(j);
                }
            }
        }
        for (int i = 0; i < n; ++i) {
            if (suspicious[i] || vis[i]) {
                continue;
            }
            vis[i] = 1;
            stk.push_back(i);
            // 第二次显式栈遍历：从非可疑方法沿无向图 f 撤销可达节点的可疑标记
            while (!stk.empty()) {
                int u = stk.back();
                stk.pop_back();
                for (int j : f[u]) {
                    if (!vis[j]) {
                        suspicious[j] = 0;
                        vis[j] = 1;
                        stk.push_back(j);
                    }
                }
            }
        }
        vector<int> ans;
        // 收集最终仍为非可疑的方法编号
        for (int i = 0; i < n; ++i) {
            if (!suspicious[i]) {
                ans.push_back(i);
            }
        }
        return ans;
    }
};
