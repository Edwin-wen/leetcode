// clang-format off
// ============================================================================
// 3977. 有限电量到达目标节点的最少时间 - 方法一：堆优化 Dijkstra
// 【算法思路】
// 本题是带电量约束的最短路问题，将状态扩展为 (节点 u, 剩余电量 p)，定义 dist[u][p] 为到达节点 u 且剩余电量为 p 的最少时间。
// 使用最小堆维护三元组 (d, -p, u)：优先按时间 d 从小到大出队；当时间 d 相同时，按 -p 从小到大（即剩余电量 p 从大到小）出队。因此首次弹出 u == target 时，[d, p] 即为最短时间及对应的最大剩余电量。
// 【图示推演】
// 示例：n=5, power=4, cost=[2,3,1,1,1], source=0, target=4
// 初始入队：(d=0, -p=-4, u=0)
//   弹出 (0, -4, 0)：p=4 >= cost[0]=2，转发后剩电 p=2
//     -> 推入 (1, -2, 1) 与 (1, -2, 2)
//   弹出 (1, -2, 1)：p=2 < cost[1]=3，电量不足跳过
//   弹出 (1, -2, 2)：p=2 >= cost[2]=1，转发后剩电 p=1 -> 推入 (2, -1, 3)
//   弹出 (2, -1, 3)：p=1 >= cost[3]=1，转发后剩电 p=0 -> 推入 (3, 0, 4)
//   弹出 (3, 0, 4)：到达 target=4，返回 [3, 0]。
// 【复杂度分析】
// 时间复杂度 O((n + m) * power * log(n * power))，空间复杂度 O(n * power)，其中 n、m 分别为节点数与边数。
// ============================================================================
// clang-format on

class Solution {
    public long[] minTimeMaxPower(
        int n, int[][] edges, int power, int[] cost, int source, int target) {
        long inf = Long.MAX_VALUE / 4;

        // 构建有向加权图邻接表
        List<int[]>[] g = new ArrayList[n];
        for (int i = 0; i < n; i++) g[i] = new ArrayList<>();

        for (int[] e : edges) {
            g[e[0]].add(new int[] {e[1], e[2]});
        }

        // dist[u][p] 记录到达 u 且剩电 p 时的最少时间
        long[][] dist = new long[n][power + 1];
        for (int i = 0; i < n; i++) Arrays.fill(dist[i], inf);

        // 优先队列按时间升序、时间相同时按 -p 升序（剩电降序）排序
        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> {
            if (a[0] != b[0]) return Long.compare(a[0], b[0]);
            return Long.compare(a[1], b[1]);
        });

        dist[source][power] = 0;
        pq.offer(new long[] {0, -power, source});

        while (!pq.isEmpty()) {
            long[] cur = pq.poll();
            long d = cur[0];
            int p = (int) -cur[1];
            int u = (int) cur[2];

            // 首次弹出目标节点即为最优解
            if (u == target) return new long[] {d, p};
            // 跳过过期状态或电量不足 cost[u] 的状态
            if (d > dist[u][p] || p < cost[u]) continue;

            p -= cost[u];

            for (int[] e : g[u]) {
                int v = e[0];
                int t = e[1];

                long nd = d + t;

                // 松弛出边并更新 dist[v][p]
                if (nd < dist[v][p]) {
                    dist[v][p] = nd;
                    pq.offer(new long[] {nd, -p, v});
                }
            }
        }

        return new long[] {-1, -1};
    }
}