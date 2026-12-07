// clang-format off
// ============================================================================
// 2737. 找到最近的标记节点 - 方法一：朴素 Dijkstra 算法
//
// 【算法思路】
// 节点数 n 较小，使用邻接矩阵 g 存储有向带权图（重边取最小权值），初始化 dist[s] = 0，其余为正无穷。
// 运行朴素 Dijkstra 算法：共迭代 n 轮，每轮从未访问节点中选出距离最小者 t，标记已访问并用其出边松弛其余节点；最后在所有 marked 节点中取最小距离，若不可达返回 -1。
//
// 【图示推演】
// 以 n=4, edges=[[0,1,1],[1,2,3],[2,3,2],[0,3,4]], s=0, marked=[2,3] 为例：
//   初始: dist = [0, inf, inf, inf]
//   选 t=0: 松弛得 dist = [0, 1, inf, 4]
//   选 t=1: 松弛得 dist = [0, 1, 4, 4]
//   marked=[2,3] 中最小距离 = min(dist[2]=4, dist[3]=4) = 4
//
// 【复杂度分析】
// 时间复杂度：O(n^2 + m)，其中 n 为节点数，m 为边数。
// 空间复杂度：O(n^2)，邻接矩阵 g 的空间开销。
// ============================================================================
// clang-format on

class Solution {
    public int minimumDistance(int n, List<List<Integer>> edges, int s, int[] marked) {
        final int inf = 1 << 29;
        int[][] g = new int[n][n];
        for (var e : g) {
            Arrays.fill(e, inf);
        }
        for (var e : edges) {
            int u = e.get(0), v = e.get(1), w = e.get(2);
            // 构建邻接矩阵，存在重边时保留最小权重
            g[u][v] = Math.min(g[u][v], w);
        }
        int[] dist = new int[n];
        Arrays.fill(dist, inf);
        dist[s] = 0;
        boolean[] vis = new boolean[n];
        for (int i = 0; i < n; ++i) {
            int t = -1;
            for (int j = 0; j < n; ++j) {
                // 从未访问节点中选出当前 dist 最小的节点 t
                if (!vis[j] && (t == -1 || dist[t] > dist[j])) {
                    t = j;
                }
            }
            vis[t] = true;
            for (int j = 0; j < n; ++j) {
                // 以节点 t 为中转松弛所有出边
                dist[j] = Math.min(dist[j], dist[t] + g[t][j]);
            }
        }
        int ans = inf;
        for (int i : marked) {
            ans = Math.min(ans, dist[i]);
        }
        return ans >= inf ? -1 : ans;
    }
}