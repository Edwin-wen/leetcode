# ============================================================================
# 2473. 购买苹果的最低成本 - 方法一：堆优化版 Dijkstra 算法
# 【算法思路】
# 从起点 s 出发到城市 u 购买苹果并原路返回 s，去程每条边耗费 w，返程每条边耗费 k * w，因此总路费为 (k + 1) * dist(s, u)。
# 于是从起点 s 购买苹果的最低总成本为 min_u { appleCost[u] + (k + 1) * dist(s, u) }。
# 枚举每个城市作为起点，运行一次堆优化版 Dijkstra 求出到所有城市的最短距离 dist，并在出堆时更新最小总成本。
# 【图示推演】
# 示例: n = 4, k = 2, appleCost = [56, 42, 102, 301]
# 从城市 1 (下标 0) 跑 Dijkstra:
#   u=0 (d=0): 56 + 0*3 = 56 -> ans=56
#   u=1 (d=4): 42 + 4*3 = 54 -> ans=54
#   u=2 (d=4): 102 + 4*3 = 114
#   u=3 (d=5): 301 + 5*3 = 316
# 城市 1 的最低成本为 54。
# 【复杂度分析】
# 时间复杂度：O(n * m log m)，其中 n 为城市数，m 为道路数，共执行 n 次堆优化 Dijkstra。
# 空间复杂度：O(n + m)，邻接表、距离数组与优先队列占用 O(n + m) 空间。
# ============================================================================

class Solution:
    def minCost(
        self, n: int, roads: list[list[int]], appleCost: list[int], k: int
    ) -> list[int]:
        def dijkstra(i):
            q = [(0, i)]
            dist = [inf] * n
            dist[i] = 0
            ans = inf
            while q:
                d, u = heappop(q)
                # 更新在城市 u 购买苹果并往返的总花费最小值
                ans = min(ans, appleCost[u] + d * (k + 1))
                for v, w in g[u]:
                    # 松弛邻接点 v 的最短去程距离并推入最小堆
                    if dist[v] > dist[u] + w:
                        dist[v] = dist[u] + w
                        heappush(q, (dist[v], v))
            return ans

        g = defaultdict(list)
        for a, b, c in roads:
            a, b = a - 1, b - 1
            g[a].append((b, c))
            g[b].append((a, c))
        # 对所有 n 个起点分别运行 Dijkstra
        return [dijkstra(i) for i in range(n)]
