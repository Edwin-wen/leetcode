// clang-format off
// ============================================================================
// 3778. 排除一个最大权重边的最小距离 - 方法一：Dijkstra 算法
// 【算法思路】
// 路径代价为边权和减去其中一条最大边，等价于从 0 到 n-1 的路径中，恰好有一次机会将某条经过的边权免费视为 0（因为免费删去任意边中，删最大边一定最优）。
// 采用分层图 Dijkstra：定义 dist[u][used] 表示到达节点 u 且免费机会使用状态为 used（0 未使用，1 已使用）的最小开销。
// 使用小根堆维护三元组 (cur, u, used)，每次取出最小代价状态并松弛邻边：既可以正常支付边权 w，也可以在 used == 0 时消耗免费机会以 0 代价转移到 (v, 1)。
// 【图示推演】
// 以 n = 3, edges = [[0,1,1], [1,2,1], [0,2,50000]] 为例：
// 初始入队: (0, u=0, used=0)
// 从 u=0 松弛边 (0,2,50000): 正常 -> (50000, 2, 0)；免费 -> (0, 2, 1)
// 从 u=0 松弛边 (0,1,1): 正常 -> (1, 1, 0)；免费 -> (0, 1, 1)
// 堆顶弹出 (0, u=2, used=1)，已到达终点且用过免费机会 -> 返回 0
// 【复杂度分析】
// 时间复杂度：O((n + m) log n)，分层图有 2n 个状态与 3m 条有向转移，其中 m 为边数。
// 空间复杂度：O(n + m)，用于存储邻接表、距离数组和优先队列。
// ============================================================================
// clang-format on

class Solution {
    public long minCostExcludingMax(int n, int[][] edges) {
        List<int[]>[] g = new ArrayList[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (int[] e : edges) {
            int u = e[0], v = e[1], w = e[2];
            g[u].add(new int[] {v, w});
            g[v].add(new int[] {u, w});
        }

        long inf = Long.MAX_VALUE / 4;
        // dist[u][0/1] 记录到达节点 u 且未用/已用免费机会的最小代价
        long[][] dist = new long[n][2];
        for (int i = 0; i < n; i++) {
            dist[i][0] = inf;
            dist[i][1] = inf;
        }
        dist[0][0] = 0;

        PriorityQueue<long[]> pq = new PriorityQueue<>(Comparator.comparingLong(a -> a[0]));
        pq.add(new long[] {0, 0, 0});

        while (!pq.isEmpty()) {
            long[] t = pq.poll();
            long cur = t[0];
            int u = (int) t[1];
            int used = (int) t[2];

            if (cur > dist[u][used]) {
                continue;
            }
            // 小根堆首次弹出终点且 used == 1 时直接返回答案
            if (u == n - 1 && used == 1) {
                return cur;
            }

            for (int[] ed : g[u]) {
                int v = ed[0], w = ed[1];
                long nxt = cur + w;
                if (nxt < dist[v][used]) {
                    // 常规转移：支付边权 w 更新 dist[v][used]
                    dist[v][used] = nxt;
                    pq.add(new long[] {nxt, v, used});
                }

                if (used == 0) {
                    // 免费转移：used == 0 时可令当前边权为 0 更新 dist[v][1]
                    nxt = cur;
                    if (nxt < dist[v][1]) {
                        dist[v][1] = nxt;
                        pq.add(new long[] {nxt, v, 1});
                    }
                }
            }
        }

        return dist[n - 1][1];
    }
}
