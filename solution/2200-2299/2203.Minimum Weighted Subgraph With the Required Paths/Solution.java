// clang-format off
// ============================================================================
// 2203. 包含要求路径的最小带权子图 - 方法一：三次 Dijkstra + 枚举交汇点
// 【题目描述】
// 给你一个整数 n ，它表示一个 带权有向 图的节点数，节点编号为 0 到 n - 1 。
//
// 同时给你一个二维整数数组 edges ，其中 edges[i] = [from_i, to_i, weight_i] ，表示从 from_i 到 to_i 有一条边权为 weight_i 的 有向 边。
//
// 最后，给你三个 互不相同 的整数 src1 ，src2 和 dest ，表示图中三个不同的点。
//
// 请你从图中选出一个 边权和最小 的子图，使得从 src1 和 src2 出发，在这个子图中，都 可以 到达 dest 。如果这样的子图不存在，请返回 -1 。
//
// 子图 中的点和边都应该属于原图的一部分。子图的边权和定义为它所包含的所有边的权值之和。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：n = 6, edges = [[0,2,2],[0,5,6],[1,0,3],[1,4,5],[2,1,1],[2,3,3],[2,3,4],[3,4,2],[4,5,1]], src1 = 0, src2 = 1, dest = 5
// 输出：9
// 解释：
// 上图为输入的图。
// 蓝色边为最优子图之一。
// 注意，子图 [[1,0,3],[0,5,6]] 也能得到最优解，但无法在满足所有限制的前提下，得到更优解。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：n = 3, edges = [[0,1,1],[2,1,1]], src1 = 0, src2 = 1, dest = 2
// 输出：-1
// 解释：
// 上图为输入的图。
// 可以看到，不存在从节点 1 到节点 2 的路径，所以不存在任何子图满足所有限制。
//
// 提示：
//
// - 3 <= n <= 10^5
//
// - 0 <= edges.length <= 10^5
//
// - edges[i].length == 3
//
// - 0 <= from_i, to_i, src1, src2, dest <= n - 1
//
// - from_i != to_i
//
// - src1 ，src2 和 dest 两两不同。
//
// - 1 <= weight[i] <= 10^5
//
// 【算法思路】
// 从 src1 到 dest 与从 src2 到 dest 的两条路径必然在某个公共节点 p（可以是 dest 本身）交汇，最优子图由三条最短路组成：src1 -> p、src2 -> p 以及 p -> dest。
// 分别构建原图 g 和反图 rg，用堆优化 Dijkstra 计算：原图上 src1 到各点的最短路 d1、src2 到各点的最短路 d2，以及反图上 dest 到各点的最短路 d3（即原图各点到 dest 的最短路）。枚举所有交汇点 p，取 d1[p] + d2[p] + d3[p] 的最小值。
// 【图示推演】
// 以 src1=0, src2=1, dest=5 为例，枚举交汇点 p：
// 原图 Dijkstra(g, 0) -> d1[p]；原图 Dijkstra(g, 1) -> d2[p]
// 反图 Dijkstra(rg, 5) -> d3[p]（等价于原图 p -> 5 最短路）
// 对每个可达交汇点 p 计算 d1[p] + d2[p] + d3[p]，取全局最小；全不可达则返回 -1
// 【复杂度分析】
// 时间复杂度：O((n + m) log n)，执行三次堆优化 Dijkstra，其中 n 为点数，m 为边数。
// 空间复杂度：O(n + m)，用于存储正反图邻接表、距离数组与优先队列。
// ============================================================================
// clang-format on

class Solution {
    private static final Long INF = Long.MAX_VALUE;

    public long minimumWeight(int n, int[][] edges, int src1, int src2, int dest) {
        List<Pair<Integer, Long>>[] g = new List[n];
        List<Pair<Integer, Long>>[] rg = new List[n];
        for (int i = 0; i < n; ++i) {
            g[i] = new ArrayList<>();
            rg[i] = new ArrayList<>();
        }
        for (int[] e : edges) {
            int f = e[0], t = e[1];
            long w = e[2];
            // 同时构建正图 g 与反图 rg，便于反向求各点到 dest 的最短路
            g[f].add(new Pair<>(t, w));
            rg[t].add(new Pair<>(f, w));
        }
        // 分别以 src1、src2 为源在正图，以 dest 为源在反图运行 Dijkstra
        long[] d1 = dijkstra(g, src1);
        long[] d2 = dijkstra(g, src2);
        long[] d3 = dijkstra(rg, dest);
        long ans = -1;
        for (int i = 0; i < n; ++i) {
            if (d1[i] == INF || d2[i] == INF || d3[i] == INF) {
                continue;
            }
            // 枚举交汇点 i，累加三条最短路长度并更新全局最小权和
            long t = d1[i] + d2[i] + d3[i];
            if (ans == -1 || ans > t) {
                ans = t;
            }
        }
        return ans;
    }

    private long[] dijkstra(List<Pair<Integer, Long>>[] g, int u) {
        int n = g.length;
        long[] dist = new long[n];
        Arrays.fill(dist, INF);
        dist[u] = 0;
        PriorityQueue<Pair<Long, Integer>> q
            = new PriorityQueue<>(Comparator.comparingLong(Pair::getKey));
        q.offer(new Pair<>(0L, u));
        while (!q.isEmpty()) {
            Pair<Long, Integer> p = q.poll();
            long d = p.getKey();
            u = p.getValue();
            // 跳过优先队列中已过时的较长距离状态
            if (d > dist[u]) {
                continue;
            }
            for (Pair<Integer, Long> e : g[u]) {
                int v = e.getKey();
                long w = e.getValue();
                if (dist[v] > dist[u] + w) {
                    dist[v] = dist[u] + w;
                    q.offer(new Pair<>(dist[v], v));
                }
            }
        }
        return dist;
    }
}