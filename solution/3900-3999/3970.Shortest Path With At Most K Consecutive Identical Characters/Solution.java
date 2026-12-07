// clang-format off
// ============================================================================
// 3970. 最多 K 个连续相同字符的最短路径 - 方法一：Dijkstra 算法
//
// 【题目描述】
// 给你一个整数 n，表示一个 有向加权 图中的节点数量，节点编号从 0 到 n - 1。该图由二维数组 edges 表示，其中 edges[i] = [u_i, v_i, w_i] 表示一条从节点 u_i 指向节点 v_i、权重为 w_i 的有向边。
//
// 另给定一个长度为 n 的字符串 labels，其中 labels[i] 是分配给节点 i 的字符，以及一个整数 k。
//
// 返回一条从节点 0 到节点 n - 1 的路径的 最小总边权 ，并要求该路径上所有节点标签按顺序 拼接 后，最多包含 k 个 连续相同 字符。如果不存在有效路径，返回 -1。
//
// 注意：节点和边可能会被重复访问。
//
// 示例 1：
//
// 输入： n = 3, edges = [[0,1,1],[1,2,1],[0,2,3]], labels = "aab", k = 1
//
// 输出： 3
//
// 解释：
//
// 从节点 0 到节点 2 的最优有效路径如下：
//
// - 使用 edges[2] = [0, 2, 3] 到达节点 2，边权 w_i = 3。
//
// 对应的标签拼接结果为 "ab"，满足最多有 k = 1 个连续相同字符。因此答案为 3。
//
// 示例 2：
//
// 输入： n = 3, edges = [[0,1,1],[1,2,1],[0,2,3]], labels = "aab", k = 2
//
// 输出： 2
//
// 解释：
//
// 从节点 0 到节点 2 的最优有效路径如下：
//
// - 使用 edges[0] = [0, 1, 1] 到达节点 1，边权 w_i = 1。
//
// - 使用 edges[1] = [1, 2, 1] 到达节点 2，边权 w_i = 1。
//
// 对应的标签拼接结果为 "aab"，满足最多有 k = 2 个连续相同字符。因此答案为 2。
//
// 示例 3：
//
// 输入： n = 3, edges = [[0,1,1],[1,2,1]], labels = "aaa", k = 2
//
// 输出： -1
//
// 解释：
//
// 不存在从节点 0 到节点 2 的有效路径，使其满足最多有 k = 2 个连续相同字符。因此答案为 -1。
//
// 提示：
//
// - 1 <= n == labels.length <= 5 * 10^4
//
// - 0 <= edges.length <= 5 * 10^4
//
// - edges[i] == [u_i, v_i, w_i]
//
// - 0 <= u_i, v_i <= n - 1
//
// - u_i != v_i
//
// - 1 <= w_i <= 10^4
//
// - labels 由小写英文字母组成
//
// - 1 <= k <= 50
//
// 【算法思路】
// 由于节点和边可重复访问且需限制连续相同标签不超过 k 个，将最短路状态扩展为 (u, cur)，表示到达节点 u 且末尾连续相同字符长度为 cur 时的最小边权和 dist[u][cur]。
// 从起点 (0, 1) 出发运行小根堆 Dijkstra：沿边 (u -> v, w) 转移时，若 labels[v] == labels[u] 则 nxt = cur + 1，否则重置为 1；仅当 nxt <= k 且更优时松弛入堆。
// 边权非负，终点 n - 1 首次出堆时的距离即为全局最短合法路径长度。
//
// 【图示推演】
// 示例：n = 3, edges = [[0,1,1],[1,2,1],[0,2,3]], labels = 「aab」, k = 1
// 初始入堆：(d=0, u=0, cur=1)  [标签 'a' 连续 1 次]
// 弹出 (0, 0, 1)：
//   边 0->1 (w=1)：labels[1]==labels[0]=='a', nxt=2 > k=1 -> 剪枝丢弃
//   边 0->2 (w=3)：labels[2]=='b'!='a', nxt=1 <= 1 -> 入堆 (3, 2, 1)
// 弹出 (3, 2, 1)：到达终点 2，返回最短距离 3
//
// 【复杂度分析】
// - 时间复杂度：O(k(n + m) log(nk))，状态数最多为 nk，每条边最多触发 k 次松弛。
// - 空间复杂度：O(nk + m)，邻接表占 O(m)，距离数组与优先队列占 O(nk)。
// ============================================================================
// clang-format on

class Solution {
    public int shortestPath(int n, int[][] edges, String labels, int k) {
        List<int[]>[] g = new List[n];
        Arrays.setAll(g, i -> new ArrayList<>());
        for (int[] e : edges) {
            g[e[0]].add(new int[] {e[1], e[2]});
        }

        // dist[u][cur] 表示到达 u 且当前连续相同标签长度为 cur 的最小边权
        int[][] dist = new int[n][k + 1];
        for (int[] d : dist) {
            Arrays.fill(d, Integer.MAX_VALUE);
        }
        dist[0][1] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        pq.offer(new int[] {0, 0, 1});

        while (!pq.isEmpty()) {
            int[] p = pq.poll();
            int d = p[0], u = p[1], cur = p[2];
            // 首次弹出终点 n - 1 时直接返回最短距离
            if (u == n - 1) {
                return d;
            }
            if (d > dist[u][cur]) {
                continue;
            }
            for (int[] e : g[u]) {
                int v = e[0], w = e[1];
                // 标签不同时重置连续长度为 1，否则加 1，并检查不超过 k
                int nxt = labels.charAt(v) != labels.charAt(u) ? 1 : cur + 1;
                int nd = d + w;
                if (nxt <= k && nd < dist[v][nxt]) {
                    dist[v][nxt] = nd;
                    pq.offer(new int[] {nd, v, nxt});
                }
            }
        }
        return -1;
    }
}