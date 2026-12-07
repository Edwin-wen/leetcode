// clang-format off
// ============================================================================
// 3112. 访问消失节点的最少时间 - 方法一：堆优化的 Dijkstra
// 【题目描述】
// 给你一个二维数组 edges 表示一个 n 个点的无向图，其中 edges[i] = [u_i, v_i, length_i] 表示节点 u_i 和节点 v_i 之间有一条需要 length_i 单位时间通过的无向边。
//
// 同时给你一个数组 disappear ，其中 disappear[i] 表示节点 i 从图中消失的时间点，在那一刻及以后，你无法再访问这个节点。
//
// 注意，图有可能一开始是不连通的，两个节点之间也可能有多条边。
//
// 请你返回数组 answer ，answer[i] 表示从节点 0 到节点 i 需要的 最少 单位时间。如果从节点 0 出发 无法 到达节点 i ，那么 answer[i] 为 -1 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：n = 3, edges = [[0,1,2],[1,2,1],[0,2,4]], disappear = [1,1,5]
//
// 输出：[0,-1,4]
//
// 解释：
//
// 我们从节点 0 出发，目的是用最少的时间在其他节点消失之前到达它们。
//
// - 对于节点 0 ，我们不需要任何时间，因为它就是我们的起点。
//
// - 对于节点 1 ，我们需要至少 2 单位时间，通过 edges[0] 到达。但当我们到达的时候，它已经消失了，所以我们无法到达它。
//
// - 对于节点 2 ，我们需要至少 4 单位时间，通过 edges[2] 到达。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：n = 3, edges = [[0,1,2],[1,2,1],[0,2,4]], disappear = [1,3,5]
//
// 输出：[0,2,3]
//
// 解释：
//
// 我们从节点 0 出发，目的是用最少的时间在其他节点消失之前到达它们。
//
// - 对于节点 0 ，我们不需要任何时间，因为它就是我们的起点。
//
// - 对于节点 1 ，我们需要至少 2 单位时间，通过 edges[0] 到达。
//
// - 对于节点 2 ，我们需要至少 3 单位时间，通过 edges[0] 和 edges[1] 到达。
//
// 示例 3：
//
// 输入：n = 2, edges = [[0,1,1]], disappear = [1,1]
//
// 输出：[0,-1]
//
// 解释：
//
// 当我们到达节点 1 的时候，它恰好消失，所以我们无法到达节点 1 。
//
// 提示：
//
// - 1 <= n <= 5 * 10^4
//
// - 0 <= edges.length <= 10^5
//
// - edges[i] == [u_i, v_i, length_i]
//
// - 0 <= u_i, v_i <= n - 1
//
// - 1 <= length_i <= 10^5
//
// - disappear.length == n
//
// - 1 <= disappear[i] <= 10^5
//
// 【算法思路】
// 无向图边权非负，求从起点 0 到其余各点的最短时间，适合使用堆优化的 Dijkstra 算法。
// 由于节点 v 会在 disappear[v] 时刻消失，松弛边 (u, v, w) 时不仅要求 dist[u] + w < dist[v]，还必须满足 dist[u] + w < disappear[v]，否则该路径无法在消失前到达 v。
// 算法结束后，若 dist[i] < disappear[i] 则记录 dist[i]，否则说明无法在消失前到达，记录为 -1。
// 【图示推演】
// 示例：n = 3, edges = [[0,1,2],[1,2,1],[0,2,4]], disappear = [1,1,5]
// 初始：dist = [0, INF, INF]，小根堆 pq = [(0, 0)]
// 弹出 (0, 0)：松弛 (0,1,2) -> 0+2 >= disappear[1]=1 不可达；松弛 (0,2,4) -> 0+4 < 5，dist[2]=4，入堆 (4,2)
// 弹出 (4, 2)：松弛 (2,1,1) -> 4+1 >= 1 不可达；堆空结束
// 结果：dist = [0, INF, 4] -> answer = [0, -1, 4]
// 【复杂度分析】
// 时间复杂度：O(m log m)，其中 m 为边数，每条边至多触发一次入堆操作。
// 空间复杂度：O(n + m)，用于存储邻接表、距离数组与优先队列。
// ============================================================================
// clang-format on

class Solution {
    public int[] minimumTime(int n, int[][] edges, int[] disappear) {
        List<int[]>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (var e : edges) {
            int u = e[0], v = e[1], w = e[2];
            // 构建无向图邻接表
            g[u].add(new int[] {v, w});
            g[v].add(new int[] {u, w});
        }
        int[] dist = new int[n];
        Arrays.fill(dist, 1 << 30);
        dist[0] = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        pq.offer(new int[] {0, 0});
        while (!pq.isEmpty()) {
            var e = pq.poll();
            int du = e[0], u = e[1];
            // 跳过优先队列中已过时的较长距离记录
            if (du > dist[u]) {
                continue;
            }
            for (var nxt : g[u]) {
                int v = nxt[0], w = nxt[1];
                // 仅当新路径更短且严格早于节点 v 消失时刻时才松弛
                if (dist[v] > dist[u] + w && dist[u] + w < disappear[v]) {
                    dist[v] = dist[u] + w;
                    pq.offer(new int[] {dist[v], v});
                }
            }
        }
        int[] ans = new int[n];
        for (int i = 0; i < n; ++i) {
            // 过滤未能在消失前到达的节点，记为 -1
            ans[i] = dist[i] < disappear[i] ? dist[i] : -1;
        }
        return ans;
    }
}