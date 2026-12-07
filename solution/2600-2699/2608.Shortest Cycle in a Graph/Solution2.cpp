// clang-format off
// ============================================================================
// 2608. 图中的最短环 - 方法二：枚举点 + BFS
// 【题目描述】
// 现有一个含 n 个顶点的 双向 图，每个顶点按从 0 到 n - 1 标记。图中的边由二维整数数组 edges 表示，其中 edges[i] = [u_i, v_i] 表示顶点 u_i 和 v_i 之间存在一条边。每对顶点最多通过一条边连接，并且不存在与自身相连的顶点。
//
// 返回图中 最短 环的长度。如果不存在环，则返回 -1 。
//
// 环 是指以同一节点开始和结束，并且路径中的每条边仅使用一次。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：n = 7, edges = [[0,1],[1,2],[2,0],[3,4],[4,5],[5,6],[6,3]]
// 输出：3
// 解释：长度最小的循环是：0 -> 1 -> 2 -> 0
//
// 示例 2：
//
// [图示见题面]
//
// 输入：n = 4, edges = [[0,1],[0,2]]
// 输出：-1
// 解释：图中不存在循环
//
// 提示：
//
// - 2 <= n <= 1000
//
// - 1 <= edges.length <= 1000
//
// - edges[i].length == 2
//
// - 0 <= u_i, v_i < n
//
// - u_i != v_i
//
// - 不存在重复的边
//
// 【算法思路】
// 构建无向图邻接表 g 后，枚举每个顶点作为源点执行 BFS，队列中同时记录当前节点 u 及其父节点 fa。
// BFS 扩展邻居 v 时，若 v 未访问过则更新 dist[v] = dist[u] + 1 并入队；
// 若 v 已访问过且 v != fa，说明从源点出发存在两条不同路径到达 (u, v)，闭合出一个环，长度为 dist[u] + dist[v] + 1，更新全局最小值。
// 【图示推演】
// 从源点 0 出发 BFS (环 0-1-2-0)：
//   出队 (0, fa=-1): 扩展 1(dist=1, fa=0), 2(dist=1, fa=0)
//   出队 (1, fa=0): 邻居 2 已访问且 2 != 0 -> 环长 = dist[1] + dist[2] + 1 = 3
//   枚举所有源点取最小环长，若仍为无穷大则返回 -1
// 【复杂度分析】
// 时间复杂度：O(n * (n + m))，其中 n 为顶点数，m 为边数。
// 空间复杂度：O(n + m)。
// ============================================================================
// clang-format on

class Solution {
public:
    int findShortestCycle(int n, vector<vector<int>>& edges) {
        vector<vector<int>> g(n);
        for (auto& e : edges) {
            int u = e[0], v = e[1];
            g[u].push_back(v);
            g[v].push_back(u);
        }
        const int inf = 1 << 30;
        auto bfs = [&](int u) -> int {
            int dist[n];
            memset(dist, -1, sizeof(dist));
            dist[u] = 0;
            queue<pair<int, int>> q;
            // BFS 队列存储 (当前节点, 父节点) 二元组
            q.emplace(u, -1);
            int ans = inf;
            while (!q.empty()) {
                auto p = q.front();
                u = p.first;
                int fa = p.second;
                q.pop();
                for (int v : g[u]) {
                    if (dist[v] < 0) {
                        dist[v] = dist[u] + 1;
                        q.emplace(v, u);
                    // 遇到非父节点的已访问邻居，说明形成环，更新最短环长
                    } else if (v != fa) {
                        ans = min(ans, dist[u] + dist[v] + 1);
                    }
                }
            }
            return ans;
        };
        int ans = inf;
        // 以每个顶点为源点运行 BFS 取最小环长
        for (int i = 0; i < n; ++i) {
            ans = min(ans, bfs(i));
        }
        return ans < inf ? ans : -1;
    }
};