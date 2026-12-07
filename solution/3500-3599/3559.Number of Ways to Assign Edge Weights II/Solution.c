// clang-format off
// ============================================================================
// 3559. 给边赋权值的方案数 II - 方法一：LCA + 数学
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

int* assignEdgeWeights(int** edges, int edgesSize, int* edgesColSize, int** queries,
    int queriesSize, int* queriesColSize, int* returnSize) {
    int n = edgesSize + 1;
    int m = 32 - __builtin_clz(n);
    int* cnt = calloc(n + 1, sizeof(int));
    for (int i = 0; i < edgesSize; ++i) {
        ++cnt[edges[i][0]];
        ++cnt[edges[i][1]];
    }
    int** g = malloc((n + 1) * sizeof(int*));
    for (int i = 1; i <= n; ++i) {
        g[i] = malloc(cnt[i] * sizeof(int));
        cnt[i] = 0;
    }
    for (int i = 0; i < edgesSize; ++i) {
        int u = edges[i][0], v = edges[i][1];
        g[u][cnt[u]++] = v;
        g[v][cnt[v]++] = u;
    }
    int* f = calloc((n + 1) * m, sizeof(int));
    int* p = calloc(n + 1, sizeof(int));
    int* depth = calloc(n + 1, sizeof(int));
    int* que = malloc(n * sizeof(int));
    int head = 0, tail = 0;
    que[tail++] = 1;
    // BFS 遍历树并同步递推倍增祖先表 f（展开为一维数组）
    while (head < tail) {
        int i = que[head++];
        f[i * m] = p[i];
        for (int j = 1; j < m; ++j) {
            f[i * m + j] = f[f[i * m + j - 1] * m + j - 1];
        }
        for (int k = 0; k < cnt[i]; ++k) {
            int j = g[i][k];
            if (j != p[i]) {
                p[j] = i;
                depth[j] = depth[i] + 1;
                que[tail++] = j;
            }
        }
    }
    const int mod = 1e9 + 7;
    int* pow2 = malloc(n * sizeof(int));
    pow2[0] = 1;
    // 预处理 2 的幂数组 pow2 模 10^9+7
    for (int i = 1; i < n; ++i) {
        pow2[i] = pow2[i - 1] * 2 % mod;
    }
    int* ans = malloc(queriesSize * sizeof(int));
    for (int t = 0; t < queriesSize; ++t) {
        int u = queries[t][0], v = queries[t][1];
        int x = u, y = v;
        if (depth[x] < depth[y]) {
            int tmp = x;
            x = y;
            y = tmp;
        }
        // 倍增将较深节点 x 提升到与 y 相同深度
        for (int j = m - 1; j >= 0; --j) {
            if (depth[x] - depth[y] >= (1 << j)) {
                x = f[x * m + j];
            }
        }
        // x、y 同步倍增上跳，定位最近公共祖先
        for (int j = m - 1; j >= 0; --j) {
            if (f[x * m + j] != f[y * m + j]) {
                x = f[x * m + j];
                y = f[y * m + j];
            }
        }
        if (x != y) {
            x = p[x];
        }
        // 计算路径边数 d 并查表得到方案数
        int d = depth[u] + depth[v] - 2 * depth[x];
        ans[t] = d == 0 ? 0 : pow2[d - 1];
    }
    for (int i = 1; i <= n; ++i) {
        free(g[i]);
    }
    free(g);
    free(cnt);
    free(f);
    free(p);
    free(depth);
    free(que);
    free(pow2);
    *returnSize = queriesSize;
    return ans;
}
