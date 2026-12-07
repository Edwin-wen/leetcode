// ============================================================================
// 3585. 树中找到带权中位节点 - 方法一：LCA + 倍增
//
// 【算法思路】
// 以 0 为根通过 BFS 预处理每个节点的深度 depth、父节点 p、到根的带权距离 dist，以及倍增祖先表 f[i][j]。
// 对每次查询 (u, v)：先利用倍增求出最近公共祖先 x = lca(u, v)，路径总权 w = dist[u] + dist[v] - 2 * dist[x]。
// 为避免浮点误差，用 2 * pref >= w 判断：若 u 到 x 的权值满足条件，则从 u 向上倍增找到首个满足 2 * (dist[u] - dist[k]) < w 的最远祖先 cur，答案为 p[cur]；否则中位点在 x 到 v 路径上，从 v 向上倍增找到深度 > depth[x] 且仍满足 2 * (dist[u] + dist[k] - 2 * dist[x]) >= w 的最高节点。
//
// 【图示推演】
// 以 n=3, edges=[[0,1,2],[2,0,4]], query=[1,2] 为例：
// 树形：1 --(2)-- 0 --(4)-- 2，dist = [0, 2, 4]
// lca(1, 2) = 0，总权 w = 2 + 4 - 0 = 6，一半为 3
// u->lca 权值为 2，2*2 = 4 < 6 -> 中位点在 0->2 段
// 从 v=2 向上倍增：仅节点 2 满足深度 > depth[0] 且 2*(2+4-0)=12 >= 6 -> 答案为 2
//
// 【复杂度分析】
// 时间复杂度 O((n + q) log n)，空间复杂度 O(n log n)，其中 n 为节点数，q 为查询数。
// ============================================================================

public class Solution {
    public int[] FindMedian(int n, int[][] edges, int[][] queries) {
        int m = 32 - BitOperations.LeadingZeroCount((uint)n);
        List<int[]>[] g = new List<int[]>[n];
        for (int i = 0; i < n; ++i) {
            g[i] = new List<int[]>();
        }
        foreach (var e in edges) {
            int u = e[0], v = e[1], w = e[2];
            g[u].Add(new int[] { v, w });
            g[v].Add(new int[] { u, w });
        }
        int[][] f = new int[n][];
        for (int i = 0; i < n; ++i) {
            f[i] = new int[m];
        }
        int[] p = new int[n];
        int[] depth = new int[n];
        long[] dist = new long[n];
        Queue<int> q = new Queue<int>();
        q.Enqueue(0);
        while (q.Count > 0) {
            int i = q.Dequeue();
            f[i][0] = p[i];
            for (int j = 1; j < m; ++j) {
                // 倍增递推：计算节点 i 的 2^j 级祖先
                f[i][j] = f[f[i][j - 1]][j - 1];
            }
            foreach (var nxt in g[i]) {
                int j = nxt[0], w = nxt[1];
                if (j != p[i]) {
                    p[j] = i;
                    depth[j] = depth[i] + 1;
                    dist[j] = dist[i] + w;
                    q.Enqueue(j);
                }
            }
        }
        int[] ans = new int[queries.Length];
        for (int i = 0; i < queries.Length; ++i) {
            int u = queries[i][0], v = queries[i][1];
            if (u == v) {
                ans[i] = u;
                continue;
            }
            int x = u, y = v;
            if (depth[x] < depth[y]) {
                int t = x;
                x = y;
                y = t;
            }
            for (int j = m - 1; j >= 0; --j) {
                // 先将较深节点 x 向上跳至与 y 同深度
                if (depth[x] - depth[y] >= (1 << j)) {
                    x = f[x][j];
                }
            }
            for (int j = m - 1; j >= 0; --j) {
                // x 与 y 同步向上倍增，直至到达 LCA 的直接子节点
                if (f[x][j] != f[y][j]) {
                    x = f[x][j];
                    y = f[y][j];
                }
            }
            if (x != y) {
                x = p[x];
            }
            // 计算 u 到 v 路径的总边权 w
            long w = dist[u] + dist[v] - 2 * dist[x];
            if (2 * (dist[u] - dist[x]) >= w) {
                int cur = u;
                for (int j = m - 1; j >= 0; --j) {
                    int k = f[cur][j];
                    // 中位点在 u->x 上：向上跳到距离仍严格小于 w/2 的最远祖先，其父节点即为答案
                    if (depth[k] >= depth[x] && 2 * (dist[u] - dist[k]) < w) {
                        cur = k;
                    }
                }
                ans[i] = p[cur];
            } else {
                int cur = v;
                for (int j = m - 1; j >= 0; --j) {
                    int k = f[cur][j];
                    // 中位点在 x->v 上：从 v 向上跳到仍满足累计权值 >= w/2 的最高节点
                    if (depth[k] > depth[x] && 2 * (dist[u] + dist[k] - 2 * dist[x]) >= w) {
                        cur = k;
                    }
                }
                ans[i] = cur;
            }
        }
        return ans;
    }
}
