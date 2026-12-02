// clang-format off
// ============================================================================
// 2039. 网络空闲的时刻 - 方法一：BFS 求最短路 + 数学计算
//
// 【算法思路】
// 所有线路传输耗时均为 1 秒，从主服务器 0 出发做一次 BFS 即可求出每个数据服务器 v 到 0 的最短距离 d，首次收到回复的时刻为往返时间 t = 2d。
// 数据服务器 v 每隔 patience[v] 秒重发一次，直到时刻 t 收到首条回复前为止，因此最后一条重发消息的发出时刻为 ((t - 1) // patience[v]) * patience[v]。
// 该最后一条消息在经过往返时间 t 后到达 v，再过 1 秒（即 + 1 时刻）该节点彻底空闲；对所有数据服务器取最大值即为网络变为空闲的最早秒数。
//
// 【图示推演】
// 以 edges = [[0,1], [1,2]], patience = [0, 2, 1] 为例：
//   BFS 距离：节点 1 距离 d=1 (t=2), 节点 2 距离 d=2 (t=4)
//   节点 1：最后重发 (1//2)*2 = 0 -> 空闲时刻 0 + 2 + 1 = 3
//   节点 2：最后重发 (3//1)*1 = 3 -> 空闲时刻 3 + 4 + 1 = 8 ==> 返回 8
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n 为服务器数，m 为边数。
// 空间复杂度：O(n + m)。
// ============================================================================
// clang-format on

class Solution {
public:
    int networkBecomesIdle(vector<vector<int>>& edges, vector<int>& patience) {
        int n = patience.size();
        vector<int> g[n];
        for (auto& e : edges) {
            int u = e[0], v = e[1];
            // 根据边集构建无向图邻接表
            g[u].push_back(v);
            g[v].push_back(u);
        }
        queue<int> q{{0}};
        bool vis[n];
        memset(vis, false, sizeof(vis));
        vis[0] = true;
        int ans = 0, d = 0;
        while (!q.empty()) {
            ++d;
            // 当前层节点到主服务器 0 的往返耗时 t = 2 * d
            int t = d * 2;
            for (int i = q.size(); i; --i) {
                int u = q.front();
                q.pop();
                for (int v : g[u]) {
                    if (!vis[v]) {
                        vis[v] = true;
                        q.push(v);
                        // 计算节点 v 最后一条重发消息收回后进入空闲的时刻并取最大值
                        ans = max(ans, (t - 1) / patience[v] * patience[v] + t + 1);
                    }
                }
            }
        }
        return ans;
    }
};