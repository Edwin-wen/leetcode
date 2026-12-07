// clang-format off
// ============================================================================
// 1786. 从第一个节点出发到最后一个节点的受限路径数 - 方法一：堆优化 Dijkstra + 记忆化搜索
//
// 【题目描述】
// 现有一个加权无向连通图。给你一个正整数 n ，表示图中有 n 个节点，并按从 1 到 n 给节点编号；另给你一个数组 edges ，其中每个 edges[i] = [u_i, v_i, weight_i] 表示存在一条位于节点 u_i 和 v_i 之间的边，这条边的权重为 weight_i 。
//
// 从节点 start 出发到节点 end 的路径是一个形如 [z_0, z_1,_ z_2, ..., z_k] 的节点序列，满足 z_0 = start 、z_k = end 且在所有符合 0 的节点 z_i 和 z_i+1 之间存在一条边。
//
// 路径的距离定义为这条路径上所有边的权重总和。用 distanceToLastNode(x) 表示节点 n 和 x 之间路径的最短距离。受限路径 为满足 distanceToLastNode(z_i) > distanceToLastNode(z_i+1) 的一条路径，其中 0 。
//
// 返回从节点 1 出发到节点 n 的 受限路径数 。由于数字可能很大，请返回对 10^9 + 7 取余 的结果。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：n = 5, edges = [[1,2,3],[1,3,3],[2,3,1],[1,4,2],[5,2,2],[3,5,1],[5,4,10]]
// 输出：3
// 解释：每个圆包含黑色的节点编号和蓝色的 distanceToLastNode 值。三条受限路径分别是：
// 1) 1 --> 2 --> 5
// 2) 1 --> 2 --> 3 --> 5
// 3) 1 --> 3 --> 5
//
// 示例 2：
//
// [图示见题面]
//
// 输入：n = 7, edges = [[1,3,1],[4,1,2],[7,3,4],[2,5,3],[5,6,1],[6,7,2],[7,5,3],[2,6,4]]
// 输出：1
// 解释：每个圆包含黑色的节点编号和蓝色的 distanceToLastNode 值。唯一一条受限路径是：1 --> 3 --> 7 。
//
// 提示：
//
// - 1
//
// - n - 1
//
// - edges[i].length == 3
//
// - 1
//
// - u_i != v_i
//
// - 1
//
// - 任意两个节点之间至多存在一条边
//
// - 任意两个节点之间至少存在一条路径
//
// 【算法思路】
// 受限路径要求沿途节点到终点 n 的最短距离 dist 严格递减。
// 第一阶段：以节点 n 为源点运行堆优化 Dijkstra 算法，求出所有节点到 n 的最短路 dist[1..n]。
// 第二阶段：在由「dist[u] > dist[v]」构成的有向无环图（DAG）上，用记忆化搜索 dfs(i) 统计从 i 到 n 的路径数，结果对 10^9 + 7 取模。
//
// 【图示推演】
// 以 n=5 的示例 1 为例，Dijkstra 求得 dist = [_, 4, 2, 1, 6, 0]：
//   从 1(dist=4) 出发可走向 2(dist=2) 或 3(dist=1)
//   从 2(dist=2) 可走向 3(dist=1) 或 5(dist=0) -> dfs(2) = dfs(3)+dfs(5) = 1+1 = 2
//   从 3(dist=1) 仅可走向 5(dist=0) -> dfs(3) = 1
//   故 dfs(1) = dfs(2) + dfs(3) = 2 + 1 = 3
//
// 【复杂度分析】
// 时间复杂度：O((n + m) log m)，Dijkstra 耗时 O(m log m)，DAG 记忆化搜索耗时 O(n + m)。
// 空间复杂度：O(n + m)，用于存储邻接表、最短路数组、堆与记忆化表。
// ============================================================================
// clang-format on

class Solution {
    private static final int INF = Integer.MAX_VALUE;
    private static final int MOD = (int) 1e9 + 7;
    private List<int[]>[] g;
    private int[] dist;
    private int[] f;
    private int n;

    public int countRestrictedPaths(int n, int[][] edges) {
        this.n = n;
        g = new List[n + 1];
        for (int i = 0; i < g.length; ++i) {
            g[i] = new ArrayList<>();
        }
        for (int[] e : edges) {
            int u = e[0], v = e[1], w = e[2];
            g[u].add(new int[] {v, w});
            g[v].add(new int[] {u, w});
        }
        PriorityQueue<int[]> q = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        q.offer(new int[] {0, n});
        dist = new int[n + 1];
        f = new int[n + 1];
        Arrays.fill(dist, INF);
        Arrays.fill(f, -1);
        dist[n] = 0;
        while (!q.isEmpty()) {
            int[] p = q.poll();
            int u = p[1];
            for (int[] ne : g[u]) {
                int v = ne[0], w = ne[1];
                // 堆优化 Dijkstra 松弛更新各节点到 n 的最短距离
                if (dist[v] > dist[u] + w) {
                    dist[v] = dist[u] + w;
                    q.offer(new int[] {dist[v], v});
                }
            }
        }
        return dfs(1);
    }

    private int dfs(int i) {
        // 若 f[i] 已记忆化则直接返回，终点 n 路径数为 1
        if (f[i] != -1) {
            return f[i];
        }
        if (i == n) {
            return 1;
        }
        int ans = 0;
        for (int[] ne : g[i]) {
            int j = ne[0];
            // 向 dist 严格更小的邻居转移并累加路径数
            if (dist[i] > dist[j]) {
                ans = (ans + dfs(j)) % MOD;
            }
        }
        f[i] = ans;
        return ans;
    }
}
