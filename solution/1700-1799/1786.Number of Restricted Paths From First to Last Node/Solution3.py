# ============================================================================
# 1786. 从第一个节点出发到最后一个节点的受限路径数 - 方法三：堆优化 Dijkstra + 迭代动态规划
#
# 【算法思路】
# 当图退化为长达 2*10^4 的链时，递归记忆化可能触发栈溢出；利用受限边沿 dist 严格递减构成 DAG 的性质，改用迭代 DP。
# 先从节点 n 做堆优化 Dijkstra 得到最短距离 dist，再将节点 1..n 按 dist 升序排列作为拓扑序。
# 令 f[n] = 1，依次枚举每个节点 i，将所有 dist[j] < dist[i] 的邻居 f[j] 累加进 f[i] 并对 10^9 + 7 取模，最终返回 f[1]。
#
# 【图示推演】
# 按 dist 升序拓扑递推：
#   dist[5]=0 -> f[5]=1
#   dist[3]=1 -> f[3]+=f[5] -> 1
#   dist[2]=2 -> f[2]+=f[3]+f[5] -> 2
#   dist[1]=4 -> f[1]+=f[2]+f[3] -> 3
#
# 【复杂度分析】
# 时间复杂度：O((n + m) log m + n log n)，Dijkstra 与节点排序决定复杂度。
# 空间复杂度：O(n + m)，无递归栈溢出风险。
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
                # 堆优化 Dijkstra 计算各节点到终点 n 的最短距离
                if dist[v] > dist[u] + w:
                    dist[v] = dist[u] + w
                    heappush(q, (dist[v], v))
        arr = list(range(1, n + 1))
        # 按 dist 升序排列节点进行迭代 DP
        arr.sort(key=lambda i: dist[i])
        f = [0] * (n + 1)
        f[n] = 1
        for i in arr:
            for j, _ in g[i]:
                # 从所有 dist 严格更小的邻居汇总路径数并取模
                if dist[i] > dist[j]:
                    f[i] = (f[i] + f[j]) % mod
        return f[1]
