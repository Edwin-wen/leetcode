// clang-format off
// ============================================================================
// 2846. 边权重均等查询 - 方法一：倍增法求 LCA
//
// 【算法思路】
// 将路径 u -> v 上所有边改为同一权重，最少操作次数 = 路径总边数 - 路径上出现次数最多的边权频次。
// 由于边权范围仅 1..26，通过 BFS 从根 0 出发预处理：每个节点的深度 depth、倍增祖先表 f[i][j]、以及从根到节点 i 各边权的频次数组 cnt[i][26]。
// 对每次查询 (u, v)，用倍增法在 O(log n) 时间内求出最近公共祖先 x = LCA(u, v)；
// 路径总边数为 depth[u] + depth[v] - 2 * depth[x]，各边权 j 在路径上的频次为 cnt[u][j] + cnt[v][j] - 2 * cnt[x][j]。
//
// 【图示推演】
// 以路径 0 --(1)-- 1 --(1)-- 2 --(1)-- 3 --(2)-- 4 为例，查询 (2, 4)：
//   LCA(2, 4) = 2，depth[2]=2, depth[4]=4 -> 路径边数 = 2 + 4 - 4 = 2
//   边权 1 频次 = cnt[2][0] + cnt[4][0] - 2*cnt[2][0] = 1
//   边权 2 频次 = cnt[2][1] + cnt[4][1] - 2*cnt[2][1] = 1
//   最大频次 mx = 1 -> 最少操作 = 2 - 1 = 1
//
// 【复杂度分析】
// 时间复杂度：O((n + q) * (C + log n))，其中 C = 26 为边权种类数，q 为查询次数。
// 空间复杂度：O(n * (C + log n))，用于存储倍增表 f 与根到各点的权值计数 cnt。
// ============================================================================
// clang-format on

class Solution {
    public int[] minOperationsQueries(int n, int[][] edges, int[][] queries) {
        int m = 32 - Integer.numberOfLeadingZeros(n);
        List<int[]>[] g = new List[n];
        Arrays.setAll(g, i -> new ArrayList<>());
        int[][] f = new int[n][m];
        int[] p = new int[n];
        int[][] cnt = new int[n][0];
        int[] depth = new int[n];
        for (var e : edges) {
            int u = e[0], v = e[1], w = e[2] - 1;
            g[u].add(new int[] {v, w});
            g[v].add(new int[] {u, w});
        }
        cnt[0] = new int[26];
        Deque<Integer> q = new ArrayDeque<>();
        q.offer(0);
        while (!q.isEmpty()) {
            // BFS 预处理倍增祖先表 f[i][j]
            int i = q.poll();
            f[i][0] = p[i];
            for (int j = 1; j < m; ++j) {
                f[i][j] = f[f[i][j - 1]][j - 1];
            }
            for (var nxt : g[i]) {
                int j = nxt[0], w = nxt[1];
                if (j != p[i]) {
                    p[j] = i;
                    // 复制父节点边权计数并累加当前边权 w
                    cnt[j] = cnt[i].clone();
                    cnt[j][w]++;
                    depth[j] = depth[i] + 1;
                    q.offer(j);
                }
            }
        }
        int k = queries.length;
        int[] ans = new int[k];
        for (int i = 0; i < k; ++i) {
            int u = queries[i][0], v = queries[i][1];
            int x = u, y = v;
            if (depth[x] < depth[y]) {
                int t = x;
                x = y;
                y = t;
            }
            // 将较深节点 x 提升至与 y 同深度
            for (int j = m - 1; j >= 0; --j) {
                if (depth[x] - depth[y] >= (1 << j)) {
                    x = f[x][j];
                }
            }
            for (int j = m - 1; j >= 0; --j) {
                if (f[x][j] != f[y][j]) {
                    x = f[x][j];
                    y = f[y][j];
                }
            }
            if (x != y) {
                x = p[x];
            }
            int mx = 0;
            for (int j = 0; j < 26; ++j) {
                mx = Math.max(mx, cnt[u][j] + cnt[v][j] - 2 * cnt[x][j]);
            }
            // 路径总边数减去路径上最大边权频次
            ans[i] = depth[u] + depth[v] - 2 * depth[x] - mx;
        }
        return ans;
    }
}