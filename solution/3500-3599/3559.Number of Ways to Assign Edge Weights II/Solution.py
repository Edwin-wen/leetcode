# ============================================================================
# 3559. 给边赋权值的方案数 II - 方法一：LCA + 数学
# 【算法思路】
# 树上任意两点 u、v 之间的路径边数为 d = depth[u] + depth[v] - 2 * depth[lca(u, v)]。每条边赋权 1 或 2，总权和为奇数的方案数在 d == 0 时为 0，在 d > 0 时为 2^(d - 1) % (10^9 + 7)。
# 从根节点 1 出发做 BFS，求出每个节点的深度 depth[i]、父节点 p[i] 以及倍增祖先表 f[i][j]（节点 i 向上跳 2^j 步的祖先）。同时线性预处理 2 的幂数组 pow2。
# 回答每个查询 (u, v) 时，先用倍增将较深节点拉齐到同一深度，再同步向上倍增找到最近公共祖先 lca，算出路径长度 d 后 O(1) 查表 pow2[d - 1]。
# 【图示推演】
# 以 edges = [[1, 2], [1, 3], [3, 4], [3, 5]], queries = [[2, 5]] 为例：
# 1. BFS 深度：depth[1]=0, depth[2]=1, depth[3]=1, depth[5]=2
# 2. 查询 (2, 5)：将 5 上跳 1 步到 3 (与 2 同深)，再一起上跳找到 lca(2, 5) = 1
# 3. 路径边数 d = 1 + 2 - 2*0 = 3 -> 方案数 pow2[3 - 1] = 4
# 【复杂度分析】
# 时间复杂度：O((n + q) log n)，BFS 建倍增表 O(n log n)，每次查询 LCA 耗时 O(log n)。
# 空间复杂度：O(n log n)，倍增表 f 占用 O(n log n) 空间。
# ============================================================================

class Solution:
    def assignEdgeWeights(
        self, edges: list[list[int]], queries: list[list[int]]
    ) -> list[int]:
        n = len(edges) + 1
        m = n.bit_length()
        g = [[] for _ in range(n + 1)]
        for u, v in edges:
            g[u].append(v)
            g[v].append(u)
        f = [[0] * m for _ in range(n + 1)]
        p = [0] * (n + 1)
        depth = [0] * (n + 1)
        q = deque([1])
        while q:
            i = q.popleft()
            f[i][0] = p[i]
            # BFS 过程中构建倍增祖先表 f[i][j]
            for j in range(1, m):
                f[i][j] = f[f[i][j - 1]][j - 1]
            for j in g[i]:
                if j != p[i]:
                    p[j] = i
                    depth[j] = depth[i] + 1
                    q.append(j)
        mod = 10**9 + 7
        pow2 = [1] * n
        # 线性预处理 2 的幂数组 pow2
        for i in range(1, n):
            pow2[i] = pow2[i - 1] * 2 % mod
        ans = []
        for u, v in queries:
            x, y = u, v
            if depth[x] < depth[y]:
                x, y = y, x
            # 倍增将较深节点 x 提升至与 y 同深度
            for j in range(m - 1, -1, -1):
                if depth[x] - depth[y] >= (1 << j):
                    x = f[x][j]
            # x、y 同步倍增上跳求 LCA，再由路径边数 d 查表
            for j in range(m - 1, -1, -1):
                if f[x][j] != f[y][j]:
                    x, y = f[x][j], f[y][j]
            if x != y:
                x = p[x]
            d = depth[u] + depth[v] - 2 * depth[x]
            ans.append(0 if d == 0 else pow2[d - 1])
        return ans
