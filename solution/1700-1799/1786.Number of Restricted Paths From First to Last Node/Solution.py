# ============================================================================
# 1786. 从第一个节点出发到最后一个节点的受限路径数 - 方法一：堆优化 Dijkstra + 记忆化搜索
#
# 【算法思路】
# 受限路径要求沿途节点到终点 n 的最短距离 dist 严格递减。
# 第一阶段：以节点 n 为源点运行堆优化 Dijkstra 算法，求出所有节点到 n 的最短路 dist[1..n]。
# 第二阶段：在由「dist[u] > dist[v]」构成的有向无环图（DAG）上，用记忆化搜索 dfs(i) 统计从 i 到 n 的路径数，结果对 10^9 + 7 取模。
#
# 【图示推演】
# 以 n=5 的示例 1 为例，Dijkstra 求得 dist = [_, 4, 2, 1, 6, 0]：
#   从 1(dist=4) 出发可走向 2(dist=2) 或 3(dist=1)
#   从 2(dist=2) 可走向 3(dist=1) 或 5(dist=0) -> dfs(2) = dfs(3)+dfs(5) = 1+1 = 2
#   从 3(dist=1) 仅可走向 5(dist=0) -> dfs(3) = 1
#   故 dfs(1) = dfs(2) + dfs(3) = 2 + 1 = 3
#
# 【复杂度分析】
# 时间复杂度：O((n + m) log m)，Dijkstra 耗时 O(m log m)，DAG 记忆化搜索耗时 O(n + m)。
# 空间复杂度：O(n + m)，用于存储邻接表、最短路数组、堆与记忆化表。
# ============================================================================

class Solution:
    def countRestrictedPaths(self, n: int, edges: list[list[int]]) -> int:
        @cache
        def dfs(i):
            if i == n:
                return 1
            ans = 0
            for j, _ in g[i]:
                # 记忆化 DFS：仅向 dist 严格更小的邻居转移并累加方案数
                if dist[i] > dist[j]:
                    ans = (ans + dfs(j)) % mod
            return ans

        g = defaultdict(list)
        for u, v, w in edges:
            g[u].append((v, w))
            g[v].append((u, w))
        q = [(0, n)]
        dist = [inf] * (n + 1)
        dist[n] = 0
        mod = 10**9 + 7
        while q:
            _, u = heappop(q)
            for v, w in g[u]:
                # 堆优化 Dijkstra 计算每个节点到终点 n 的最短距离
                if dist[v] > dist[u] + w:
                    dist[v] = dist[u] + w
                    heappush(q, (dist[v], v))
        # 返回从节点 1 出发到节点 n 的受限路径总数
        return dfs(1)
