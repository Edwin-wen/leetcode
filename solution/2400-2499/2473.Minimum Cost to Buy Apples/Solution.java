// clang-format off
// ============================================================================
// 2473. 购买苹果的最低成本 - 方法一：堆优化版 Dijkstra 算法
// 【算法思路】
// 从起点 s 出发到城市 u 购买苹果并原路返回 s，去程每条边耗费 w，返程每条边耗费 k * w，因此总路费为 (k + 1) * dist(s, u)。
// 于是从起点 s 购买苹果的最低总成本为 min_u { appleCost[u] + (k + 1) * dist(s, u) }。
// 枚举每个城市作为起点，运行一次堆优化版 Dijkstra 求出到所有城市的最短距离 dist，并在出堆时更新最小总成本。
// 【图示推演】
// 示例: n = 4, k = 2, appleCost = [56, 42, 102, 301]
// 从城市 1 (下标 0) 跑 Dijkstra:
//   u=0 (d=0): 56 + 0*3 = 56 -> ans=56
//   u=1 (d=4): 42 + 4*3 = 54 -> ans=54
//   u=2 (d=4): 102 + 4*3 = 114
//   u=3 (d=5): 301 + 5*3 = 316
// 城市 1 的最低成本为 54。
// 【复杂度分析】
// 时间复杂度：O(n * m log m)，其中 n 为城市数，m 为道路数，共执行 n 次堆优化 Dijkstra。
// 空间复杂度：O(n + m)，邻接表、距离数组与优先队列占用 O(n + m) 空间。
// ============================================================================
// clang-format on

class Solution {
    private int k;
    private int[] cost;
    private int[] dist;
    private List<int[]>[] g;
    private static final int INF = 0x3f3f3f3f;

    public long[] minCost(int n, int[][] roads, int[] appleCost, int k) {
        cost = appleCost;
        g = new List[n];
        dist = new int[n];
        this.k = k;
        for (int i = 0; i < n; ++i) {
            g[i] = new ArrayList<>();
        }
        for (var e : roads) {
            int a = e[0] - 1, b = e[1] - 1, c = e[2];
            g[a].add(new int[] {b, c});
            g[b].add(new int[] {a, c});
        }
        long[] ans = new long[n];
        for (int i = 0; i < n; ++i) {
            // 枚举每个起点城市运行 Dijkstra
            ans[i] = dijkstra(i);
        }
        return ans;
    }

    private long dijkstra(int u) {
        PriorityQueue<int[]> q = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        q.offer(new int[] {0, u});
        Arrays.fill(dist, INF);
        dist[u] = 0;
        long ans = Long.MAX_VALUE;
        while (!q.isEmpty()) {
            var p = q.poll();
            int d = p[0];
            u = p[1];
            // 计算在城市 u 买苹果并原路返回的总成本并更新答案
            ans = Math.min(ans, cost[u] + (long) (k + 1) * d);
            for (var ne : g[u]) {
                int v = ne[0], w = ne[1];
                // 若经由 u 到 v 更短，则松弛 dist[v] 并入堆
                if (dist[v] > dist[u] + w) {
                    dist[v] = dist[u] + w;
                    q.offer(new int[] {dist[v], v});
                }
            }
        }
        return ans;
    }
}