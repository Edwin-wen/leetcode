// clang-format off
// ============================================================================
// 2608. 图中的最短环 - 方法一：枚举删除的边 + BFS
// 【题目描述】
// 现有一个含 n 个顶点的 双向 图，每个顶点按从 0 到 n - 1 标记。图中的边由二维整数数组 edges 表示，其中 edges[i] = [u_i, v_i] 表示顶点 u_i 和 v_i 之间存在一条边。每对顶点最多通过一条边连接，并且不存在与自身相连的顶点。
//
// 返回图中 最短 环的长度。如果不存在环，则返回 -1 。
//
// 环 是指以同一节点开始和结束，并且路径中的每条边仅使用一次。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：n = 7, edges = [[0,1],[1,2],[2,0],[3,4],[4,5],[5,6],[6,3]]
// 输出：3
// 解释：长度最小的循环是：0 -> 1 -> 2 -> 0
//
// 示例 2：
//
// [图示见题面]
//
// 输入：n = 4, edges = [[0,1],[0,2]]
// 输出：-1
// 解释：图中不存在循环
//
// 提示：
//
// - 2 <= n <= 1000
//
// - 1 <= edges.length <= 1000
//
// - edges[i].length == 2
//
// - 0 <= u_i, v_i < n
//
// - u_i != v_i
//
// - 不存在重复的边
//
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