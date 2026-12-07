// clang-format off
// ============================================================================
// 2608. 图中的最短环 - 方法一：枚举删除的边 + BFS
// 【算法思路】
// 先根据 edges 构建无向图的邻接表 g。图中任意一个环都必然包含某条边 (u, v)。
// 枚举每条边 (u, v)，在逻辑上忽略该边后，以 u 为起点做一次 BFS 求到 v 的最短路径长度 dist[v]。
// 若 v 可达，则这条最短路径加上被忽略的边 (u, v) 就构成包含该边的最短环，长度为 dist[v] + 1，对所有边取最小值即可。
// 【图示推演】
// edges = [[0,1],[1,2],[2,0]]：
//   忽略边 (0,1)，从 0 做 BFS：0 -> 2 (dist=1) -> 1 (dist=2)
//   包含边 (0,1) 的最短环长度 = dist[1] + 1 = 3
//   若无任何边能通过其他路径连通，返回 -1
// 【复杂度分析】
// 时间复杂度：O(m * (n + m))，其中 n 为顶点数，m 为边数。
// 空间复杂度：O(n + m)，用于存储邻接表和 BFS 队列与距离数组。
// ============================================================================
// clang-format on

class Solution {
    private List<Integer>[] g;
    private final int inf = 1 << 30;

    public int findShortestCycle(int n, int[][] edges) {
        g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        // 构建无向图邻接表
        for (var e : edges) {
            int u = e[0], v = e[1];
            g[u].add(v);
            g[v].add(u);
        }
        int ans = inf;
        for (var e : edges) {
            int u = e[0], v = e[1];
            // 枚举每条边，删除后通过 BFS 求含该边的最短环
            ans = Math.min(ans, bfs(u, v));
        }
        return ans < inf ? ans : -1;
    }

    private int bfs(int u, int v) {
        int[] dist = new int[g.length];
        Arrays.fill(dist, inf);
        dist[u] = 0;
        Deque<Integer> q = new ArrayDeque<>();
        q.offer(u);
        while (!q.isEmpty()) {
            int i = q.poll();
            for (int j : g[i]) {
                // 忽略当前删除的边 (u, v) 及已访问过的顶点
                if ((i == u && j == v) || (i == v && j == u) || dist[j] != inf) {
                    continue;
                }
                dist[j] = dist[i] + 1;
                q.offer(j);
            }
        }
        return dist[v] + 1;
    }
}