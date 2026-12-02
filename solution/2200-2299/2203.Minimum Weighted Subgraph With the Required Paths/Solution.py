# ============================================================================
# 2203. 包含要求路径的最小带权子图 - 方法一：三次 Dijkstra + 枚举交汇点
# 【算法思路】
# 从 src1 到 dest 与从 src2 到 dest 的两条路径必然在某个公共节点 p（可以是 dest 本身）交汇，最优子图由三条最短路组成：src1 -> p、src2 -> p 以及 p -> dest。
# 分别构建原图 g 和反图 rg，用堆优化 Dijkstra 计算：原图上 src1 到各点的最短路 d1、src2 到各点的最短路 d2，以及反图上 dest 到各点的最短路 d3（即原图各点到 dest 的最短路）。枚举所有交汇点 p，取 d1[p] + d2[p] + d3[p] 的最小值。
# 【图示推演】
# 以 src1=0, src2=1, dest=5 为例，枚举交汇点 p：
# 原图 Dijkstra(g, 0) -> d1[p]；原图 Dijkstra(g, 1) -> d2[p]
# 反图 Dijkstra(rg, 5) -> d3[p]（等价于原图 p -> 5 最短路）
# 对每个可达交汇点 p 计算 d1[p] + d2[p] + d3[p]，取全局最小；全不可达则返回 -1
# 【复杂度分析】
# 时间复杂度：O((n + m) log n)，执行三次堆优化 Dijkstra，其中 n 为点数，m 为边数。
# 空间复杂度：O(n + m)，用于存储正反图邻接表、距离数组与优先队列。
# ============================================================================

class Solution:
    def minimumWeight(
        self, n: int, edges: list[list[int]], src1: int, src2: int, dest: int
    ) -> int:
        def dijkstra(g, u):
            dist = [inf] * n
            dist[u] = 0
            q = [(0, u)]
            while q:
                d, u = heappop(q)
                # 忽略堆中已过时的距离记录（懒删除）
                if d > dist[u]:
                    continue
                for v, w in g[u]:
                    if dist[v] > dist[u] + w:
                        dist[v] = dist[u] + w
                        heappush(q, (dist[v], v))
            return dist

        g = defaultdict(list)
        rg = defaultdict(list)
        for f, t, w in edges:
            # 同时建正图 g 和反图 rg
            g[f].append((t, w))
            rg[t].append((f, w))
        d1 = dijkstra(g, src1)
        # 枚举所有交汇点，取三条最短路之和的最小值
        d2 = dijkstra(g, src2)
        d3 = dijkstra(rg, dest)
        ans = min(sum(v) for v in zip(d1, d2, d3))
        return -1 if ans >= inf else ans
