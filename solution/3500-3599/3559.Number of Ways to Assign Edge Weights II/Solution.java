// clang-format off
// ============================================================================
// 3559. 给边赋权值的方案数 II - 方法一：LCA + 数学
// 【题目描述】
// 给你一棵有 n 个节点的无向树，节点从 1 到 n 编号，树以节点 1 为根。树由一个长度为 n - 1 的二维整数数组 edges 表示，其中 edges[i] = [u_i, v_i] 表示在节点 u_i 和 v_i 之间有一条边。
//
// 一开始，所有边的权重为 0。你可以将每条边的权重设为 1 或 2。
//
// 两个节点 u 和 v 之间路径的 代价 是连接它们路径上所有边的权重之和。
//
// 给定一个二维整数数组 queries。对于每个 queries[i] = [u_i, v_i]，计算从节点 u_i 到 v_i 的路径中，使得路径代价为 奇数 的权重分配方式数量。
//
// 返回一个数组 answer，其中 answer[i] 表示第 i 个查询的合法赋值方式数量。
//
// 由于答案可能很大，请对每个 answer[i] 取模 10^9 + 7。
//
// 注意： 对于每个查询，仅考虑 u_i 到 v_i 路径上的边，忽略其他边。
//
// 示例 1：
//
// [图示见题面]
//
// 输入： edges = [[1,2]], queries = [[1,1],[1,2]]
//
// 输出： [0,1]
//
// 解释：
//
// - 查询 [1,1]：节点 1 到自身没有边，代价为 0，因此合法赋值方式为 0。
//
// - 查询 [1,2]：从节点 1 到节点 2 的路径有一条边（1 → 2）。将权重设为 1 时代价为奇数，设为 2 时为偶数，因此合法赋值方式为 1。
//
// 示例 2：
//
// [图示见题面]
//
// 输入： edges = [[1,2],[1,3],[3,4],[3,5]], queries = [[1,4],[3,4],[2,5]]
//
// 输出： [2,1,4]
//
// 解释：
//
// - 查询 [1,4]：路径为两条边（1 → 3 和 3 → 4），(1,2) 或 (2,1) 的组合会使代价为奇数，共 2 种。
//
// - 查询 [3,4]：路径为一条边（3 → 4），仅权重为 1 时代价为奇数，共 1 种。
//
// - 查询 [2,5]：路径为三条边（2 → 1 → 3 → 5），组合 (1,2,2)、(2,1,2)、(2,2,1)、(1,1,1) 均为奇数代价，共 4 种。
//
// 提示：
//
// - 2 <= n <= 10^5
//
// - edges.length == n - 1
//
// - edges[i] == [u_i, v_i]
//
// - 1 <= queries.length <= 10^5
//
// - queries[i] == [u_i, v_i]
//
// - 1 <= u_i, v_i <= n
//
// - edges 表示一棵合法的树。
//
// 【算法思路】
// 树上任意两点 u、v 之间的路径边数为 d = depth[u] + depth[v] - 2 * depth[lca(u, v)]。每条边赋权 1 或 2，总权和为奇数的方案数在 d == 0 时为 0，在 d > 0 时为 2^(d - 1) % (10^9 + 7)。
// 从根节点 1 出发做 BFS，求出每个节点的深度 depth[i]、父节点 p[i] 以及倍增祖先表 f[i][j]（节点 i 向上跳 2^j 步的祖先）。同时线性预处理 2 的幂数组 pow2。
// 回答每个查询 (u, v) 时，先用倍增将较深节点拉齐到同一深度，再同步向上倍增找到最近公共祖先 lca，算出路径长度 d 后 O(1) 查表 pow2[d - 1]。
// 【图示推演】
// 以 edges = [[1, 2], [1, 3], [3, 4], [3, 5]], queries = [[2, 5]] 为例：
// 1. BFS 深度：depth[1]=0, depth[2]=1, depth[3]=1, depth[5]=2
// 2. 查询 (2, 5)：将 5 上跳 1 步到 3 (与 2 同深)，再一起上跳找到 lca(2, 5) = 1
// 3. 路径边数 d = 1 + 2 - 2*0 = 3 -> 方案数 pow2[3 - 1] = 4
// 【复杂度分析】
// 时间复杂度：O((n + q) log n)，BFS 建倍增表 O(n log n)，每次查询 LCA 耗时 O(log n)。
// 空间复杂度：O(n log n)，倍增表 f 占用 O(n log n) 空间。
// ============================================================================
// clang-format on

class Solution {
    public int[] assignEdgeWeights(int[][] edges, int[][] queries) {
        int n = edges.length + 1;
        int m = 32 - Integer.numberOfLeadingZeros(n);
        List<Integer>[] g = new List[n + 1];
        Arrays.setAll(g, i -> new ArrayList<>());
        for (var e : edges) {
            int u = e[0], v = e[1];
            g[u].add(v);
            g[v].add(u);
        }
        int[][] f = new int[n + 1][m];
        int[] p = new int[n + 1];
        int[] depth = new int[n + 1];
        Deque<Integer> q = new ArrayDeque<>();
        q.offer(1);
        while (!q.isEmpty()) {
            int i = q.poll();
            f[i][0] = p[i];
            // BFS 遍历时同步构建倍增表 f[i][j]
            for (int j = 1; j < m; ++j) {
                f[i][j] = f[f[i][j - 1]][j - 1];
            }
            for (int j : g[i]) {
                if (j != p[i]) {
                    p[j] = i;
                    depth[j] = depth[i] + 1;
                    q.offer(j);
                }
            }
        }
        final int mod = (int) 1e9 + 7;
        int[] pow2 = new int[n];
        pow2[0] = 1;
        // 预处理 2 的幂取模数组 pow2
        for (int i = 1; i < n; ++i) {
            pow2[i] = (int) (pow2[i - 1] * 2L % mod);
        }
        int[] ans = new int[queries.length];
        for (int i = 0; i < queries.length; ++i) {
            int u = queries[i][0], v = queries[i][1];
            int x = u, y = v;
            if (depth[x] < depth[y]) {
                int t = x;
                x = y;
                y = t;
            }
            // 倍增拉齐 x、y 两点深度
            for (int j = m - 1; j >= 0; --j) {
                if (depth[x] - depth[y] >= (1 << j)) {
                    x = f[x][j];
                }
            }
            // 两点同步倍增上跳求最近公共祖先
            for (int j = m - 1; j >= 0; --j) {
                if (f[x][j] != f[y][j]) {
                    x = f[x][j];
                    y = f[y][j];
                }
            }
            if (x != y) {
                x = p[x];
            }
            // 计算路径边数 d 并查表返回方案数
            int d = depth[u] + depth[v] - 2 * depth[x];
            ans[i] = d == 0 ? 0 : pow2[d - 1];
        }
        return ans;
    }
}
