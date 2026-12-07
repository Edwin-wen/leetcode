// clang-format off
// ============================================================================
// 3243. 新增道路查询后的最短距离 I - 方法一：BFS
// 【算法思路】
// 建立有向图邻接表 g，初始时连边 i -> i + 1 (0 <= i < n - 1)。
// 对于每次查询 [u, v]，向邻接表 g[u] 中添加有向边 v，随后从节点 0 出发执行按层扩展的 BFS，首次到达节点 n - 1 时的层数即为当前最短路径长度。
// 【图示推演】
// 示例: n = 5, 初始链 0 -> 1 -> 2 -> 3 -> 4
// 查询 [2, 4]: 加边 2 -> 4, BFS 最短路 0->1->2->4, 长度 = 3
// 查询 [0, 2]: 加边 0 -> 2, BFS 最短路 0->2->4, 长度 = 2
// 查询 [0, 4]: 加边 0 -> 4, BFS 最短路 0->4, 长度 = 1
// 【复杂度分析】
// 时间复杂度 O(q(n + q))，空间复杂度 O(n + q)，其中 n 为城市数，q 为查询数。
// ============================================================================
// clang-format on

class Solution {
    private List<Integer>[] g;
    private int n;

    public int[] shortestDistanceAfterQueries(int n, int[][] queries) {
        this.n = n;
        g = new List[n];
        Arrays.setAll(g, i -> new ArrayList<>());
        for (int i = 0; i < n - 1; ++i) {
            // 初始化链式有向图 0 -> 1 -> ... -> n - 1
            g[i].add(i + 1);
        }
        int m = queries.length;
        int[] ans = new int[m];
        for (int i = 0; i < m; ++i) {
            int u = queries[i][0], v = queries[i][1];
            // 新增单向道路并调用 BFS 计算当前最短距离
            g[u].add(v);
            ans[i] = bfs(0);
        }
        return ans;
    }

    private int bfs(int i) {
        Deque<Integer> q = new ArrayDeque<>();
        q.offer(i);
        boolean[] vis = new boolean[n];
        vis[i] = true;
        for (int d = 0;; ++d) {
            for (int k = q.size(); k > 0; --k) {
                int u = q.poll();
                // 首次到达终点 n - 1 时的层数 d 即为最短路径长度
                if (u == n - 1) {
                    return d;
                }
                for (int v : g[u]) {
                    if (!vis[v]) {
                        vis[v] = true;
                        q.offer(v);
                    }
                }
            }
        }
    }
}
