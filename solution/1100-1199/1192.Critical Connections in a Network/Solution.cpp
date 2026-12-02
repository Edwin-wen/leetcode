// clang-format off
// ============================================================================
// 1192. 查找集群内的关键连接 - 方法一：Tarjan 算法求桥
// 【算法思路】
// 1. 关键连接即无向连通图中的「桥」：移除该边后图不再连通。构建邻接表后执行一次 Tarjan DFS，记录每个节点的访问时间戳 dfn[u] 与其子树能回溯到的最小时间戳 low[u]。
// 2. 遍历邻居 b 时跳过父节点 fa；若 b 未访问则递归并用 low[b] 更新 low[a]，若 low[b] > dfn[a] 说明 b 子树无法绕过边 (a, b) 回到 a 或更早祖先，故 (a, b) 为桥；若 b 已访问则用 dfn[b] 更新 low[a]。
// 【图示推演】
// n = 4, connections = [[0,1],[1,2],[2,0],[1,3]]
// DFS 0->1->2: dfn=[1,2,3,_], 2 通过返祖边连回 0 -> low[2]=1, low[1]=1
// 从 1 递归 3: dfn[3]=4, low[3]=4
// 回溯至 1: low[3]=4 > dfn[1]=2 -> 边 [1, 3] 为桥
// 【复杂度分析】
// 时间复杂度：O(n + m)，n 为节点数，m 为边数；空间复杂度：O(n + m)。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<int>> criticalConnections(int n, vector<vector<int>>& connections) {
        int now = 0;
        vector<int> dfn(n);
        vector<int> low(n);
        vector<int> g[n];
        for (auto& e : connections) {
            int a = e[0], b = e[1];
            g[a].push_back(b);
            g[b].push_back(a);
        }
        vector<vector<int>> ans;
        function<void(int, int)> tarjan = [&](int a, int fa) -> void {
            // 记录节点 a 的发现时间戳 dfn 与初始追溯值 low
            dfn[a] = low[a] = ++now;
            for (int b : g[a]) {
                if (b == fa) {
                    continue;
                }
                if (!dfn[b]) {
                    tarjan(b, a);
                    low[a] = min(low[a], low[b]);
                    // 子树 b 无法回溯到 a 及更早祖先，边 (a, b) 为桥
                    if (low[b] > dfn[a]) {
                        ans.push_back({a, b});
                    }
                } else {
                    // 遇到返祖边，用邻居的 dfn 更新当前节点 low
                    low[a] = min(low[a], dfn[b]);
                }
            }
        };
        tarjan(0, -1);
        return ans;
    }
};