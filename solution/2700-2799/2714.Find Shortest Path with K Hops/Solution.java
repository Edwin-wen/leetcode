// clang-format off
// ============================================================================
// 2714. 找到 K 次跨越的最短路径 - 方法一：分层图 Dijkstra 算法
//
// 【算法思路】
// 允许将最多 k 条边的权重免费置为 0，可以将状态扩展为 (节点 u, 已使用跨越次数 t)，记 dist[u][t] 为从起点 s 到达该状态的最短距离。
// 使用最小堆运行 Dijkstra：从 (u, t) 沿边 (u, v, w) 转移时，既可以付费走到 (v, t)（距离 dis + w），也可以在 t + 1 <= k 时免费跨越到 (v, t + 1)（距离 dis）。最终取 min(dist[d][0..k])。
//
// 【图示推演】
// 以 n=4, edges=[[0,1,4],[0,2,2],[2,3,6]], s=1, d=3, k=2 为例：
//   起点: (1, t=0, dis=0)
//   跨越 1->0 (权4免费): (0, t=1, dis=0)
//   付费 0->2 (权2):     (2, t=1, dis=2)
//   跨越 2->3 (权6免费): (3, t=2, dis=2) -> 最短路径 = 2
//
// 【复杂度分析】
// 时间复杂度：O((m * k) log(n * k))，其中 n 为节点数，m 为边数，k 为最大跨越次数。
// 空间复杂度：O(n * k + m)，邻接表与分层距离数组空间。
// ============================================================================
// clang-format on

class Solution {
    public int shortestPathWithHops(int n, int[][] edges, int s, int d, int k) {
        List<int[]>[] g = new List[n];
        Arrays.setAll(g, i -> new ArrayList<>());
        for (int[] e : edges) {
            int u = e[0], v = e[1], w = e[2];
            g[u].add(new int[] {v, w});
            g[v].add(new int[] {u, w});
        }
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        pq.offer(new int[] {0, s, 0});
        // dist[u][t] 表示到达节点 u 且已跨越 t 次的最短路径
        int[][] dist = new int[n][k + 1];
        final int inf = 1 << 30;
        for (int[] e : dist) {
            Arrays.fill(e, inf);
        }
        dist[s][0] = 0;
        while (!pq.isEmpty()) {
            int[] p = pq.poll();
            int dis = p[0], u = p[1], t = p[2];
            for (int[] e : g[u]) {
                int v = e[0], w = e[1];
                // 若跨越次数未超限，尝试免费跨越当前边到 (v, t+1)
                if (t + 1 <= k && dist[v][t + 1] > dis) {
                    dist[v][t + 1] = dis;
                    pq.offer(new int[] {dis, v, t + 1});
                }
                // 正常付费通过当前边到 (v, t)
                if (dist[v][t] > dis + w) {
                    dist[v][t] = dis + w;
                    pq.offer(new int[] {dis + w, v, t});
                }
            }
        }
        int ans = inf;
        for (int i = 0; i <= k; ++i) {
            ans = Math.min(ans, dist[d][i]);
        }
        return ans;
    }
}