// clang-format off
// ============================================================================
// 323. 无向图中连通分量的数目 - 方法四：显式栈（迭代 DFS）
//
// 【算法思路】
// 当无向图存在长链时，递归 DFS 可能触发栈溢出或超过语言递归深度限制。
// 因此改用显式栈模拟深度优先遍历：遇到未访问节点 i 时将连通分量数加 1，先将 i 标记为已访问再压入栈；每次弹出栈顶 u，遍历其邻居 v，将未访问的 v 立即标记并压栈，避免节点重复入栈。
//
// 【图示推演】
// 以 n = 5, edges = [[0,1], [1,2], [3,4]] 为例：
//   i=0 未访问: ans=1, vis[0]=true, stk=[0]
//     弹出 0 -> 标记并压入 1 (stk=[1]) -> 弹出 1 -> 标记并压入 2 (stk=[2]) -> 弹出 2
//   i=3 未访问: ans=2, vis[3]=true, stk=[3]
//     弹出 3 -> 标记并压入 4 (stk=[4]) -> 弹出 4 -> 最终返回 2
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，每条无向边和每个节点均只处理常数次。
// 空间复杂度：O(n + m)，用于存储邻接表、访问数组与显式栈。
// ============================================================================
// clang-format on

class Solution {
public:
    int countComponents(int n, vector<vector<int>>& edges) {
        vector<vector<int>> g(n);
        // 构建无向邻接表
        for (auto& e : edges) {
            int a = e[0], b = e[1];
            g[a].push_back(b);
            g[b].push_back(a);
        }
        vector<char> vis(n);
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            // 已访问节点直接跳过
            if (vis[i]) {
                continue;
            }
            ++ans;
            // 开启新连通块并用显式栈迭代扩展
            vector<int> stk = {i};
            vis[i] = 1;
            while (!stk.empty()) {
                int u = stk.back();
                stk.pop_back();
                for (int v : g[u]) {
                    // 未访问邻居入栈前先标记，防止多次入栈
                    if (!vis[v]) {
                        vis[v] = 1;
                        stk.push_back(v);
                    }
                }
            }
        }
        return ans;
    }
};
