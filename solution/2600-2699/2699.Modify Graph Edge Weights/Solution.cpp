// clang-format off
// ============================================================================
// 2699. 修改图中的边权 - 方法一：贪心 + 多次 Dijkstra 最短路
//
// 【算法思路】
// 先忽略所有边权为 -1 的边跑一次 Dijkstra 求最短路 d：若 d < target，说明仅靠不可修改的正权边就已经比 target 更短，无解；若 d == target，只需将所有 -1 边设为极大值 inf = 2e9 即可。
// 若 d > target，则逐条激活 -1 边（先暂设为最小正权 1）并重新跑 Dijkstra：一旦出现 d <= target，说明当前边必在新的最短路上，将其边权补足 target - d 使最短路恰好等于 target，并将剩余未处理的 -1 边全部封顶为 inf。
//
// 【图示推演】
// 示例：n = 5, edges = [[4,1,-1],[2,0,-1],[0,3,-1],[4,3,-1]], source = 0, dest = 1, target = 5
// 1. 初始忽略全部 -1 边：d = inf > 5
// 2. 依次将 [4,1], [2,0], [0,3] 设为 1：图仍不连通，d = inf > 5
// 3. 将 [4,3] 设为 1：路径 0-3-4-1 连通，d = 3 <= 5 -> 令 [4,3] 边权 += 5 - 3 = 3，ok = true
// 4. 最终最短路 0->3(1)->4(3)->1(1) = 5，返回修改后的边集
//
// 【复杂度分析】
// - 时间复杂度：O(m * n^2)，m 为边数，最多对每条 -1 边跑一次朴素 O(n^2) Dijkstra。
// - 空间复杂度：O(n^2)，用于存储邻接矩阵 g 及距离数组 dist。
// ============================================================================
// clang-format on

using ll = long long;
const int inf = 2e9;

class Solution {
public:
    vector<vector<int>> modifiedGraphEdges(int n, vector<vector<int>>& edges, int source, int destination, int target) {
        ll d = dijkstra(edges, n, source, destination);
        // 仅靠原有正权边最短路已小于 target，无法通过修改 -1 边增大最短路
        if (d < target) {
            return {};
        }
        bool ok = d == target;
        for (auto& e : edges) {
            if (e[2] > 0) {
                continue;
            }
            if (ok) {
                // 已达成目标最短路，将剩余 -1 边设为上限 inf 防止抄近路
                e[2] = inf;
                continue;
            }
            e[2] = 1;
            d = dijkstra(edges, n, source, destination);
            if (d <= target) {
                ok = true;
                // 当前边使最短路首次 <= target，将差值补到该边使其恰好等于 target
                e[2] += target - d;
            }
        }
        return ok ? edges : vector<vector<int>>{};
    }

    ll dijkstra(vector<vector<int>>& edges, int n, int src, int dest) {
        ll g[n][n];
        ll dist[n];
        bool vis[n];
        for (int i = 0; i < n; ++i) {
            fill(g[i], g[i] + n, inf);
            dist[i] = inf;
            vis[i] = false;
        }
        dist[src] = 0;
        for (auto& e : edges) {
            int a = e[0], b = e[1], w = e[2];
            if (w == -1) {
                continue;
            }
            g[a][b] = w;
            g[b][a] = w;
        }
        for (int i = 0; i < n; ++i) {
            int k = -1;
            for (int j = 0; j < n; ++j) {
                if (!vis[j] && (k == -1 || dist[j] < dist[k])) {
                    k = j;
                }
            }
            vis[k] = true;
            for (int j = 0; j < n; ++j) {
                // 朴素 Dijkstra 松弛当前最近节点 k 的所有邻接点
                dist[j] = min(dist[j], dist[k] + g[k][j]);
            }
        }
        return dist[dest];
    }
};