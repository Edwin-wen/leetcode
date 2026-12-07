# ============================================================================
# 2846. 边权重均等查询 - 方法一：倍增法求 LCA
#
# 【算法思路】
# 将路径 u -> v 上所有边改为同一权重，最少操作次数 = 路径总边数 - 路径上出现次数最多的边权频次。
# 由于边权范围仅 1..26，通过 BFS 从根 0 出发预处理：每个节点的深度 depth、倍增祖先表 f[i][j]、以及从根到节点 i 各边权的频次数组 cnt[i][26]。
# 对每次查询 (u, v)，用倍增法在 O(log n) 时间内求出最近公共祖先 x = LCA(u, v)；
# 路径总边数为 depth[u] + depth[v] - 2 * depth[x]，各边权 j 在路径上的频次为 cnt[u][j] + cnt[v][j] - 2 * cnt[x][j]。
#
# 【图示推演】
# 以路径 0 --(1)-- 1 --(1)-- 2 --(1)-- 3 --(2)-- 4 为例，查询 (2, 4)：
#   LCA(2, 4) = 2，depth[2]=2, depth[4]=4 -> 路径边数 = 2 + 4 - 4 = 2
#   边权 1 频次 = cnt[2][0] + cnt[4][0] - 2*cnt[2][0] = 1
#   边权 2 频次 = cnt[2][1] + cnt[4][1] - 2*cnt[2][1] = 1
#   最大频次 mx = 1 -> 最少操作 = 2 - 1 = 1
#
# 【复杂度分析】
# 时间复杂度：O((n + q) * (C + log n))，其中 C = 26 为边权种类数，q 为查询次数。
# 空间复杂度：O(n * (C + log n))，用于存储倍增表 f 与根到各点的权值计数 cnt。
# ============================================================================

class Solution:
    def minOperationsQueries(
        self, n: int, edges: list[list[int]], queries: list[list[int]]
    ) -> list[int]:
        m = n.bit_length()
        g = [[] for _ in range(n)]
        f = [[0] * m for _ in range(n)]
        p = [0] * n
        cnt = [None] * n
        depth = [0] * n
        for u, v, w in edges:
            g[u].append((v, w - 1))
            g[v].append((u, w - 1))
        cnt[0] = [0] * 26
        q = deque([0])
        while q:
            i = q.popleft()
            f[i][0] = p[i]
            # BFS 预处理倍增祖先表 f[i][j]
            for j in range(1, m):
                f[i][j] = f[f[i][j - 1]][j - 1]
            for j, w in g[i]:
                if j != p[i]:
                    p[j] = i
                    # 复制父节点边权计数并累加当前边权 w
                    cnt[j] = cnt[i][:]
                    cnt[j][w] += 1
                    depth[j] = depth[i] + 1
                    q.append(j)
        ans = []
        for u, v in queries:
            x, y = u, v
            if depth[x] < depth[y]:
                x, y = y, x
            # 倍增法将较深节点提升至同深度并同步上跳求 LCA
            for j in reversed(range(m)):
                if depth[x] - depth[y] >= (1 << j):
                    x = f[x][j]
            for j in reversed(range(m)):
                if f[x][j] != f[y][j]:
                    x, y = f[x][j], f[y][j]
            if x != y:
                x = p[x]
            mx = max(cnt[u][j] + cnt[v][j] - 2 * cnt[x][j] for j in range(26))
            # 路径总边数减去路径上最大边权频次
            ans.append(depth[u] + depth[v] - 2 * depth[x] - mx)
        return ans
