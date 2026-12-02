# ============================================================================
# 1786. 从第一个节点出发到最后一个节点的受限路径数 - 方法二：堆优化 Dijkstra + 动态规划
#
# 【算法思路】
# 先以节点 n 为源点运行堆优化 Dijkstra 求出所有点到 n 的最短距离 dist。
# 由于受限路径沿 dist 严格递减方向移动，将所有节点按 dist 升序排序即构成该 DAG 的拓扑序。
# 初始化 f[n] = 1，按 dist 从小到大遍历每个节点 i，将所有满足 dist[i] > dist[j] 的邻居方案数 f[j] 累加到 f[i]（对 10^9 + 7 取模），最终返回 f[1]。
#
# 【图示推演】
# 以 dist = [_, 4, 2, 1, 6, 0] 按 dist 升序处理：
#   节点 5(dist=0): f[5] = 1
#   节点 3(dist=1): 邻居中 dist 更小的是 5 -> f[3] = f[5] = 1
#   节点 2(dist=2): 邻居中 dist 更小的是 3, 5 -> f[2] = 1 + 1 = 2
#   节点 1(dist=4): 邻居中 dist 更小的是 2, 3 -> f[1] = 2 + 1 = 3
#
# 【复杂度分析】
# 时间复杂度：O((n + m) log m + n log n)，包含 Dijkstra 与按 dist 排序。
# 空间复杂度：O(n + m)，避免了递归调用栈开销。
# ============================================================================

class Solution:
    def countRestrictedPaths(self, n: int, edges: list[list[int]]) -> int:
        g = defaultdict(list)
        for u, v, w in edges:
            g[u].append((v, w))
            g[v].append((u, w))
        dist = [inf] * (n + 1)
        dist[n] = 0
        q = [(0, n)]
        mod = 10**9 + 7
        while q:
            _, u = heappop(q)
            for v, w in g[u]:
                # 堆优化 Dijkstra 计算每个节点到 n 的最短路
                if dist[v] > dist[u] + w:
                    dist[v] = dist[u] + w
                    heappush(q, (dist[v], v))
        arr = list(range(1, n + 1))
        # 按 dist 升序排序节点以保证递推时依赖已就绪
        arr.sort(key=lambda i: dist[i])
        f = [0] * (n + 1)
        f[n] = 1
        for i in arr:
            for j, _ in g[i]:
                # 将所有 dist 更小邻居的受限路径数累加到 f[i]
                if dist[i] > dist[j]:
                    f[i] = (f[i] + f[j]) % mod
        return f[1]
