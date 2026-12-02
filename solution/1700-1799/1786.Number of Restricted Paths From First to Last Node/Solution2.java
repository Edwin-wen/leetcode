// clang-format off
// ============================================================================
// 1786. 从第一个节点出发到最后一个节点的受限路径数 - 方法二：堆优化 Dijkstra + 动态规划
//
// 【算法思路】
// 先以节点 n 为源点运行堆优化 Dijkstra 求出所有点到 n 的最短距离 dist。
// 由于受限路径沿 dist 严格递减方向移动，将所有节点按 dist 升序排序即构成该 DAG 的拓扑序。
// 初始化 f[n] = 1，按 dist 从小到大遍历每个节点 i，将所有满足 dist[i] > dist[j] 的邻居方案数 f[j] 累加到 f[i]（对 10^9 + 7 取模），最终返回 f[1]。
//
// 【图示推演】
// 以 dist = [_, 4, 2, 1, 6, 0] 按 dist 升序处理：
//   节点 5(dist=0): f[5] = 1
//   节点 3(dist=1): 邻居中 dist 更小的是 5 -> f[3] = f[5] = 1
//   节点 2(dist=2): 邻居中 dist 更小的是 3, 5 -> f[2] = 1 + 1 = 2
//   节点 1(dist=4): 邻居中 dist 更小的是 2, 3 -> f[1] = 2 + 1 = 3
//
// 【复杂度分析】
// 时间复杂度：O((n + m) log m + n log n)，包含 Dijkstra 与按 dist 排序。
// 空间复杂度：O(n + m)，避免了递归调用栈开销。
// ============================================================================
// clang-format on

class Solution {
    private static final int INF = Integer.MAX_VALUE;
    private static final int MOD = (int) 1e9 + 7;

    public int countRestrictedPaths(int n, int[][] edges) {
        List<int[]>[] g = new List[n + 1];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (int[] e : edges) {
            int u = e[0], v = e[1], w = e[2];
            g[u].add(new int[] {v, w});
            g[v].add(new int[] {u, w});
        }
        PriorityQueue<int[]> q = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        q.offer(new int[] {0, n});
        int[] dist = new int[n + 1];
        Arrays.fill(dist, INF);
        dist[n] = 0;
        while (!q.isEmpty()) {
            int[] p = q.poll();
            int u = p[1];
            for (int[] ne : g[u]) {
                int v = ne[0], w = ne[1];
                // 堆优化 Dijkstra 求解各点到 n 的最短距离 dist
                if (dist[v] > dist[u] + w) {
                    dist[v] = dist[u] + w;
                    q.offer(new int[] {dist[v], v});
                }
            }
        }
        int[] f = new int[n + 1];
        f[n] = 1;
        Integer[] arr = new Integer[n];
        for (int i = 0; i < n; ++i) {
            arr[i] = i + 1;
        }
        // 按 dist 升序排列节点，得到 DAG 的合法拓扑序
        Arrays.sort(arr, (i, j) -> dist[i] - dist[j]);
        for (int i : arr) {
            for (int[] ne : g[i]) {
                int j = ne[0];
                // 累加所有距离严格更小邻居的方案数 f[j] 并取模
                if (dist[i] > dist[j]) {
                    f[i] = (f[i] + f[j]) % MOD;
                }
            }
        }
        return f[1];
    }
}