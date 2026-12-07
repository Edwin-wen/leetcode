// clang-format off
// ============================================================================
// 3123. 最短路径中的边 - 方法一：堆优化 Dijkstra + 终点反向 BFS
// 【题目描述】
// 给你一个 n 个节点的无向带权图，节点编号为 0 到 n - 1 。图中总共有 m 条边，用二维数组 edges 表示，其中 edges[i] = [a_i, b_i, w_i] 表示节点 a_i 和 b_i 之间有一条边权为 w_i 的边。
//
// 对于节点 0 为出发点，节点 n - 1 为结束点的所有最短路，你需要返回一个长度为 m 的 boolean 数组 answer ，如果 edges[i] 至少 在其中一条最短路上，那么 answer[i] 为 true ，否则 answer[i] 为 false 。
//
// 请你返回数组 answer 。
//
// 注意，图可能不连通。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：n = 6, edges = [[0,1,4],[0,2,1],[1,3,2],[1,4,3],[1,5,1],[2,3,1],[3,5,3],[4,5,2]]
//
// 输出：[true,true,true,false,true,true,true,false]
//
// 解释：
//
// 以下为节点 0 出发到达节点 5 的 所有 最短路：
//
// - 路径 0 -> 1 -> 5 ：边权和为 4 + 1 = 5 。
//
// - 路径 0 -> 2 -> 3 -> 5 ：边权和为 1 + 1 + 3 = 5 。
//
// - 路径 0 -> 2 -> 3 -> 1 -> 5 ：边权和为 1 + 1 + 2 + 1 = 5 。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：n = 4, edges = [[2,0,1],[0,1,1],[0,3,4],[3,2,2]]
//
// 输出：[true,false,false,true]
//
// 解释：
//
// 只有一条从节点 0 出发到达节点 3 的最短路 0 -> 2 -> 3 ，边权和为 1 + 2 = 3 。
//
// 提示：
//
// - 2 <= n <= 5 * 10^4
//
// - m == edges.length
//
// - 1 <= m <= min(5 * 10^4, n * (n - 1) / 2)
//
// - 0 <= a_i, b_i < n
//
// - a_i != b_i
//
// - 1 <= w_i <= 10^5
//
// - 图中没有重边。
//
// 【算法思路】
// 先以节点 0 为源点运行堆优化的 Dijkstra 算法，求出 0 到图中每个节点的最短距离 dist[u]（建图时在邻接表中同时记录边权 w 和原始边下标 i）。
// 若 dist[n - 1] 为无穷大，说明 0 无法到达 n - 1，所有边均为 false。
// 否则从终点 n - 1 出发进行反向 BFS：对于当前节点 a 的每条邻边 (a, b, w, i)，若满足 dist[a] == dist[b] + w，则该边必定位于某条 0 到 n - 1 的最短路径上，标记 ans[i] = true 并将 b 入队继续回溯。
// 【图示推演】
// 示例：n = 4, edges = [[2,0,1],[0,1,1],[0,3,4],[3,2,2]]
// 1. Dijkstra 求得 dist = [0, 1, 1, 3]（最短路长 3）
// 2. 反向 BFS 从节点 3 出发：
//    检查邻边 (3,2,2,idx=3): dist[3]=3 == dist[2]+2=3 -> 标记 ans[3]=true，2 入队
//    检查邻边 (2,0,1,idx=0): dist[2]=1 == dist[0]+1=1 -> 标记 ans[0]=true，0 入队
// 最终返回 [true, false, false, true]。
// 【复杂度分析】
// 时间复杂度：O(m log m)，其中 m 为边数，Dijkstra 为主开销。
// 空间复杂度：O(n + m)，用于存储邻接表、距离数组与队列。
// ============================================================================
// clang-format on

class Solution {
    public boolean[] findAnswer(int n, int[][] edges) {
        List<int[]>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        int m = edges.length;
        for (int i = 0; i < m; ++i) {
            int a = edges[i][0], b = edges[i][1], w = edges[i][2];
            // 邻接表同时保存邻居节点、边权与原始边下标
            g[a].add(new int[] {b, w, i});
            g[b].add(new int[] {a, w, i});
        }
        long[] dist = new long[n];
        final long inf = (long) 1e18;
        Arrays.fill(dist, inf);
        dist[0] = 0;
        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
        pq.offer(new long[] {0, 0});
        while (!pq.isEmpty()) {
            var p = pq.poll();
            long da = p[0];
            int a = (int) p[1];
            // 跳过优先队列中已过时的较长距离记录
            if (da > dist[a]) {
                continue;
            }
            for (var e : g[a]) {
                int b = e[0], w = e[1];
                // 标准 Dijkstra 松弛操作，更新最短距离并入堆
                if (dist[b] > dist[a] + w) {
                    dist[b] = dist[a] + w;
                    pq.offer(new long[] {dist[b], b});
                }
            }
        }
        boolean[] ans = new boolean[m];
        if (dist[n - 1] == inf) {
            return ans;
        }
        Deque<Integer> q = new ArrayDeque<>();
        q.offer(n - 1);
        while (!q.isEmpty()) {
            int a = q.poll();
            for (var e : g[a]) {
                int b = e[0], w = e[1], i = e[2];
                // 反向回溯：满足 dist[a] == dist[b] + w 的边必在最短路上
                if (dist[a] == dist[b] + w) {
                    ans[i] = true;
                    q.offer(b);
                }
            }
        }
        return ans;
    }
}